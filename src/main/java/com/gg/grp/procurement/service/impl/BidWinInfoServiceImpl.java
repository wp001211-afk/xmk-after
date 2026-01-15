package com.gg.grp.procurement.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.mapper.CommonAuditMapper;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.procurement.mapper.BidWinInfoMapper;
import com.gg.grp.procurement.model.dto.BidWinInfoDTO;
import com.gg.grp.procurement.model.pojo.BidDocumentUpload;
import com.gg.grp.procurement.model.pojo.BidWinInfo;
import com.gg.grp.procurement.model.vo.BidDocumentUploadVO;
import com.gg.grp.procurement.model.vo.BidWinInfoVO;
import com.gg.grp.procurement.model.vo.ConfirmationNoticeVO;
import com.gg.grp.procurement.service.IBidWinInfoService;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.gg.grp.subscribe.dto.SgProcurementInformationDTO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.gg.grp.subscribe.service.SgProcurementInformationEntityService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 中标信息录入表Service业务层处理
 * @author 123
 */
@Service("bidWinInfoServiceImpl")
public class BidWinInfoServiceImpl extends ServiceImpl<BidWinInfoMapper, BidWinInfo>
        implements IBidWinInfoService, ProjectUpdateAudit, ProjectLifeService, CheckBillMet {

    private static final String DATE_PATTERN = "yyyy-MM-dd";
    @Autowired
    private AttachmentService attachmentService;
    @Autowired
    SgProcurementInformationEntityService sgProcurementInformationEntityService;
    @Autowired
    private CommonAuditMapper commonAuditMapper;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Override
    public IPage<BidWinInfoVO> selectBidWinInfoPage(BidWinInfoDTO dto) {
        Page<BidWinInfo> page = dto.getPage();
        String keyword = dto.getKeyword();

        LambdaQueryWrapper<BidWinInfo> queryWrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            queryWrapper.and(wrapper ->
                    wrapper.like(BidWinInfo::getXmmc, keyword)
                            .or()
                            .like(BidWinInfo::getXmbh, keyword)
                            .or()
                            .like(BidWinInfo::getBsbh, keyword)
                            .or()
                            .like(BidWinInfo::getDjbh, keyword)
                            .or()
                            .like(BidWinInfo::getZbdw, keyword)
                            .or()
                            .like(BidWinInfo::getCgfabh, keyword)
                            .or()
                            .like(BidWinInfo::getCgfamc, keyword));
        }

        queryWrapper.eq(StringUtils.hasText(dto.getGsdm()), BidWinInfo::getGsdm, dto.getGsdm())
                .like(StringUtils.hasText(dto.getKjnd()), BidWinInfo::getKjnd, dto.getKjnd())
                .eq(StringUtils.hasText(dto.getSsrid()), BidWinInfo::getSsrid, dto.getSsrid())
                .like(StringUtils.hasText(dto.getSsrmc()), BidWinInfo::getSsrmc, dto.getSsrmc())
                .like(StringUtils.hasText(dto.getFlowCode()), BidWinInfo::getFlowCode, dto.getFlowCode())
                .eq(dto.getCurrentShjd() != null, BidWinInfo::getCurrentShjd, dto.getCurrentShjd())
                .eq(dto.getNextShjd() != null, BidWinInfo::getNextShjd, dto.getNextShjd())
                .eq(StringUtils.hasText(dto.getShrid()), BidWinInfo::getShrid, dto.getShrid())
                .like(StringUtils.hasText(dto.getShrmc()), BidWinInfo::getShrmc, dto.getShrmc())
                .eq(dto.getShzt() != null, BidWinInfo::getShzt, dto.getShzt())
                .like(StringUtils.hasText(dto.getDjbh()), BidWinInfo::getDjbh, dto.getDjbh())
                .like(StringUtils.hasText(dto.getXmbh()), BidWinInfo::getXmbh, dto.getXmbh())
                .like(StringUtils.hasText(dto.getXmmc()), BidWinInfo::getXmmc, dto.getXmmc())
                .like(StringUtils.hasText(dto.getBsbh()), BidWinInfo::getBsbh, dto.getBsbh())
                .like(StringUtils.hasText(dto.getCgfabh()), BidWinInfo::getCgfabh, dto.getCgfabh())
                .like(StringUtils.hasText(dto.getCgfamc()), BidWinInfo::getCgfamc, dto.getCgfamc())
                .like(StringUtils.hasText(dto.getZbdw()), BidWinInfo::getZbdw, dto.getZbdw())
                .orderByDesc(BidWinInfo::getCreateTime);

        Date kbrq = parseDate(dto.getKbsj());
        if (kbrq != null) {
            queryWrapper.eq(BidWinInfo::getKbsj, kbrq);
        }

        IPage<BidWinInfo> entityPage = this.page(page, queryWrapper);

        Page<BidWinInfoVO> voPage = new Page<>(entityPage.getCurrent(), entityPage.getSize(), entityPage.getTotal());
        List<BidWinInfoVO> voList = entityPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        return voPage;
    }

    @Override
    public BidWinInfoVO selectBidWinInfoById(Long id) {
        BidWinInfo entity = this.getById(id);
        return entity != null ? convertToVO(entity) : null;
    }

    @Override
    public BidWinInfoVO selectBidWinInfoByDjbh(String djbh) {
        BidWinInfo entity = this.getOne(new LambdaQueryWrapper<BidWinInfo>().eq(BidWinInfo::getDjbh, djbh));
        return entity != null ? convertToVO(entity) : null;
    }

    @Override
    public boolean insertBidWinInfo(BidWinInfo entity) {
        entity.setGsdm(LoginInfo.getCurrCorpCode());
        entity.setKjnd(LoginInfo.getCurrAccountantYear());
        entity.setCreateBy(LoginInfo.getCurEmployeeCode());
        entity.setTbrdm(LoginInfo.getCurEmployeeCode());
        entity.setTbrmc(LoginInfo.getCurrEmployeeName());
        entity.setFlowCode(DocumentStatus.KBD.getFlowCode());
        entity.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
        entity.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
        return this.save(entity);
    }

    @Override
    public boolean updateBidWinInfo(BidWinInfo entity) {
        entity.setUpdateBy(LoginInfo.getCurEmployeeCode());
        return this.updateById(entity);
    }

    @Override
    public boolean deleteBidWinInfoByIds(Long[] ids) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<BidWinInfo> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(BidWinInfo::getDel, 1)
                .set(BidWinInfo::getUpdateBy, employeeCode)
                .in(ids.length > 0, BidWinInfo::getWinId, Arrays.asList(ids));
        return this.update(null, updateWrapper);
    }

    @Override
    public boolean deleteBidWinInfoById(Long id) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<BidWinInfo> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(BidWinInfo::getDel, 1)
                .set(BidWinInfo::getUpdateBy, employeeCode)
                .eq(BidWinInfo::getWinId, id);
        return this.update(null, updateWrapper);
    }

    @Override
    public boolean deleteBidWinInfoByDjbh(String djbh) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<BidWinInfo> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(BidWinInfo::getDel, 1)
                .set(BidWinInfo::getUpdateBy, employeeCode)
                .eq(BidWinInfo::getDjbh, djbh);
        return this.update(null, updateWrapper);
    }

    @Override
    public boolean deleteBidWinInfoByDjbhs(String[] djbhs) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<BidWinInfo> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(BidWinInfo::getDel, 1)
                .set(BidWinInfo::getUpdateBy, employeeCode)
                .in(djbhs.length > 0, BidWinInfo::getDjbh, Arrays.asList(djbhs));
        return this.update(null, updateWrapper);
    }

    @Override
    public PageInfo<BidWinInfoVO> queryDkbList(SubscribeQryParam dto) {
        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
        List <BidWinInfoVO> list =baseMapper.queryDscList(dto,LoginInfo.getCurrCorpCode(),LoginInfo.getCurrAccountantYear());
        list.forEach(item -> {
            if (org.apache.commons.lang3.StringUtils.isNotBlank(item.getDjbh())) {
                item.setKbjg("已开标");
            }else {
                item.setKbjg("未开标");
            }
            List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.ZBD.getModCode(), item.getCgfabh(), "招标文件上传","招标文件");
            JSONArray jsonArray = new JSONArray();
            attachmentVOS.forEach(attachmentVO -> {
                JSONObject json1 = new JSONObject();
                json1.put("label",attachmentVO.getName());
                json1.put("value",attachmentVO.getDownloadUrl());
                jsonArray.add(json1);
            });
            item.setFileDownloadList(jsonArray);
        });
        return new PageInfo<>(list);
    }

    @Override
    public BidWinInfoVO findByCgfabh(String cgfabh) {
        BidWinInfo entity = this.getOne(new LambdaQueryWrapper<BidWinInfo>()
                .eq(BidWinInfo::getCgfabh, cgfabh));
        BidWinInfoVO bidWinInfoVO = convertToVO(entity);
        SgProcurementInformationDTO dto = sgProcurementInformationEntityService.findByCgfadm(bidWinInfoVO.getCgfabh());
        bidWinInfoVO.setCglxdm(dto.getCglxdm());
        bidWinInfoVO.setCglxmc(dto.getCglxmc());
        bidWinInfoVO.setCgfabh(dto.getCgfabh());
        bidWinInfoVO.setCgfamc(dto.getCgfamc());
        bidWinInfoVO.setCgMoney(dto.getCgMoney());
        return bidWinInfoVO;
    }

    @Override
    public String generateBillCode() {
        final String prefix = "KBD";
        String dateStr = new SimpleDateFormat("yyyyMMdd").format(new Date());
        String likePrefix = prefix + dateStr;

        Page<BidWinInfo> page = new Page<>(1, 1);
        LambdaQueryWrapper<BidWinInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.likeRight(BidWinInfo::getDjbh, likePrefix)
                .orderByDesc(BidWinInfo::getDjbh);
        IPage<BidWinInfo> resultPage = this.page(page, wrapper);

        int max = 0;
        if (resultPage.getRecords() != null && !resultPage.getRecords().isEmpty()
                && StringUtils.hasText(resultPage.getRecords().get(0).getDjbh())) {
            String latest = resultPage.getRecords().get(0).getDjbh();
            if (latest.length() >= 4) {
                String tail = latest.substring(latest.length() - 4);
                try {
                    max = Integer.parseInt(tail);
                } catch (NumberFormatException ignored) {
                }
            }
        }
        int next = max + 1;
        String suffix = String.format("%04d", next);
        return likePrefix + suffix;
    }

    private BidWinInfoVO convertToVO(BidWinInfo entity) {
        BidWinInfoVO vo = new BidWinInfoVO();
        BeanUtils.copyProperties(entity, vo);
//        if (entity.getKbrq() != null) {
//            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
//            vo.setKbsj(sdf.format(entity.getKbrq()));
//        }
//        if (entity.getSsrq() != null) {
//            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
//            vo.setSsrq(sdf.format(entity.getSsrq()));
//        }
//        if (entity.getShrq() != null) {
//            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
//            vo.setShrq(sdf.format(entity.getShrq()));
//        }
        return vo;
    }

    private Date parseDate(String dateStr) {
        if (!StringUtils.hasText(dateStr)) {
            return null;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
            return sdf.parse(dateStr);
        } catch (ParseException e) {
            return null;
        }
    }

    @Override
    public void updateState(AuditParam param, String flowcode, Integer shzt, Integer ashjd, Integer axshjd) {
        BidWinInfo entity = this.getOne(new LambdaQueryWrapper<BidWinInfo>()
                .eq(BidWinInfo::getDjbh, param.getBillNo()));
        if (entity == null) {
            throw new RuntimeException("中标信息单据不存在");
        }
        entity.setShzt(shzt);
        entity.setCurrentShjd(ashjd);
        entity.setNextShjd(axshjd);
        entity.setFlowCode(flowcode);
        entity.setUpdateBy(LoginInfo.getCurEmployeeCode());

        if (StringUtils.hasText(param.getCzmc())) {
            switch (param.getCzmc()) {
                case "提交":
                    entity.setSsrid(LoginInfo.getCurEmployeeCode());
                    entity.setSsrmc(LoginInfo.getCurrEmployeeName());
                    entity.setSsrq(LocalDateTime.now());
                    break;
                case "审核":
                    if (shzt == 4){
                        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
                        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.KBD,
                                BillEventType.COMMONCHECK,entity.getWinId()
                                , entity.getDjbh(),entity.getXmbh(), null,DocumentStatus.CGZBJG.getModeCode());
                        applicationEventPublisher.publishEvent(billCommonEvent);
                    }
                    entity.setShrid(LoginInfo.getCurEmployeeCode());
                    entity.setShrmc(LoginInfo.getCurrEmployeeName());
                    entity.setShrq(LocalDateTime.now());
                    break;
                default:
                    break;
            }
        }
        this.updateById(entity);
    }

    @Override
    public Object getByIdOrBh(Long id, String bh) {
        if (id != null) {
            return this.getById(id);
        }
        if (StringUtils.hasText(bh)) {
            return this.getOne(new LambdaQueryWrapper<BidWinInfo>().eq(BidWinInfo::getDjbh, bh));
        }
        return null;
    }

    @Override
    public boolean validAuditNode(String mlid, String jdshtj, String kjnd, String gsdm) {
        return commonAuditMapper.validAuditNodeCommon("JSXMK.BID_WIN_INFO",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        BidWinInfo entity = this.getOne(new LambdaQueryWrapper<BidWinInfo>()
                .eq(BidWinInfo::getDjbh, moduleNO));
        return entity != null ? convertToVO(entity) : null;
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return commonAuditMapper.findCheckBillTotal("JSXMK.BID_WIN_INFO",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param) {
        return queryCheckBill(param, 0L, 0L);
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
                        json1.put("label", "标书编号");
                        json1.put("value", item.getBsbh() != null ? item.getBsbh() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "开标结果");
                        json2.put("value","已开标");
                        JSONObject json3 = new JSONObject();
                        json3.put("label","中标单位");
                        json3.put("value",item.getZbdw() != null ? item.getZbdw() : "");
                        JSONObject json4 = new JSONObject();
                        json4.put("label","中标金额");
                        json4.put("value",item.getZbje() != null ? item.getZbje() : 0);
                        JSONObject json5 = new JSONObject();
                        json5.put("label","原因");
                        json5.put("value","");
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.KBD.getComment());
                        checkBillVO.setBillTypeId(BillnoType.KBD.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return commonAuditMapper.findLogTotal("JSXMK.BID_WIN_INFO",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                LoginInfo.getCurrEmployeeCode());
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param) {
        return queryCheckedBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param, Long rn, Long total) {
        return baseMapper.queryCheckedBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put("label", "标书编号");
                        json1.put("value", item.getBsbh() != null ? item.getBsbh() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "开标结果");
                        json2.put("value", "已开标");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "中标单位");
                        json3.put("value", item.getZbdw() != null ? item.getZbdw() : "");
                        JSONObject json4 = new JSONObject();
                        json4.put("label", "中标金额");
                        json4.put("value", item.getZbje() != null ? item.getZbje() : 0);
                        JSONObject json5 = new JSONObject();
                        json5.put("label", "原因");
                        json5.put("value", "");
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.KBD.getComment());
                        checkBillVO.setBillTypeId(BillnoType.KBD.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }


    @Override
    public Long findMyApplicationsTotal(QueryCheckParam param) {
        return baseMapper.findMyApplicationsTotal(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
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
                        json1.put("label", "标书编号");
                        json1.put("value", item.getBsbh() != null ? item.getBsbh() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "开标结果");
                        json2.put("value", "已开标");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "中标单位");
                        json3.put("value", item.getZbdw() != null ? item.getZbdw() : "");
                        JSONObject json4 = new JSONObject();
                        json4.put("label", "中标金额");
                        json4.put("value", item.getZbje() != null ? item.getZbje() : 0);
                        JSONObject json5 = new JSONObject();
                        json5.put("label", "原因");
                        json5.put("value", "");
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.KBD.getComment());
                        checkBillVO.setBillTypeId(BillnoType.KBD.getBillType());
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


