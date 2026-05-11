package com.gg.grp.paymentProject.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.acceptance.dto.AcceptanceAdvanceApplyDTO;
import com.gg.grp.acceptance.model.AcceptanceAdvanceApplyMlEntity;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.mapper.CommonAuditMapper;
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.paymentProject.dto.PayProjectMlDTO;
import com.gg.grp.paymentProject.mapStruct.PayProjectMlDVMapStruct;
import com.gg.grp.paymentProject.mapStruct.PayProjectMlEDMapStruct;
import com.gg.grp.paymentProject.model.PayProjectMlEntity;
import com.gg.grp.paymentProject.param.PayParam;
import com.gg.grp.paymentProject.service.PayProjectMlEntityService;
import com.gg.grp.paymentProject.mapper.PayProjectMlEntityMapper;
import com.gg.grp.paymentProject.vo.PayProjectMlVO;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【PAY_PROJECT_ML(项目支付申请单)】的数据库操作Service实现
* @createDate 2025-12-18 11:16:38
*/
@Service("payProjectMlEntityServiceImpl")
@RequiredArgsConstructor
public class PayProjectMlEntityServiceImpl extends ServiceImpl<PayProjectMlEntityMapper, PayProjectMlEntity>
    implements PayProjectMlEntityService, ProjectLifeService, ProjectUpdateAudit, CheckBillMet {

    private final PayProjectMlEDMapStruct payProjectMlEDMapStruct;
    private final AttachmentService attachmentService;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final CommonAuditMapper commonAuditMapper;
    private final PayProjectMlDVMapStruct payProjectMlDVMapStruct;
    @Override
    public PageInfo<PayProjectMlVO> queryNeedPayList(PayParam param) {
        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<PayProjectMlVO> list = baseMapper.queryNeedPayList(param, LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), LoginInfo.getCurEmployeeCode());
        list.forEach(item -> {
            if ("1".equals(item.getIsBeian())){
                item.setIsBeian("是");
            }
            if ("0".equals(item.getIsBeian())){
                item.setIsBeian("否");
            }
            List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.CPB.getModCode(), item.getHtbh(), "签订项目","合同附件");
            JSONArray jsonArray = new JSONArray();
            attachmentVOS.forEach(attachmentVO -> {
                JSONObject json1 = new JSONObject();
                json1.put("label",attachmentVO.getName());
                json1.put("value",attachmentVO.getDownloadUrl());
                jsonArray.add(json1);
            });
            item.setFileDownloadList(jsonArray);
            item.setHtjeJedx(AmountToChineseUtil.convert(item.getHtje()));
            item.setCgMoneyJedx(AmountToChineseUtil.convert(item.getCgMoney()));
            item.setHtyfkjeJedx(AmountToChineseUtil.convert(item.getHtyfkje()));
            item.setXfkzjeJedx(AmountToChineseUtil.convert(item.getXfkzje()));
            item.setBczfjeJedx(AmountToChineseUtil.convert(item.getBczfje()));
            item.setYfkzjeJedx(AmountToChineseUtil.convert(item.getYfkzje()));
        });
        return new PageInfo<>(list);
    }

    @Override
    public PayProjectMlDTO saveOne(PayProjectMlDTO payProjectMlDTO, String djbh) {
        try {
            // 设置创建相关信息
            payProjectMlDTO.setGsdm(LoginInfo.getCurrCorpCode());
            payProjectMlDTO.setKjnd(LoginInfo.getCurrAccountantYear());
            payProjectMlDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            payProjectMlDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            payProjectMlDTO.setCreateTime(LocalDateTime.now());
            payProjectMlDTO.setDjbh(djbh);
            payProjectMlDTO.setTbnd(LoginInfo.getCurrAccountantYear());
            payProjectMlDTO.setTbrdm(LoginInfo.getCurrEmployeeCode());
            payProjectMlDTO.setTbrmc(LoginInfo.getCurrEmployeeName());
            payProjectMlDTO.setTbbmdm(LoginInfo.getCurrDeptCode());
            payProjectMlDTO.setTbbmmc(LoginInfo.getCurrDeptName());
            payProjectMlDTO.setHtjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getHtje()));
            payProjectMlDTO.setCgMoneyJedx(AmountToChineseUtil.convert(payProjectMlDTO.getCgMoney()));
            payProjectMlDTO.setHtyfkjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getHtyfkje()));
            payProjectMlDTO.setXfkzjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getXfkzje()));
            payProjectMlDTO.setBczfjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getBczfje()));
            payProjectMlDTO.setShzt(BillCheckStatusEnum.SAVE.getStatus());
            payProjectMlDTO.setFlowCode(DocumentStatus.PPB.getFlowCode());
            payProjectMlDTO.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            payProjectMlDTO.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
            PayProjectMlEntity  entity = payProjectMlEDMapStruct.toEntity(payProjectMlDTO);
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
    public PayProjectMlDTO updateOne(PayProjectMlDTO payProjectMlDTO, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        payProjectMlDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        payProjectMlDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        payProjectMlDTO.setUpdateTime(LocalDateTime.now());
        payProjectMlDTO.setHtjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getHtje()));
        payProjectMlDTO.setCgMoneyJedx(AmountToChineseUtil.convert(payProjectMlDTO.getCgMoney()));
        payProjectMlDTO.setHtyfkjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getHtyfkje()));
        payProjectMlDTO.setXfkzjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getXfkzje()));
        payProjectMlDTO.setBczfjeJedx(AmountToChineseUtil.convert(payProjectMlDTO.getBczfje()));
        PayProjectMlEntity entity = payProjectMlEDMapStruct.toEntity(payProjectMlDTO);

        LambdaUpdateWrapper<PayProjectMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PayProjectMlEntity::getDjbh, djbh)
                .eq(PayProjectMlEntity::getGsdm, gsdm)
                .eq(PayProjectMlEntity::getDel, false)
                .eq(PayProjectMlEntity::getKjnd, kjnd);

        boolean updated = update(entity, ew);
