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
import com.gg.grp.contract.dto.ContractProjectGlmxDTO;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.procurement.mapper.BidDocumentUploadMapper;
import com.gg.grp.procurement.model.dto.BidDocumentUploadDTO;
import com.gg.grp.procurement.model.pojo.BidDocumentUpload;
import com.gg.grp.procurement.model.vo.BidDocumentUploadVO;
import com.gg.grp.procurement.model.vo.BidWinInfoVO;
import com.gg.grp.procurement.service.IBidDocumentUploadService;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.model.PmsXmxxEntity;
import com.gg.grp.project.service.PmsXmxxEntityService;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.gg.grp.subscribe.dto.SgProcurementInformationDTO;
import com.gg.grp.subscribe.mapper.SgProcurementInformationEntityMapper;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.gg.grp.subscribe.service.SgProcurementInformationEntityService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.ScannedGenericBeanDefinition;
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
 * 招标文件上传表Service业务层处理
 * @author 123
 */
@Service("bidDocumentUploadServiceImpl")
public class BidDocumentUploadServiceImpl extends ServiceImpl<BidDocumentUploadMapper, BidDocumentUpload>
        implements IBidDocumentUploadService, ProjectUpdateAudit, ProjectLifeService, CheckBillMet {

    private static final String DATE_PATTERN = "yyyy-MM-dd";

    @Autowired
    private AttachmentService attachmentService;

    @Autowired
    private SgProcurementInformationEntityService sgProcurementInformationEntityService;
    
    @Autowired
    private CommonAuditMapper commonAuditMapper;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private PmsXmxxEntityService pmsXmxxEntityService;

    @Override
    public IPage<BidDocumentUploadVO> selectBidDocumentUploadPage(BidDocumentUploadDTO dto) {
        Page<BidDocumentUpload> page = dto.getPage();
        String keyword = dto.getKeyword();

        LambdaQueryWrapper<BidDocumentUpload> queryWrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            queryWrapper.and(wrapper ->
                    wrapper.like(BidDocumentUpload::getXmmc, keyword)
                            .or()
                            .like(BidDocumentUpload::getXmbh, keyword)
                            .or()
                            .like(BidDocumentUpload::getBsbh, keyword)
                            .or()
                            .like(BidDocumentUpload::getDjbh, keyword)
                            .or()
                            .like(BidDocumentUpload::getXmfzrmc, keyword));
        }

        queryWrapper.eq(StringUtils.hasText(dto.getGsdm()), BidDocumentUpload::getGsdm, dto.getGsdm())
                .like(StringUtils.hasText(dto.getKjnd()), BidDocumentUpload::getKjnd, dto.getKjnd())
                .eq(dto.getShzt() != null, BidDocumentUpload::getShzt, dto.getShzt())
                .like(StringUtils.hasText(dto.getXmbh()), BidDocumentUpload::getXmbh, dto.getXmbh())
                .like(StringUtils.hasText(dto.getXmmc()), BidDocumentUpload::getXmmc, dto.getXmmc())
                .like(StringUtils.hasText(dto.getBsbh()), BidDocumentUpload::getBsbh, dto.getBsbh())
                .like(StringUtils.hasText(dto.getDjbh()), BidDocumentUpload::getDjbh, dto.getDjbh())
                .like(StringUtils.hasText(dto.getXmfzrmc()), BidDocumentUpload::getXmfzrmc, dto.getXmfzrmc())
                .orderByDesc(BidDocumentUpload::getCreateTime);

        Date kbsj = parseDate(dto.getKbsj());
        if (kbsj != null) {
            queryWrapper.eq(BidDocumentUpload::getKbsj, kbsj);
        }

        IPage<BidDocumentUpload> entityPage = this.page(page, queryWrapper);

        Page<BidDocumentUploadVO> voPage = new Page<>(entityPage.getCurrent(), entityPage.getSize(), entityPage.getTotal());
        List<BidDocumentUploadVO> voList = entityPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        return voPage;
    }

    @Override
    public BidDocumentUploadVO selectBidDocumentUploadById(Long id) {
        BidDocumentUpload entity = this.getById(id);

        BidDocumentUploadVO bidDocumentUploadVO = convertToVO(entity);
        SgProcurementInformationDTO dto = sgProcurementInformationEntityService.findByCgfadm(bidDocumentUploadVO.getCgfabh());
        bidDocumentUploadVO.setCglxdm(dto.getCglxdm());
        bidDocumentUploadVO.setCglxmc(dto.getCglxmc());
        bidDocumentUploadVO.setCgfabh(dto.getCgfabh());
        bidDocumentUploadVO.setCgfamc(dto.getCgfamc());
        bidDocumentUploadVO.setCgMoney(dto.getCgMoney());
        bidDocumentUploadVO.setCgfaje(dto.getCgMoney());
        return bidDocumentUploadVO;
    }

    @Override
    public BidDocumentUploadVO selectBidDocumentUploadByDjbh(String djbh) {
        BidDocumentUpload entity = this.getOne(new LambdaQueryWrapper<BidDocumentUpload>()
                .eq(BidDocumentUpload::getDjbh, djbh));
        BidDocumentUploadVO bidDocumentUploadVO = convertToVO(entity);
        SgProcurementInformationDTO dto = sgProcurementInformationEntityService.findByCgfadm(bidDocumentUploadVO.getCgfabh());
        PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(entity.getXmbh());
        bidDocumentUploadVO.setCglxdm(dto.getCglxdm());
        bidDocumentUploadVO.setCglxmc(dto.getCglxmc());
        bidDocumentUploadVO.setCgfabh(dto.getCgfabh());
        bidDocumentUploadVO.setCgfamc(dto.getCgfamc());
        bidDocumentUploadVO.setCgMoney(dto.getCgMoney());
        bidDocumentUploadVO.setCgfaje(dto.getCgMoney());
        bidDocumentUploadVO.setXmfzrdm(xmxxDTO.getXmfzrdm());
        bidDocumentUploadVO.setXmfzrmc(xmxxDTO.getXmfzrmc());
        bidDocumentUploadVO.setFzrlxfs(xmxxDTO.getXmfzrPhone());
        bidDocumentUploadVO.setSbnd(xmxxDTO.getSbnd());
        bidDocumentUploadVO.setZjjhys(xmxxDTO.getZjjhys());
        return bidDocumentUploadVO;
    }

    @Override
    public boolean insertBidDocumentUpload(BidDocumentUpload entity) {
        entity.setGsdm(LoginInfo.getCurrCorpCode());
        entity.setKjnd(LoginInfo.getCurrAccountantYear());
        entity.setCreateBy(LoginInfo.getCurEmployeeCode());
        entity.setTbrdm(LoginInfo.getCurEmployeeCode());
        entity.setTbrmc(LoginInfo.getCurrEmployeeName());
        entity.setTbbmdm(LoginInfo.getCurrDeptCode());
        entity.setTbbmmc(LoginInfo.getCurrDeptName());
        entity.setFlowCode(DocumentStatus.ZBD.getFlowCode());
        entity.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
        entity.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
        return this.save(entity);
    }

    @Override
    public boolean updateBidDocumentUpload(BidDocumentUpload entity) {
        entity.setUpdateBy(LoginInfo.getCurEmployeeCode());
        return this.updateById(entity);
    }

    @Override
    public boolean deleteBidDocumentUploadByDjbh(String djbh) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<BidDocumentUpload> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(BidDocumentUpload::getDel, 1)
                .set(BidDocumentUpload::getUpdateBy, employeeCode)
                .eq(BidDocumentUpload::getDjbh, djbh);
        return this.update(null, updateWrapper);
    }

    @Override
    public boolean deleteBidDocumentUploadByDjbhs(String[] djbhs) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<BidDocumentUpload> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(BidDocumentUpload::getDel, 1)
                .set(BidDocumentUpload::getUpdateBy, employeeCode)
                .in(djbhs.length > 0, BidDocumentUpload::getDjbh, Arrays.asList(djbhs));
        return this.update(null, updateWrapper);
    }

    @Override
    public String generateBillCode() {
        final String prefix = "ZBD";
        String dateStr = new SimpleDateFormat("yyyyMMdd").format(new Date());
        String likePrefix = prefix + dateStr;

        Page<BidDocumentUpload> page = new Page<>(1, 1);
        LambdaQueryWrapper<BidDocumentUpload> wrapper = new LambdaQueryWrapper<>();
        wrapper.likeRight(BidDocumentUpload::getDjbh, likePrefix)
                .orderByDesc(BidDocumentUpload::getDjbh);
        IPage<BidDocumentUpload> resultPage = this.page(page, wrapper);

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

    @Override
    public PageInfo<BidDocumentUploadVO> queryDscList(SubscribeQryParam dto) {

        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
        List<BidDocumentUploadVO> list = baseMapper.queryDscList(dto, LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), LoginInfo.getCurEmployeeCode());

        return new PageInfo<>(list);
    }
    @Override
    public PageInfo<BidDocumentUploadVO> queryZbxxList(SubscribeQryParam dto) {
        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
        List<BidDocumentUploadVO> list = baseMapper.queryZbxxList(dto, LoginInfo.getCurrCorpCode(),LoginInfo.getCurrAccountantYear());
        list.forEach(item -> {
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



    private BidDocumentUploadVO convertToVO(BidDocumentUpload entity) {
        BidDocumentUploadVO vo = new BidDocumentUploadVO();
        BeanUtils.copyProperties(entity, vo);
//        if (entity.getKbsj() != null) {
//            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
//            vo.setKbsj(sdf.format(entity.getKbsj()));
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

    public void fillDate(BidDocumentUploadDTO dto, BidDocumentUpload entity) throws ParseException {
//        if (StringUtils.hasText(dto.getKbsj())) {
//            SimpleDateFormat sdf = new SimpleDateFormat(DATE_PATTERN);
//            entity.setKbsj(sdf.parse(dto.getKbsj()));
//        }
//        if (StringUtils.hasText(dto.getSsrq())) {
//            entity.setSsrq(LocalDateTime.parse(dto.getSsrq()));
//        }
//        if (StringUtils.hasText(dto.getShrq())) {
//            entity.setShrq(LocalDateTime.parse(dto.getShrq()));
//        }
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
        BidDocumentUpload entity = this.getOne(new LambdaQueryWrapper<BidDocumentUpload>()
                .eq(BidDocumentUpload::getDjbh, param.getBillNo()));
        if (entity == null) {
            throw new RuntimeException("招标文件上传单据不存在");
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
                        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.ZBD,
                                BillEventType.CGZBCHECKED,entity.getBidId()
                                , entity.getDjbh(),entity.getXmbh(), null,DocumentStatus.CGZBJD.getModeCode());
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
            return this.getOne(new LambdaQueryWrapper<BidDocumentUpload>().eq(BidDocumentUpload::getDjbh, bh));
        }
        return null;
    }

    @Override
    public boolean validAuditNode(String mlid, String jdshtj, String kjnd, String gsdm) {
        return commonAuditMapper.validAuditNodeCommon("JSXMK.BID_DOCUMENT_UPLOAD",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }


    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        BidDocumentUpload entity = this.getOne(new LambdaQueryWrapper<BidDocumentUpload>()
                .eq(BidDocumentUpload::getDjbh, moduleNO));
        BidDocumentUploadVO bidDocumentUploadVO = convertToVO(entity);
        SgProcurementInformationDTO dto = sgProcurementInformationEntityService.findByCgfadm(bidDocumentUploadVO.getCgfabh());
        PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(entity.getXmbh());
        bidDocumentUploadVO.setCglxdm(dto.getCglxdm());
        bidDocumentUploadVO.setCglxmc(dto.getCglxmc());
        bidDocumentUploadVO.setCgfabh(dto.getCgfabh());
        bidDocumentUploadVO.setCgfamc(dto.getCgfamc());
        bidDocumentUploadVO.setCgMoney(dto.getCgMoney());
        bidDocumentUploadVO.setCgfaje(dto.getCgMoney());
        bidDocumentUploadVO.setXmfzrdm(xmxxDTO.getXmfzrdm());
        bidDocumentUploadVO.setXmfzrmc(xmxxDTO.getXmfzrmc());
        bidDocumentUploadVO.setFzrlxfs(xmxxDTO.getXmfzrPhone());
        bidDocumentUploadVO.setSbnd(xmxxDTO.getSbnd());
        bidDocumentUploadVO.setZjjhys(xmxxDTO.getZjjhys());
        return bidDocumentUploadVO;
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return commonAuditMapper.findCheckBillTotal("JSXMK.BID_DOCUMENT_UPLOAD",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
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
                        json1.put("label", "招标文件编号");
                        json1.put("value", item.getBsbh() != null ? item.getBsbh() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "开标时间");
                        json2.put("value", item.getKbsj() != null ? item.getKbsj() : "");
                        JSONObject json3 = new JSONObject();
                        json3.put("label","开标地点");
                        json3.put("value", item.getKbdd() != null ? item.getKbdd() : "");
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.SGB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.SGB.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return commonAuditMapper.findLogTotal("JSXMK.BID_DOCUMENT_UPLOAD",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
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
                        json1.put("label", "招标文件编号");
                        json1.put("value", item.getBsbh() != null ? item.getBsbh() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "开标时间");
                        json2.put("value", item.getKbsj() != null ? item.getKbsj() : "");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "开标地点");
                        json3.put("value", item.getKbdd() != null ? item.getKbdd() : "");
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.SGB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.SGB.getBillType());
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
                        json1.put("label", "招标文件编号");
                        json1.put("value", item.getBsbh() != null ? item.getBsbh() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "开标时间");
                        json2.put("value", item.getKbsj() != null ? item.getKbsj() : "");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "开标地点");
                        json3.put("value", item.getKbdd() != null ? item.getKbdd() : "");
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.SGB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.SGB.getBillType());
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


