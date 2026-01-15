package com.gg.grp.contract.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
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
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.contract.dto.ContractProjectGlmxDTO;
import com.gg.grp.contract.dto.ContractProjectMlDTO;
import com.gg.grp.contract.mapStruct.ContractProjectGlmxDVMapStruct;
import com.gg.grp.contract.mapStruct.ContractProjectMlDVMapStruct;
import com.gg.grp.contract.mapStruct.ContractProjectMlEDMapStruct;
import com.gg.grp.contract.model.ContractProjectMlEntity;
import com.gg.grp.contract.param.ContractProjectBillParam;
import com.gg.grp.contract.param.ContractProjectQryParam;
import com.gg.grp.contract.service.ContractProjectGlmxEntityService;
import com.gg.grp.contract.service.ContractProjectMlEntityService;
import com.gg.grp.contract.mapper.ContractProjectMlEntityMapper;
import com.gg.grp.contract.vo.ContractProjectGlmxVO;
import com.gg.grp.contract.vo.ContractProjectMlVO;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.service.PmsXmxxEntityService;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.gg.grp.subscribe.dto.SgglMlDTO;
import com.gg.grp.subscribe.model.SgglMlEntity;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.gg.grp.subscribe.vo.SgglMlVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sun.org.apache.bcel.internal.generic.RETURN;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【CONTRACT_PROJECT_ML(合同——项目 情况说明目录表)】的数据库操作Service实现
* @createDate 2025-12-14 14:37:39
*/
@Service("contractProjectMlEntityServiceImpl")
public class ContractProjectMlEntityServiceImpl extends ServiceImpl<ContractProjectMlEntityMapper, ContractProjectMlEntity>
    implements ContractProjectMlEntityService, ProjectLifeService, ProjectUpdateAudit, CheckBillMet {
    @Autowired
    private ContractProjectMlEDMapStruct contractProjectMlEDMapStruct;
    @Autowired
    private PmsXmxxEntityService pmsXmxxEntityService;
    @Autowired
    private CommonAuditMapper commonAuditMapper;
    @Autowired
    private ContractProjectGlmxEntityService contractProjectGlmxEntityService;
    @Autowired
    private ContractProjectMlDVMapStruct contractProjectMlDVMapStruct;
    @Autowired
    private ContractProjectGlmxDVMapStruct contractProjectGlmxDVMapStruct;
    @Autowired
    private AttachmentService attachmentService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    @Override
    public ContractProjectMlDTO saveOne(ContractProjectMlDTO contractProjectMlDTO, String djbh) {
        try {
            // 设置创建相关信息
            contractProjectMlDTO.setGsdm(LoginInfo.getCurrCorpCode());
            contractProjectMlDTO.setKjnd(LoginInfo.getCurrAccountantYear());
            contractProjectMlDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            contractProjectMlDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            contractProjectMlDTO.setCreateTime(LocalDateTime.now());
            contractProjectMlDTO.setDjbh(djbh);
            contractProjectMlDTO.setTbnd(LoginInfo.getCurrAccountantYear());
            contractProjectMlDTO.setTbrdm(LoginInfo.getCurrEmployeeCode());
            contractProjectMlDTO.setTbrmc(LoginInfo.getCurrEmployeeName());
            contractProjectMlDTO.setTbbmdm(LoginInfo.getCurrDeptCode());
            contractProjectMlDTO.setTbbmmc(LoginInfo.getCurrDeptName());
            contractProjectMlDTO.setShzt(BillCheckStatusEnum.SAVE.getStatus());
            contractProjectMlDTO.setFlowCode(DocumentStatus.CPB.getFlowCode());
            contractProjectMlDTO.setCgJedx(AmountToChineseUtil.convert(contractProjectMlDTO.getCgMoney()));
            contractProjectMlDTO.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            contractProjectMlDTO.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
            ContractProjectMlEntity entity = contractProjectMlEDMapStruct.toEntity(contractProjectMlDTO);
            entity.setId(null);
            boolean saved = save(entity);
            if (saved) {
                return findByDjbh( djbh);
            } else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存异常: " + e.getMessage());
        }
    }

    @Override
    public ContractProjectMlDTO updateOne(ContractProjectMlDTO contractProjectMlDTO, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        contractProjectMlDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        contractProjectMlDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        contractProjectMlDTO.setUpdateTime(LocalDateTime.now());
        contractProjectMlDTO.setCgJedx(AmountToChineseUtil.convert(contractProjectMlDTO.getCgMoney()));
//        if (contractProjectMlDTO.getCurrentShjd() == AuditStatusConstants.CURRENT_CHECK_NODE){
//            contractProjectMlDTO.setShzt(BillCheckStatusEnum.SAVE.getStatus());
//        }else if (contractProjectMlDTO.getCurrentShjd() == AuditStatusConstants.START_CHECK_NODE){
//            contractProjectMlDTO.setShzt(BillCheckStatusEnum.COMMIT.getStatus());
//        }else if (contractProjectMlDTO.getCurrentShjd() == AuditStatusConstants.FINAL_CHECK_NODE_FLAG){
//            contractProjectMlDTO.setShzt(BillCheckStatusEnum.REVIEWED.getStatus());
//        }else {
//            contractProjectMlDTO.setShzt(BillCheckStatusEnum.AUDIT.getStatus());
//        }
        ContractProjectMlEntity entity = contractProjectMlEDMapStruct.toEntity(contractProjectMlDTO);

        LambdaUpdateWrapper<ContractProjectMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(ContractProjectMlEntity::getDjbh, djbh)
                .eq(ContractProjectMlEntity::getGsdm, gsdm)
                .eq(ContractProjectMlEntity::getDel, false)
                .eq(ContractProjectMlEntity::getKjnd, kjnd);

        boolean updated = update(entity, ew);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public ContractProjectMlDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<ContractProjectMlEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ContractProjectMlEntity::getDjbh, djbh)
                .eq(ContractProjectMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ContractProjectMlEntity::getDel, false)
                .eq(ContractProjectMlEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        return contractProjectMlEDMapStruct.toDTO(getOne(ew));
//        if (dto.getShzt().equals(BillCheckStatusEnum.SAVE.getStatus()) || dto.getShzt().equals(BillCheckStatusEnum.REVIEWED.getStatus())){
//            return dto;
//        }else {
//            Integer nextShjd = dto.getNextShjd();
//            PubObjFlowEntity pubObjFlow = pubObjFlowEntityService.selectNowNodeByCon(dto.getFlowCode(), String.valueOf(BillnoType.LZD.getCode()), dto.getDjbh(), nextShjd);
//            dto.setNodeName(pubObjFlow.getNodeName());
//            return dto;
//        }

    }

    @Override
    public void del( String djbh) {
        LambdaUpdateWrapper<ContractProjectMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(ContractProjectMlEntity::getDjbh, djbh)
                .eq(ContractProjectMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ContractProjectMlEntity::getDel, false)
                .eq(ContractProjectMlEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(ContractProjectMlEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(ContractProjectMlEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(ContractProjectMlEntity::getUpdateTime, LocalDateTime.now())
                .set(ContractProjectMlEntity::getDel, true)
                .set(ContractProjectMlEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(ContractProjectMlEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(ContractProjectMlEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }

    }

    @Override
    public String selectMaxDjbh() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,8);
        StringBuilder bef = new StringBuilder("CPB");
        LambdaQueryWrapper<ContractProjectMlEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(ContractProjectMlEntity::getGsdm, gsdm)
                .eq(ContractProjectMlEntity::getKjnd, kjnd)
                .likeRight(ContractProjectMlEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(ContractProjectMlEntity::getDjbh);

        List<ContractProjectMlEntity> list = list(ew);
        if(!list.isEmpty()){
            ContractProjectMlEntity ContractProjectMlEntity = list.get(0);
            maxBillCode = Integer.parseInt(ContractProjectMlEntity.getDjbh().substring(ContractProjectMlEntity.getDjbh().length()-3, ContractProjectMlEntity.getDjbh().length()));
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
    public PageInfo<ContractProjectMlVO> queryDqdList(SubscribeQryParam param) {
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();

        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<ContractProjectMlVO> list =baseMapper.queryDqdList(param,gsdm,kjnd);
        list.forEach(item -> {

            if (StringUtils.isNotBlank(item.getDjbh()) && item.getShzt() != null) {
                switch (item.getShzt()) {
                    case 1:
                        item.setQdzt("已签订，待提交");
                        break;
                    case 2:
                        item.setQdzt("已签订，待审核");
                        break;
                    case 3:
                        item.setQdzt("已签订，审核中");
                        break;
                    case 4:
                        item.setQdzt("申请完成");
                        break;
                    case 5:
                        item.setQdzt("已申请，审核退回");
                        break;
                    default:
                        item.setQdzt("未签订");
                        break;
                }
            } else {
                item.setQdzt("未签订");
            }
        });
        return new PageInfo<>(list);
    }

    @Override
    public ContractProjectMlDTO findByCgfabh(String cgfabh) {
        LambdaQueryWrapper<ContractProjectMlEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ContractProjectMlEntity::getCgfabh, cgfabh)
                .eq(ContractProjectMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ContractProjectMlEntity::getDel, false)
                .eq(ContractProjectMlEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .orderByDesc(ContractProjectMlEntity::getCreateTime);
        List<ContractProjectMlEntity> list = list(ew);
        if (list.isEmpty()) {
            return null;
        }else {
            return contractProjectMlEDMapStruct.toDTO(list.get(0));
        }
    }

    @Override
    public PageInfo<ContractProjectMlVO> queryContractList(ContractProjectQryParam param) {

        String gsdm = LoginInfo.getCurrCorpCode();

        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<ContractProjectMlVO> list =baseMapper.queryContractList(param,gsdm);
        list.forEach(item -> {
            if (item.getIsBeiAn()){
                item.setSfBeiAn("已备案");
            }else {
                item.setSfBeiAn("未备案");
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
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        ContractProjectMlDTO dto  = Optional.ofNullable(findByDjbh(param.getBillNo())).orElseThrow(() -> new GlobalException("项目申报单不存在！"));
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
                    //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
                    BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.CPB,
                            BillEventType.COMMONCHECK,Long.valueOf(dto.getId())
                            , dto.getDjbh(),dto.getXmbh(), null,DocumentStatus.QDJD.getModeCode());
                    applicationEventPublisher.publishEvent(billCommonEvent);
                    break;
                case "审核":
                    if (shzt == 4) {
                        //TODO 终审后修改金额 和附件
//                        PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(entity.getXmbh());
//                        xmxxDTO.setLczt(5);
//                        pmsXmxxEntityService.updateOne(xmxxDTO,entity.getXmbh());
                    }
                    dto.setShrid(LoginInfo.getCurrEmployeeCode());
                    dto.setShrmc(LoginInfo.getCurrEmployeeName());
                    dto.setShrq(LocalDateTime.now());
                    break;
                default:
                    break;
            }
        }
        ContractProjectMlEntity contractProjectMlEntity = contractProjectMlEDMapStruct.toEntity(dto);
        updateById(contractProjectMlEntity);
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
        return commonAuditMapper.validAuditNodeCommon("JSXMK.CONTRACT_PROJECT_ML",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
//        return commonAuditMapper.findCheckBillTotal("JSXMK.CONTRACT_PROJECT_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
//                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
        return 0L;
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param) {
        return queryCheckBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
        //TODO 合同暂时不需要审核 需要的时候直接打开注释即可
//        return baseMapper.queryCheckBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
//                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
//                .map(item -> {
//                    if (item != null) {
//                        AtomicInteger xh = new AtomicInteger(1);
//                        JSONArray jsonArray = new JSONArray();
//                        CheckBillVO checkBillVO = new CheckBillVO();
//                        BeanUtils.copyProperties(item, checkBillVO);
//                        List<ContractProjectGlmxDTO> contractProjectGlmxDTOS = contractProjectGlmxEntityService.findByDjbh(item.getBillNo());
//                        contractProjectGlmxDTOS.forEach(glmxDTO -> {
//                            int increment = xh.getAndIncrement();
//                            JSONObject json1 = new JSONObject();
//                            json1.put("label", "项目编号");
//                            json1.put("value",item.getXmbh());
//                            JSONObject json2 = new JSONObject();
//                            json2.put("label", "合同编号"+increment);
//                            json2.put("value",glmxDTO.getHtbh());
//                            JSONObject json3 = new JSONObject();
//                            json3.put("label","合同金额"+increment);
//                            json3.put("value",glmxDTO.getHtje());
//                            jsonArray.add(json1);
//                            jsonArray.add(json2);
//                            jsonArray.add(json3);
//                        });
//                        checkBillVO.setZhaiYaoList(jsonArray);
//                        checkBillVO.setBillType(BillnoType.CPB.getComment());
//                        checkBillVO.setBillTypeId(BillnoType.CPB.getBillType());
//                        return checkBillVO;
//                    }
//                    return null;
//                }).collect(Collectors.toList());
        return Collections.emptyList();
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
//        return commonAuditMapper.findLogTotal("JSXMK.CONTRACT_PROJECT_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
//                LoginInfo.getCurrEmployeeCode());
        return 0L;
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param) {
        return queryCheckedBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param, Long rn, Long total) {
        //TODO 合同暂时不需要审核 需要的时候直接打开注释即可
//        return baseMapper.queryCheckedBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
//                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
//                .map(item -> {
//                    if (item != null) {
//                        AtomicInteger xh = new AtomicInteger(1);
//                        JSONArray jsonArray = new JSONArray();
//                        CheckBillVO checkBillVO = new CheckBillVO();
//                        BeanUtils.copyProperties(item, checkBillVO);
//                        List<ContractProjectGlmxDTO> contractProjectGlmxDTOS = contractProjectGlmxEntityService.findByDjbh(item.getBillNo());
//                        contractProjectGlmxDTOS.forEach(glmxDTO -> {
//                            int increment = xh.getAndIncrement();
//                            JSONObject json1 = new JSONObject();
//                            json1.put("label", "项目编号");
//                            json1.put("value",item.getXmbh());
//                            JSONObject json2 = new JSONObject();
//                            json2.put("label", "合同编号"+increment);
//                            json2.put("value",glmxDTO.getHtbh());
//                            JSONObject json3 = new JSONObject();
//                            json3.put("label","合同金额"+increment);
//                            json3.put("value",glmxDTO.getHtje());
//                            jsonArray.add(json1);
//                            jsonArray.add(json2);
//                            jsonArray.add(json3);
//                        });
//                        checkBillVO.setZhaiYaoList(jsonArray);
//                        checkBillVO.setBillType(BillnoType.CPB.getComment());
//                        checkBillVO.setBillTypeId(BillnoType.CPB.getBillType());
//                        return checkBillVO;
//                    }
//                    return null;
//                }).collect(Collectors.toList());
        return Collections.emptyList();
    }

    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {

        ContractProjectMlDTO contractProjectMlDTO = findByDjbh(moduleNO);
        ContractProjectMlVO contractProjectMlVO = contractProjectMlDVMapStruct.toVO(contractProjectMlDTO);

        List<ContractProjectGlmxDTO> contractProjectGlmxDTOS = contractProjectGlmxEntityService.findByDjbh(moduleNO);
        List<ContractProjectGlmxVO> contractProjectGlmxVOS = contractProjectGlmxDVMapStruct.toVO(contractProjectGlmxDTOS);

        ContractProjectBillParam param = new ContractProjectBillParam();
        param.setContractProjectMlVO(contractProjectMlVO);
        param.setContractProjectGlmxVOList(contractProjectGlmxVOS);
        return param;
    }


    @Override
    public Long findMyApplicationsTotal(QueryCheckParam param) {
        return commonAuditMapper.findMyApplicationsTotal("JSXMK.CONTRACT_PROJECT_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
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
                        AtomicInteger xh = new AtomicInteger(1);
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        List<ContractProjectGlmxDTO> contractProjectGlmxDTOS = contractProjectGlmxEntityService.findByDjbh(item.getBillNo());
                        contractProjectGlmxDTOS.forEach(glmxDTO -> {
                            int increment = xh.getAndIncrement();
                            JSONObject json1 = new JSONObject();
                            json1.put("label", "项目编号");
                            json1.put("value",item.getXmbh());
                            JSONObject json2 = new JSONObject();
                            json2.put("label", "合同编号"+increment);
                            json2.put("value",glmxDTO.getHtbh());
                            JSONObject json3 = new JSONObject();
                            json3.put("label","合同金额"+increment);
                            json3.put("value",glmxDTO.getHtje());
                            jsonArray.add(json1);
                            jsonArray.add(json2);
                            jsonArray.add(json3);
                        });
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.CPB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.CPB.getBillType());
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