//        UpdateAttachmentRelUtils.updateRel(BillnoType.AAB, djbh);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public PayProjectMlDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<PayProjectMlEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PayProjectMlEntity::getDjbh, djbh)
                .eq(PayProjectMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PayProjectMlEntity::getDel, false);
        return payProjectMlEDMapStruct.toDTO(getOne(ew));
    }

    @Override
    public String selectMaxDjbh() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,8);
        StringBuilder bef = new StringBuilder("PPB");
        LambdaQueryWrapper<PayProjectMlEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(PayProjectMlEntity::getGsdm, gsdm)
                .eq(PayProjectMlEntity::getKjnd, kjnd)
                .likeRight(PayProjectMlEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(PayProjectMlEntity::getDjbh);

        List<PayProjectMlEntity> list = list(ew);
        if(!list.isEmpty()){
            PayProjectMlEntity entity = list.get(0);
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
        LambdaUpdateWrapper<PayProjectMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PayProjectMlEntity::getDjbh, djbh)
                .eq(PayProjectMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PayProjectMlEntity::getDel, false)
                .set(PayProjectMlEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(PayProjectMlEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(PayProjectMlEntity::getUpdateTime, LocalDateTime.now())
                .set(PayProjectMlEntity::getDel, true)
                .set(PayProjectMlEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(PayProjectMlEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(PayProjectMlEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }

    @Override
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        PayProjectMlDTO dto  = Optional.ofNullable(findByDjbh(param.getBillNo())).orElseThrow(() -> new GlobalException("项目申报单不存在！"));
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
                        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.PPB,
                                BillEventType.COMMONCHECK,Long.valueOf(dto.getId())
                                , dto.getDjbh(),dto.getXmbh(), null,DocumentStatus.PPB.getModeCode());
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
        PayProjectMlEntity entity = payProjectMlEDMapStruct.toEntity(dto);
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
        return commonAuditMapper.validAuditNodeCommon("JSXMK.PAY_PROJECT_ML",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }
    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        PayProjectMlDTO dto = findByDjbh(moduleNO);
        return payProjectMlDVMapStruct.toVO(dto);
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return commonAuditMapper.findCheckBillTotal("JSXMK.PAY_PROJECT_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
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
                        JSONObject json4 = new JSONObject();
                        json4.put("label", "付款方式");
                        json4.put("value", item.getFkfsmc());
                        JSONObject json5 = new JSONObject();
                        json5.put("label", "合同预付款金额");
                        json5.put("value", item.getHtyfkje() != null ? item.getHtyfkje() : 0);
                        JSONObject json6 = new JSONObject();
                        json6.put("label", "需付款总金额");
                        json6.put("value", item.getXfkzje() != null ? item.getXfkzje() : 0);
                        JSONObject json7 = new JSONObject();
                        json7.put("label", "本次支付金额");
                        json7.put("value", item.getBczfje() != null ? item.getBczfje() : 0);
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        jsonArray.add(json6);
                        jsonArray.add(json7);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.PPB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.PPB.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return commonAuditMapper.findLogTotal("JSXMK.PAY_PROJECT_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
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
                        JSONObject json4 = new JSONObject();
                        json4.put("label", "付款方式");
                        json4.put("value", item.getFkfsmc());
                        JSONObject json5 = new JSONObject();
                        json5.put("label", "合同预付款金额");
                        json5.put("value", item.getHtyfkje() != null ? item.getHtyfkje() : 0);
                        JSONObject json6 = new JSONObject();
                        json6.put("label", "需付款总金额");
                        json6.put("value", item.getXfkzje() != null ? item.getXfkzje() : 0);
                        JSONObject json7 = new JSONObject();
                        json7.put("label", "本次支付金额");
                        json7.put("value", item.getBczfje() != null ? item.getBczfje() : 0);
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        jsonArray.add(json6);
                        jsonArray.add(json7);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.PPB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.PPB.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findMyApplicationsTotal(QueryCheckParam param) {
        return commonAuditMapper.findMyApplicationsTotal("JSXMK.PAY_PROJECT_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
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
                        JSONObject json4 = new JSONObject();
                        json4.put("label", "付款方式");
                        json4.put("value", item.getFkfsmc());
                        JSONObject json5 = new JSONObject();
                        json5.put("label", "合同预付款金额");
                        json5.put("value", item.getHtyfkje() != null ? item.getHtyfkje() : 0);
                        JSONObject json6 = new JSONObject();
                        json6.put("label", "需付款总金额");
                        json6.put("value", item.getXfkzje() != null ? item.getXfkzje() : 0);
                        JSONObject json7 = new JSONObject();
                        json7.put("label", "本次支付金额");
                        json7.put("value", item.getBczfje() != null ? item.getBczfje() : 0);
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        jsonArray.add(json6);
                        jsonArray.add(json7);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.PPB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.PPB.getBillType());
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




