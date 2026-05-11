package com.gg.grp.contract.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.mapper.CommonAuditMapper;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.construction.dto.ConstructionMlDTO;
import com.gg.grp.contract.dto.ContractProjectGlmxDTO;
import com.gg.grp.contract.dto.ContractProjectMlDTO;
import com.gg.grp.contract.dto.ContractRecordMlDTO;
import com.gg.grp.contract.dto.ContractRecordQrsxxDTO;
import com.gg.grp.contract.mapStruct.ContractRecordDVMapStruct;
import com.gg.grp.contract.mapStruct.ContractRecordEDMapStruct;
import com.gg.grp.contract.mapStruct.ContractRecordQrsxxDVMapStruct;
import com.gg.grp.contract.mapStruct.ContractRecordQrsxxEDMapStruct;
import com.gg.grp.contract.model.ContractProjectMlEntity;
import com.gg.grp.contract.model.ContractRecordMlEntity;
import com.gg.grp.contract.model.ContractRecordMlEntity;
import com.gg.grp.contract.param.ContractRecordBillParam;
import com.gg.grp.contract.service.ContractProjectGlmxEntityService;
import com.gg.grp.contract.service.ContractRecordMlEntityService;
import com.gg.grp.contract.mapper.ContractRecordMlEntityMapper;
import com.gg.grp.contract.service.ContractRecordQrsxxEntityService;
import com.gg.grp.contract.vo.ContractRecordMlVO;
import com.gg.grp.contract.vo.ContractRecordQrsxxVO;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.paymentProject.param.PayParam;
import com.gg.grp.procurement.service.IConfirmationNoticeService;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【CONTRACT_RECORD_ML(合同备案目录表)】的数据库操作Service实现
* @createDate 2025-12-18 18:58:23
*/
@Service("contractRecordMlEntityServiceImpl")
public class ContractRecordMlEntityServiceImpl extends ServiceImpl<ContractRecordMlEntityMapper, ContractRecordMlEntity>
    implements ContractRecordMlEntityService, ProjectLifeService, ProjectUpdateAudit, CheckBillMet {

    @Autowired
    private ContractRecordEDMapStruct contractRecordEDMapStruct;
    @Autowired
    private AttachmentService attachmentService;
    @Autowired
    private ContractRecordQrsxxEntityService contractRecordQrsxxEntityService;
    @Autowired
    private ContractRecordDVMapStruct contractRecordDVMapStruct;
    @Autowired
    private ContractRecordQrsxxDVMapStruct contractRecordQrsxxDVMapStruct;
    @Autowired
    private CommonAuditMapper commonAuditMapper;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private ContractProjectGlmxEntityService contractProjectGlmxEntityService;

    @Override
    public String selectMaxDjbh() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,8);
        StringBuilder bef = new StringBuilder("CRB");
        LambdaQueryWrapper<ContractRecordMlEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(ContractRecordMlEntity::getGsdm, gsdm)
                .eq(ContractRecordMlEntity::getKjnd, kjnd)
                .likeRight(ContractRecordMlEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(ContractRecordMlEntity::getDjbh);

        List<ContractRecordMlEntity> list = list(ew);
        if(!list.isEmpty()){
            ContractRecordMlEntity entity = list.get(0);
            maxBillCode = Integer.parseInt(entity.getDjbh().substring(entity.getDjbh().length()-3, entity.getDjbh().length()));
        }
        int newBillCode = maxBillCode +1;
        String billCode = String.valueOf(newBillCode);
        while(true){
            if(billCode.length() == 3){
                break;
            }else{
                billCode = "0"+billCode;
            }
        }
        return bef.append(billCode).toString();
    }

    @Override
    public ContractRecordMlDTO saveOne(ContractRecordMlDTO dto, String djbh) {
        try {
            // 设置创建相关信息
            dto.setGsdm(LoginInfo.getCurrCorpCode());
            dto.setKjnd(LoginInfo.getCurrAccountantYear());
            dto.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            dto.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            dto.setCreateTime(LocalDateTime.now());
            dto.setDjbh(djbh);
            dto.setTbnd(LoginInfo.getCurrAccountantYear());
            dto.setTbrdm(LoginInfo.getCurrEmployeeCode());
            dto.setTbrmc(LoginInfo.getCurrEmployeeName());
            dto.setTbbmdm(LoginInfo.getCurrDeptCode());
            dto.setTbbmmc(LoginInfo.getCurrDeptName());
            dto.setFlowCode(DocumentStatus.CRB.getFlowCode());
            dto.setShzt(BillCheckStatusEnum.SAVE.getStatus());
            dto.setHtjeJedx(AmountToChineseUtil.convert(dto.getHtje()));
            dto.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            dto.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
            ContractRecordMlEntity entity = contractRecordEDMapStruct.toEntity(dto);
            entity.setId(null);
            boolean saved = save(entity);
            if (saved) {
                ContractProjectGlmxDTO contractProjectGlmxDTO = contractProjectGlmxEntityService.findByHtbh(dto.getHtbh());
                contractProjectGlmxDTO.setIsBeiAn(true);
                contractProjectGlmxEntityService.updateByHtbh(dto.getHtbh(),contractProjectGlmxDTO);
                return findByDjbh( djbh);
            } else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存异常: " + e.getMessage());
        }
    }

    @Override
    public ContractRecordMlDTO updateOne(ContractRecordMlDTO dto, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        dto.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        dto.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        dto.setUpdateTime(LocalDateTime.now());
        dto.setHtjeJedx(AmountToChineseUtil.convert(dto.getHtje()));
        ContractRecordMlEntity entity = contractRecordEDMapStruct.toEntity(dto);

        LambdaUpdateWrapper<ContractRecordMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(ContractRecordMlEntity::getDjbh, djbh)
                .eq(ContractRecordMlEntity::getGsdm, gsdm)
                .eq(ContractRecordMlEntity::getDel, false);

        boolean updated = update(entity, ew);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public ContractRecordMlDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<ContractRecordMlEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ContractRecordMlEntity::getDjbh, djbh)
                .eq(ContractRecordMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ContractRecordMlEntity::getDel, false);
        return contractRecordEDMapStruct.toDTO(getOne(ew));
    }

    @Override
    public ContractRecordMlDTO findByHtbh(String htbh) {
        LambdaQueryWrapper<ContractRecordMlEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ContractRecordMlEntity::getHtbh, htbh)
                .eq(ContractRecordMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ContractRecordMlEntity::getDel, false)
                .eq(ContractRecordMlEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .orderByDesc(ContractRecordMlEntity::getCreateTime);
        List<ContractRecordMlEntity> list = list(ew);
        if (list.isEmpty()) {
            return null;
        }else {
            return contractRecordEDMapStruct.toDTO(list.get(0));
        }
    }

    @Override
    public void del(String djbh) {
        LambdaUpdateWrapper<ContractRecordMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(ContractRecordMlEntity::getDjbh, djbh)
                .eq(ContractRecordMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ContractRecordMlEntity::getDel, false)
                .set(ContractRecordMlEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(ContractRecordMlEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(ContractRecordMlEntity::getUpdateTime, LocalDateTime.now())
                .set(ContractRecordMlEntity::getDel, true)
                .set(ContractRecordMlEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(ContractRecordMlEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(ContractRecordMlEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }



    @Override
    public PageInfo<ContractRecordMlVO> queryNeedRecordList(PayParam param) {
        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<ContractRecordMlVO> list = baseMapper.queryNeedRecordList(param, LoginInfo.getCurrCorpCode(), LoginInfo.getCurEmployeeCode());
        list.forEach(item -> {
            if (StringUtils.isNotBlank(item.getDjbh()) && item.getShzt() != null) {
                switch (item.getShzt()) {
                    case 1:
                        item.setIsBeian("已备案，待提交");
                        break;
                    case 2:
                        item.setIsBeian("已备案，待审核");
                        break;
                    case 3:
                        item.setIsBeian("已备案，审核中");
                        break;
                    case 4:
                        item.setIsBeian("已备案完成");
                        break;
                    case 5:
                        item.setIsBeian("已备案，审核退回");
                        break;
                    case 7:
                        item.setIsBeian("已备案，被拒绝");
                        break;
                    default:
                        item.setIsBeian("否");
                        break;
                }
            } else {
                item.setIsBeian("否");
            }
            if (StringTool.isNotEmpty(item.getHtbh())){
                List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.CPB.getModCode(), item.getHtbh(), "签订项目","合同附件");
                JSONArray jsonArray = new JSONArray();
                attachmentVOS.forEach(attachmentVO -> {
                    JSONObject json1 = new JSONObject();
                    json1.put("label",attachmentVO.getName());
                    json1.put("value",attachmentVO.getDownloadUrl());
                    jsonArray.add(json1);
                });
                item.setFileDownloadList(jsonArray);
            }
        });
        return new PageInfo<>(list);
    }

    @Override
    public ContractRecordMlVO findBaseInfoByHtbh(String htbh) {
       return baseMapper.findBaseInfoByHtbh(htbh, LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear());
    }

    @Override
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        ContractRecordMlDTO dto  = Optional.ofNullable(findByDjbh(param.getBillNo())).orElseThrow(() -> new GlobalException("项目申报单不存在！"));
        dto.setShzt(shzt);
        dto.setCurrentShjd(currSHJD);
        dto.setNextShjd(nextSHJD);
        dto.setFlowCode(flowCode);
        dto.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        dto.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        dto.setUpdateTime(LocalDateTime.now());
        if (StringUtils.isNotBlank(param.getCzmc())) {
            switch (param.getCzmc()) {
                case "提交":
                    dto.setSsrid(LoginInfo.getCurrEmployeeCode());
                    dto.setSsrmc(LoginInfo.getCurrEmployeeName());
                    dto.setSsrq(LocalDateTime.now());
                    break;
                case "审核":
                    if (shzt == 4) {
                        //TODO 终审后修改金额 和附件
//                        PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(entity.getXmbh());
//                        xmxxDTO.setLczt(5);
//                        pmsXmxxEntityService.updateOne(xmxxDTO,entity.getXmbh());
                        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
                        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.CRB,
                                BillEventType.COMMONCHECK,Long.valueOf(dto.getId())
                                , dto.getDjbh(),dto.getXmbh(), null,DocumentStatus.QDJD.getModeCode());
                        applicationEventPublisher.publishEvent(billCommonEvent);
                    }
                    dto.setShrid(LoginInfo.getCurrEmployeeCode());
                    dto.setShrmc(LoginInfo.getCurrEmployeeName());
                    dto.setShrq(LocalDateTime.now());
                    break;
                default:
                    break;
            }
        }
        ContractRecordMlEntity entity = contractRecordEDMapStruct.toEntity(dto);
        updateById(entity);
    }

    @Override
    public Object getByIdOrBh(Long id, String djbh) {
        if (id != null){
            return getById(id);
        }
        if (djbh != null){
            return findByDjbh(djbh);
        }
        return null;
    }

    @Override
    public boolean validAuditNode(String mlid, String jdshtj, String kjnd, String gsdm) {
        return baseMapper.validAuditNode(mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return baseMapper.findAuditorInfo(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return commonAuditMapper.findCheckBillTotal("JSXMK.CONTRACT_RECORD_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param) {
        return queryCheckBill(param,0L,0L);
    }

    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        ContractRecordMlDTO contractRecordMlDTO = findByDjbh(moduleNO);
        ContractRecordMlVO returnContractRecordMlVO = contractRecordDVMapStruct.toVO(contractRecordMlDTO);

        ContractRecordQrsxxDTO contractRecordQrsxxDTO = contractRecordQrsxxEntityService.findByDjbh(moduleNO);
        ContractRecordQrsxxVO returnContractRecordQrsxxVO = contractRecordQrsxxDVMapStruct.toVO(contractRecordQrsxxDTO);

        ContractRecordBillParam param = new ContractRecordBillParam();
        param.setContractRecordMlVO(returnContractRecordMlVO);
        param.setContractRecordQrsxxVO(returnContractRecordQrsxxVO);
        return param;
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
        return baseMapper.queryCheckBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put("label", "项目编号");
                        json1.put("value", item.getXmbh() != null ? item.getXmbh() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "合同编号");
                        json2.put("value", item.getHtbh() != null ? item.getHtbh() : "");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "合同金额");
                        json3.put("value", item.getHtje() != null ? item.getHtje() : 0);
                        JSONObject json4 = new JSONObject();
                        json4.put("label", "备案支付金额");
                        json4.put("value", item.getBazfje() != null ? item.getBazfje() : 0);
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.CRB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.CRB.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return commonAuditMapper.findLogTotal("JSXMK.CONTRACT_RECORD_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                LoginInfo.getCurrEmployeeCode());
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param) {
        return queryCheckedBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param, Long rn, Long total) {
        AtomicInteger xh = new AtomicInteger(1);
        return baseMapper.queryCheckedBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put("label", "项目编号");
                        json1.put("value", item.getXmbh() != null ? item.getXmbh() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "合同编号");
                        json2.put("value", item.getHtbh() != null ? item.getHtbh() : "");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "合同金额");
                        json3.put("value", item.getHtje() != null ? item.getHtje() : 0);
                        JSONObject json4 = new JSONObject();
                        json4.put("label", "备案支付金额");
                        json4.put("value", item.getBazfje() != null ? item.getBazfje() : 0);
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.CRB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.CRB.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }


    @Override
    public Long findMyApplicationsTotal(QueryCheckParam param) {
        return commonAuditMapper.findMyApplicationsTotal("JSXMK.CONTRACT_RECORD_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param) {
        return queryMyApplications(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param, Long rn, Long total) {
        return baseMapper.queryMyApplications(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put("label", "项目编号");
                        json1.put("value", item.getXmbh() != null ? item.getXmbh() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "合同编号");
                        json2.put("value", item.getHtbh() != null ? item.getHtbh() : "");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "合同金额");
                        json3.put("value", item.getHtje() != null ? item.getHtje() : 0);
                        JSONObject json4 = new JSONObject();
                        json4.put("label", "备案支付金额");
                        json4.put("value", item.getBazfje() != null ? item.getBazfje() : 0);
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.CRB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.CRB.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findMyPendingTasksTotal(QueryCheckParam param) {
        param.setStatus(BillCheckStatusEnum.SAVE.getStatus());
        return findMyApplicationsTotal( param);
    }

    @Override
    public List<CheckBillVO> queryMyPendingTasks(QueryCheckParam param) {
        param.setStatus(BillCheckStatusEnum.SAVE.getStatus());
        return queryMyApplications(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryMyPendingTasks(QueryCheckParam param, Long rn, Long total) {
        param.setStatus(BillCheckStatusEnum.SAVE.getStatus());
        return queryMyApplications(param, rn, total);
    }
}




