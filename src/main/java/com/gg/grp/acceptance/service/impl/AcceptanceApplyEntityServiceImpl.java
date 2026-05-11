package com.gg.grp.acceptance.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.acceptance.dto.AcceptanceApplyDTO;
import com.gg.grp.acceptance.mapStruct.AcceptanceApplyDVMapStruct;
import com.gg.grp.acceptance.mapStruct.AcceptanceApplyEDMapStruct;
import com.gg.grp.acceptance.model.AcceptanceApplyEntity;
import com.gg.grp.acceptance.service.AcceptanceApplyEntityService;
import com.gg.grp.acceptance.mapper.AcceptanceApplyEntityMapper;
import com.gg.grp.acceptance.vo.AcceptanceApplyVO;
import com.gg.grp.argument.dto.LzglMlDTO;
import com.gg.grp.argument.model.LzglMlEntity;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.base.utils.UpdateAttachmentRelUtils;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.mapper.CommonAuditMapper;
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.service.PubObjFlowEntityService;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.contract.dto.ContractProjectGlmxDTO;
import com.gg.grp.contract.dto.ContractProjectMlDTO;
import com.gg.grp.contract.model.ContractProjectMlEntity;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.service.PmsXmxxEntityService;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【ACCEPTANCE_APPLY_ML(验收申请单目录表)】的数据库操作Service实现
* @createDate 2025-12-16 17:23:24
*/
@Service("acceptanceApplyEntityServiceImpl")
@RequiredArgsConstructor
public class AcceptanceApplyEntityServiceImpl extends ServiceImpl<AcceptanceApplyEntityMapper, AcceptanceApplyEntity>
    implements AcceptanceApplyEntityService, ProjectLifeService, ProjectUpdateAudit, CheckBillMet {

    private final AcceptanceApplyEDMapStruct acceptanceApplyEDMapStruct;
    private final AcceptanceApplyDVMapStruct acceptanceApplyDVMapStruct;
    private final CommonAuditMapper commonAuditMapper;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final PmsXmxxEntityService pmsXmxxEntityService;
    private final PubObjFlowEntityService pubObjFlowEntityService;


    @Override
    public PageInfo<AcceptanceApplyVO> queryDyysApplyList(SubscribeQryParam dto) {
        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
        List<AcceptanceApplyVO> list = baseMapper.queryDyysApplyList1(dto, LoginInfo.getCurrCorpCode(), LoginInfo.getCurEmployeeCode());
        list.forEach(item -> {
            if ("1".equals(item.getIsEncryptionDog())){
                item.setIsEncryptionDog("是");
            }
            if ("0".equals(item.getIsEncryptionDog())){
                item.setIsEncryptionDog("否");
            }
            if (StringUtils.isNotBlank(item.getDjbh()) && item.getShzt() != null) {
                switch (item.getShzt()) {
                    case 1:
                        item.setApplyState("已申请，待提交");
                        break;
                    case 2:
                        item.setApplyState("已申请，待审核");
                        break;
                    case 3:
                        item.setApplyState("已申请，审核中");
                        break;
                    case 4:
                        item.setApplyState("申请完成");
                        break;
                    case 5:
                        item.setApplyState("已申请，审核退回");
                        break;
                    default:
                        item.setApplyState("待申请");
                        break;
                }
            } else {
                item.setApplyState("待申请");
            }
        });
        return new PageInfo<>(list);
    }
    @Override
    public PageInfo<AcceptanceApplyVO> queryDysApplyList(SubscribeQryParam dto) {
        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
        List<AcceptanceApplyVO> list = baseMapper.queryDysApplyList1(dto, LoginInfo.getCurrCorpCode(), LoginInfo.getCurEmployeeCode());
        list.forEach(item -> {
            if ("1".equals(item.getIsEncryptionDog())){
                item.setIsEncryptionDog("是");
            }
            if ("0".equals(item.getIsEncryptionDog())){
                item.setIsEncryptionDog("否");
            }
            if (StringUtils.isNotBlank(item.getDjbh()) && item.getShzt() != null) {
                switch (item.getShzt()) {
                    case 1:
                        item.setApplyState("已申请，待提交");
                        break;
                    case 2:
                        item.setApplyState("已申请，待审核");
                        break;
                    case 3:
                        item.setApplyState("已申请，审核中");
                        break;
                    case 4:
                        item.setApplyState("申请完成");
                        break;
                    case 5:
                        item.setApplyState("已申请，审核退回");
                        break;
                    default:
                        item.setApplyState("待申请");
                        break;
                }
            } else {
                item.setApplyState("未申请");
            }
        });
        return new PageInfo<>(list);
    }

    @Override
    public AcceptanceApplyDTO saveOne(AcceptanceApplyDTO acceptanceApplyDTO, String djbh) {
        try {
            // 设置创建相关信息
            acceptanceApplyDTO.setGsdm(LoginInfo.getCurrCorpCode());
            acceptanceApplyDTO.setKjnd(LoginInfo.getCurrAccountantYear());
            acceptanceApplyDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            acceptanceApplyDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            acceptanceApplyDTO.setCreateTime(LocalDateTime.now());
            acceptanceApplyDTO.setDjbh(djbh);
            acceptanceApplyDTO.setTbnd(LoginInfo.getCurrAccountantYear());
            acceptanceApplyDTO.setTbrdm(LoginInfo.getCurrEmployeeCode());
            acceptanceApplyDTO.setTbrmc(LoginInfo.getCurrEmployeeName());
            acceptanceApplyDTO.setTbbmdm(LoginInfo.getCurrDeptCode());
            acceptanceApplyDTO.setTbbmmc(LoginInfo.getCurrDeptName());
            acceptanceApplyDTO.setHtjeJedx(AmountToChineseUtil.convert(acceptanceApplyDTO.getHtje()));
            acceptanceApplyDTO.setShzt(BillCheckStatusEnum.SAVE.getStatus());
            acceptanceApplyDTO.setFlowCode(DocumentStatus.AAB.getFlowCode());
            acceptanceApplyDTO.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            acceptanceApplyDTO.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
            AcceptanceApplyEntity  entity = acceptanceApplyEDMapStruct.toEntity(acceptanceApplyDTO);
            entity.setId(null);
            boolean saved = save(entity);
//            UpdateAttachmentRelUtils.updateRel(BillnoType.AAB, djbh);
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
    public AcceptanceApplyDTO updateOne(AcceptanceApplyDTO acceptanceApplyDTO, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        acceptanceApplyDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        acceptanceApplyDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        acceptanceApplyDTO.setUpdateTime(LocalDateTime.now());
        acceptanceApplyDTO.setHtjeJedx(AmountToChineseUtil.convert(acceptanceApplyDTO.getHtje()));
        AcceptanceApplyEntity entity = acceptanceApplyEDMapStruct.toEntity(acceptanceApplyDTO);

        LambdaUpdateWrapper<AcceptanceApplyEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(AcceptanceApplyEntity::getDjbh, djbh)
                .eq(AcceptanceApplyEntity::getGsdm, gsdm)
                .eq(AcceptanceApplyEntity::getDel, false);

        boolean updated = update(entity, ew);
        UpdateAttachmentRelUtils.updateRel(BillnoType.AAB, djbh);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public AcceptanceApplyDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<AcceptanceApplyEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(AcceptanceApplyEntity::getDjbh, djbh)
                .eq(AcceptanceApplyEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(AcceptanceApplyEntity::getDel, false);
//                .eq(AcceptanceApplyEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        return acceptanceApplyEDMapStruct.toDTO(getOne(ew));
    }

    @Override
    public String selectMaxDjbh() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,8);
        StringBuilder bef = new StringBuilder("AAB");
        LambdaQueryWrapper<AcceptanceApplyEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(AcceptanceApplyEntity::getGsdm, gsdm)
                .eq(AcceptanceApplyEntity::getKjnd, kjnd)
                .likeRight(AcceptanceApplyEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(AcceptanceApplyEntity::getDjbh);

        List<AcceptanceApplyEntity> list = list(ew);
        if(!list.isEmpty()){
            AcceptanceApplyEntity entity = list.get(0);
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
    public void del(String djbh) {
        LambdaUpdateWrapper<AcceptanceApplyEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(AcceptanceApplyEntity::getDjbh, djbh)
                .eq(AcceptanceApplyEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(AcceptanceApplyEntity::getDel, false)
                .set(AcceptanceApplyEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(AcceptanceApplyEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(AcceptanceApplyEntity::getUpdateTime, LocalDateTime.now())
                .set(AcceptanceApplyEntity::getDel, true)
                .set(AcceptanceApplyEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(AcceptanceApplyEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(AcceptanceApplyEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }

    @Override
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        AcceptanceApplyDTO dto  = Optional.ofNullable(findByDjbh(param.getBillNo())).orElseThrow(() -> new GlobalException("项目申报单不存在！"));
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
                    //获取项目申报的项目小组成员的信息列表
                    AcceptanceApplyDTO applyDTO = findByDjbh(param.getBillNo());
                    String xmbh = applyDTO.getXmbh();
                    PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(xmbh);
                    if (xmxxDTO != null ) {
                        // 提取项目负责人代码字段并拼接成以逗号开头和结尾的 shrdm 字符串
                        String shrdm = com.gg.grp.base.utils.StringUtils.formatXmfzrdm(xmxxDTO.getXmfzrdm());
                        // 提取项目负责人名称字段并拼接成中间用逗号分隔的 shrmc 字符串
                        String shrmc = com.gg.grp.base.utils.StringUtils.formatXmfzrmc(xmxxDTO.getXmfzrmc());
                        //TODO 方案一、配置一条专家审核的节点 审核人初始为空 提交时修改 查询最后一条审核流程
                        PubObjFlowEntity pubObjFlowEntity = pubObjFlowEntityService.selectNowNodeByCon(
                                flowCode, String.valueOf(BillnoType.AAB.getCode()), param.getBillNo(), 1);
                        pubObjFlowEntity.setShr1(shrdm);
                        pubObjFlowEntity.setShrmc(shrmc);
                        PubObjFlowEntity flowEntity = new PubObjFlowEntity();
                        //4.储存PUB_OBJ_FLOW
                        flowEntity.setPofId(UUID.randomUUID().toString().toUpperCase());
                        flowEntity.setGsdm(LoginInfo.getCurrCorpCode());
                        flowEntity.setKjnd(LoginInfo.getCurrAccountantYear());
                        flowEntity.setModcode(BillnoType.AAB.getModCode());
                        flowEntity.setDjlx(String.valueOf(BillnoType.AAB.getCode()));
                        flowEntity.setDjh(param.getBillNo());
                        flowEntity.setFlowcode(flowCode);
                        flowEntity.setShr1(shrdm);
                        flowEntity.setShrmc(shrmc);
                        //TODO 当前节点 先写死100
                        flowEntity.setAuditFlag("100");
                        //获取下一个节点
                        flowEntity.setAuditAftFlag(pubObjFlowEntity.getAuditFlag());
                        flowEntity.setIsaudit("0");
                        flowEntity.setSpecificCheckPerson("");
                        flowEntity.setNodeName("项目负责人审核");
                        //设置会签标识
                        flowEntity.setCountersignFlag(true);
                        pubObjFlowEntityService.insert(flowEntity);
                        dto.setNextShjd(100);
                    }
                    break;
                case "审核":
                    if (shzt == 4) {
                        //TODO 终审后修改金额 和附件
//                        PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(entity.getXmbh());
//                        xmxxDTO.setLczt(5);
//                        pmsXmxxEntityService.updateOne(xmxxDTO,entity.getXmbh());
                        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
                        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.AAB,
                                BillEventType.COMMONCHECK,Long.valueOf(dto.getId())
                                , dto.getDjbh(),dto.getXmbh(), null,DocumentStatus.YSJD.getModeCode());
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
        AcceptanceApplyEntity entity = acceptanceApplyEDMapStruct.toEntity(dto);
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
        return commonAuditMapper.validAuditNodeCommon("JSXMK.ACCEPTANCE_APPLY_ML",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        AcceptanceApplyDTO dto = findByDjbh(moduleNO);
        return acceptanceApplyDVMapStruct.toVO(dto);
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return commonAuditMapper.findCheckBillTotal("JSXMK.ACCEPTANCE_APPLY_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param) {
        return queryCheckBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
        AtomicInteger xh = new AtomicInteger(1);
        return baseMapper.queryCheckBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put("label", "项目名称");
                        json1.put("value", item.getXmmc() != null ? item.getXmmc() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "采购方案名称");
                        json2.put("value", item.getCgfamc() != null ? item.getCgfamc() : "");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "合同金额");
                        json3.put("value", item.getHtje() != null ? item.getHtje() : 0);
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.AAB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.AAB.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return commonAuditMapper.findLogTotal("JSXMK.ACCEPTANCE_APPLY_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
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
                        json1.put("label", "项目名称");
                        json1.put("value", item.getXmmc() != null ? item.getXmmc() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "采购方案名称");
                        json2.put("value", item.getCgfamc() != null ? item.getCgfamc() : "");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "合同金额");
                        json3.put("value", item.getHtje() != null ? item.getHtje() : 0);
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.AAB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.AAB.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findMyApplicationsTotal(QueryCheckParam param) {
        return commonAuditMapper.findMyApplicationsTotal("JSXMK.ACCEPTANCE_APPLY_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param) {
        return queryMyApplications(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param, Long rn, Long total) {
        AtomicInteger xh = new AtomicInteger(1);
        return baseMapper.queryMyApplications(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put("label", "项目名称");
                        json1.put("value", item.getXmmc() != null ? item.getXmmc() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "采购方案名称");
                        json2.put("value", item.getCgfamc() != null ? item.getCgfamc() : "");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "合同金额");
                        json3.put("value", item.getHtje() != null ? item.getHtje() : 0);
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.AAB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.AAB.getBillType());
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




