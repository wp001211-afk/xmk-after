package com.gg.grp.acceptance.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.gg.grp.acceptance.dto.AcceptanceAdvanceApplyDTO;
import com.gg.grp.acceptance.dto.AcceptanceApplyDTO;
import com.gg.grp.acceptance.mapStruct.AcceptanceAdvanceDVMapStruct;
import com.gg.grp.acceptance.mapStruct.AcceptanceAdvanceEDMapStruct;
import com.gg.grp.acceptance.mapStruct.AcceptanceApplyEDMapStruct;
import com.gg.grp.acceptance.model.AcceptanceApplyEntity;
import com.gg.grp.acceptance.service.AcceptanceAdvanceApplyMlEntityService;
import com.gg.grp.argument.dto.LzglZjxxDTO;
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
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.service.PmsGroupMemberEntityService;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import lombok.RequiredArgsConstructor;
import lombok.experimental.PackagePrivate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.acceptance.mapper.AcceptanceAdvanceApplyMlEntityMapper;
import com.gg.grp.acceptance.model.AcceptanceAdvanceApplyMlEntity;

/**
 * @author: WangPeng
 * @createTime: 2026/01/17 16:34
 * @description:
 * @version: v1.0
 */
@Service("acceptanceAdvanceApplyMlEntityServiceImpl")
@RequiredArgsConstructor
public class AcceptanceAdvanceApplyMlEntityServiceImpl extends ServiceImpl<AcceptanceAdvanceApplyMlEntityMapper, AcceptanceAdvanceApplyMlEntity>
        implements AcceptanceAdvanceApplyMlEntityService, ProjectLifeService, ProjectUpdateAudit, CheckBillMet {

    private final AcceptanceAdvanceEDMapStruct mapStruct;
    private final AcceptanceAdvanceDVMapStruct acceptanceAdvanceDVMapStruct;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final CommonAuditMapper commonAuditMapper;
    private final PubObjFlowEntityService pubObjFlowEntityService;
    private final PmsGroupMemberEntityService pmsGroupMemberEntityService;

    @Override
    public int updateBatch(List<AcceptanceAdvanceApplyMlEntity> list) {
        return baseMapper.updateBatch(list);
    }
    @Override
    public int updateBatchSelective(List<AcceptanceAdvanceApplyMlEntity> list) {
        return baseMapper.updateBatchSelective(list);
    }
    @Override
    public int batchInsert(List<AcceptanceAdvanceApplyMlEntity> list) {
        return baseMapper.batchInsert(list);
    }

    @Override
    public AcceptanceAdvanceApplyDTO saveOne(AcceptanceAdvanceApplyDTO dto, String djbh) {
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
            dto.setHtjeJedx(AmountToChineseUtil.convert(dto.getHtje()));
            dto.setShzt(BillCheckStatusEnum.SAVE.getStatus());
            dto.setFlowCode(DocumentStatus.YYS.getFlowCode());
            dto.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            dto.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
            AcceptanceAdvanceApplyMlEntity entity = mapStruct.toEntity(dto);
            entity.setId(null);
            boolean saved = save(entity);
//            UpdateAttachmentRelUtils.updateRel(BillnoType., djbh);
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
    public AcceptanceAdvanceApplyDTO updateOne(AcceptanceAdvanceApplyDTO dto, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();

        // 设置更新相关信息
        dto.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        dto.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        dto.setUpdateTime(LocalDateTime.now());
        dto.setHtjeJedx(AmountToChineseUtil.convert(dto.getHtje()));
        AcceptanceAdvanceApplyMlEntity entity = mapStruct.toEntity(dto);

        LambdaUpdateWrapper<AcceptanceAdvanceApplyMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(AcceptanceAdvanceApplyMlEntity::getDjbh, djbh)
                .eq(AcceptanceAdvanceApplyMlEntity::getGsdm, gsdm)
                .eq(AcceptanceAdvanceApplyMlEntity::getDel, false);

        boolean updated = update(entity, ew);
        UpdateAttachmentRelUtils.updateRel(BillnoType.YYS, djbh);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public AcceptanceAdvanceApplyDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<AcceptanceAdvanceApplyMlEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(AcceptanceAdvanceApplyMlEntity::getDjbh, djbh)
                .eq(AcceptanceAdvanceApplyMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(AcceptanceAdvanceApplyMlEntity::getDel, false);
//                .eq(AcceptanceAdvanceApplyMlEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        return mapStruct.toDTO(getOne(ew));
    }

    @Override
    public String selectMaxDjbh() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,8);
        StringBuilder bef = new StringBuilder("YYS");
        LambdaQueryWrapper<AcceptanceAdvanceApplyMlEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(AcceptanceAdvanceApplyMlEntity::getGsdm, gsdm)
                .eq(AcceptanceAdvanceApplyMlEntity::getKjnd, kjnd)
                .likeRight(AcceptanceAdvanceApplyMlEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(AcceptanceAdvanceApplyMlEntity::getDjbh);

        List<AcceptanceAdvanceApplyMlEntity> list = list(ew);
        if(!list.isEmpty()){
            AcceptanceAdvanceApplyMlEntity entity = list.get(0);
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
        LambdaUpdateWrapper<AcceptanceAdvanceApplyMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(AcceptanceAdvanceApplyMlEntity::getDjbh, djbh)
                .eq(AcceptanceAdvanceApplyMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(AcceptanceAdvanceApplyMlEntity::getDel, false)
                .set(AcceptanceAdvanceApplyMlEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(AcceptanceAdvanceApplyMlEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(AcceptanceAdvanceApplyMlEntity::getUpdateTime, LocalDateTime.now())
                .set(AcceptanceAdvanceApplyMlEntity::getDel, true)
                .set(AcceptanceAdvanceApplyMlEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(AcceptanceAdvanceApplyMlEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(AcceptanceAdvanceApplyMlEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }

    @Override
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        AcceptanceAdvanceApplyDTO dto  = Optional.ofNullable(findByDjbh(param.getBillNo())).orElseThrow(() -> new GlobalException("项目申报单不存在！"));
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
                    String shrdm;
                    String shrmc;
                    //获取项目建设小组信息列表
                    List<PmsGroupMemberDTO> groupMemberDTOS = pmsGroupMemberEntityService.findByBid(dto.getXmbh());
                    if (groupMemberDTOS != null && !groupMemberDTOS.isEmpty()) {
                        // 提取 zjZh 字段并拼接成以逗号开头和结尾的 shrdm 字符串
                        shrdm = "," + groupMemberDTOS.stream()
                                .map(PmsGroupMemberDTO::getGroupMemberId)
                                .filter(StringUtils::isNotBlank)
                                .collect(Collectors.joining(",")) + ",";
                        // 提取 zjxm 字段并拼接成中间用逗号分隔的 shrmc 字符串
                        shrmc = groupMemberDTOS.stream()
                                .map(PmsGroupMemberDTO::getGroupMemberName)
                                .filter(StringUtils::isNotBlank)
                                .collect(Collectors.joining(","));
                    } else {
                        // 如果项目建设小组信息为空，则设置默认值
                        shrdm = ",2014001,";
                        shrmc = "管理员";
                    }

                    //TODO 方案一、配置一条专家审核的节点 审核人初始为空 提交时修改 查询最后一条审核流程
                    PubObjFlowEntity pubObjFlowEntity = pubObjFlowEntityService.selectNextNodeByCon(flowCode,  String.valueOf(BillnoType.YYS.getCode()), param.getBillNo(), AuditStatusConstants.END_CHECK_NODE);
                    pubObjFlowEntity.setShr1(shrdm);
                    pubObjFlowEntity.setShrmc(shrmc);
                    pubObjFlowEntityService.updateNextNodeByCon(pubObjFlowEntity, flowCode,  String.valueOf(BillnoType.YYS.getCode()), param.getBillNo(), AuditStatusConstants.END_CHECK_NODE);
                    break;
                case "审核":
                    if (shzt == 4) {
                        //TODO 终审后修改金额 和附件
//                        PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(entity.getXmbh());
//                        xmxxDTO.setLczt(5);
//                        pmsXmxxEntityService.updateOne(xmxxDTO,entity.getXmbh());
                        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
                        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.YYS,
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
        AcceptanceAdvanceApplyMlEntity entity = mapStruct.toEntity(dto);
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
        return commonAuditMapper.validAuditNodeCommon("JSXMK.ACCEPTANCE_ADVANCE_APPLY_ML",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        AcceptanceAdvanceApplyDTO dto = findByDjbh(moduleNO);
        return acceptanceAdvanceDVMapStruct.toVO(dto);
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return commonAuditMapper.findCheckBillTotal("JSXMK.ACCEPTANCE_ADVANCE_APPLY_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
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
                        checkBillVO.setBillType(BillnoType.YYS.getComment());
                        checkBillVO.setBillTypeId(BillnoType.YYS.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return commonAuditMapper.findLogTotal("JSXMK.ACCEPTANCE_ADVANCE_APPLY_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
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
                        checkBillVO.setBillType(BillnoType.YYS.getComment());
                        checkBillVO.setBillTypeId(BillnoType.YYS.getBillType());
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
                        checkBillVO.setBillType(BillnoType.YYS.getComment());
                        checkBillVO.setBillTypeId(BillnoType.YYS.getBillType());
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
