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
import com.gg.grp.contract.vo.ContractRecordQrsxxVO;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.procurement.mapper.ConfirmationNoticeMapper;
import com.gg.grp.procurement.model.dto.ConfirmationNoticeDTO;
import com.gg.grp.procurement.model.pojo.ConfirmationNotice;
import com.gg.grp.procurement.model.vo.ConfirmationNoticeVO;
import com.gg.grp.procurement.service.IConfirmationNoticeService;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.gg.grp.subscribe.mapper.SgProcurementInformationEntityMapper;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.text.SimpleDateFormat;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 确认书下达表Service业务层处理
 *
 * @author shan
 * @date 2025-11-12
 */
@Service("confirmationNoticeServiceImpl")
public class ConfirmationNoticeServiceImpl extends ServiceImpl<ConfirmationNoticeMapper, ConfirmationNotice>
        implements IConfirmationNoticeService, ProjectUpdateAudit, ProjectLifeService, CheckBillMet {

    @Autowired
    private SgProcurementInformationEntityMapper sgProcurementInformationEntityMapper;
    @Autowired
    private AttachmentService attachmentService;
    @Autowired
    private CommonAuditMapper commonAuditMapper;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    /**
     * 分页查询确认书下达表列表
     *
     * @param dto 查询条件
     * @return 分页结果
     */
    @Override
    public IPage<ConfirmationNoticeVO> selectConfirmationNoticePage(ConfirmationNoticeDTO dto) {
        // 创建分页对象
        Page<ConfirmationNotice> page = dto.getPage();
        String keyword = dto.getKeyword();
        String gsdm = LoginInfo.getCurrCorpCode();

        // 构建查询条件
        LambdaQueryWrapper<ConfirmationNotice> queryWrapper = new LambdaQueryWrapper<>();

        // 如果keyword不为空，则模糊查询项目名称、采购方案编号、采购内容名称
        if (StringUtils.hasText(keyword)) {
            queryWrapper.and(wrapper ->
                    wrapper.like(ConfirmationNotice::getXmmc, keyword)
                    .or()
                    .like(ConfirmationNotice::getCgfabh, keyword)
                    .or()
                    .like(ConfirmationNotice::getCgnrmc, keyword)
                    .or()
                    .like(ConfirmationNotice::getDjbh, keyword));
        }

        queryWrapper.eq(StringUtils.hasText(dto.getKjnd()),
                       ConfirmationNotice::getKjnd, dto.getKjnd())
                   .like(StringUtils.hasText(dto.getXmbh()), 
                         ConfirmationNotice::getXmbh, dto.getXmbh())
                   .like(StringUtils.hasText(dto.getXmmc()), 
                         ConfirmationNotice::getXmmc, dto.getXmmc())
                   .like(StringUtils.hasText(dto.getCgfabh()), 
                         ConfirmationNotice::getCgfabh, dto.getCgfabh())
                   .like(StringUtils.hasText(dto.getCgnrmc()), 
                         ConfirmationNotice::getCgnrmc, dto.getCgnrmc())
                   .like(StringUtils.hasText(dto.getDjbh()), 
                         ConfirmationNotice::getDjbh, dto.getDjbh())
                   .like(StringUtils.hasText(dto.getQrsbh()), 
                         ConfirmationNotice::getQrsbh, dto.getQrsbh())
                   .eq(ConfirmationNotice::getGsdm, gsdm)
                   .orderByDesc(ConfirmationNotice::getCreateTime);
        
        // 执行分页查询
        IPage<ConfirmationNotice> entityPage = this.page(page, queryWrapper);
        
        // 转换为VO
        Page<ConfirmationNoticeVO> voPage = new Page<>(entityPage.getCurrent(), entityPage.getSize(), entityPage.getTotal());
        List<ConfirmationNoticeVO> voList = entityPage.getRecords().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
        voPage.setRecords(voList);
        
        return voPage;
    }

    /**
     * 查询确认书下达表详情
     *
     * @param id 确认书下达表主键
     * @return 确认书下达表VO
     */
    @Override
    public ConfirmationNoticeVO selectConfirmationNoticeById(Long id) {
        ConfirmationNotice entity = this.getById(id);
        return entity != null ? convertToVO(entity) : null;
    }

    @Override
    public ConfirmationNoticeVO selectConfirmationNoticeByDjbh(String djbh) {
        ConfirmationNotice entity = this.getOne(new LambdaQueryWrapper<ConfirmationNotice>()
                .eq(ConfirmationNotice::getDjbh, djbh));
        return entity != null ? convertToVO(entity) : null;
    }

    /**
     * 新增确认书下达表
     *
     * @param confirmationNotice 确认书下达表
     * @return 结果
     */
    @Override
    public boolean insertConfirmationNotice(ConfirmationNotice confirmationNotice) {
        confirmationNotice.setGsdm(LoginInfo.getCurrCorpCode());
        confirmationNotice.setXdsj(new Timestamp(System.currentTimeMillis()));
        confirmationNotice.setKjnd(LoginInfo.getCurrAccountantYear());
        confirmationNotice.setCreateBy(LoginInfo.getCurEmployeeCode());
        confirmationNotice.setTbrdm(LoginInfo.getCurEmployeeCode());
        confirmationNotice.setTbrmc(LoginInfo.getCurrEmployeeName());
        confirmationNotice.setTbbmdm(LoginInfo.getCurrDeptCode());
        confirmationNotice.setTbbmmc(LoginInfo.getCurrDeptName());
        confirmationNotice.setFlowCode(DocumentStatus.XDD.getFlowCode());
        confirmationNotice.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
        confirmationNotice.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
        return this.save(confirmationNotice);
    }

    /**
     * 修改确认书下达表
     *
     * @param confirmationNotice 确认书下达表
     * @return 结果
     */
    @Override
    public boolean updateConfirmationNotice(ConfirmationNotice confirmationNotice) {
        confirmationNotice.setUpdateBy(LoginInfo.getCurEmployeeCode());
        return this.updateById(confirmationNotice);
    }

    /**
     * 批量删除确认书下达表（逻辑删除）
     *
     * @param ids 需要删除的确认书下达表主键
     * @return 结果
     */
    @Override
    public boolean deleteConfirmationNoticeByIds(Long[] ids) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<ConfirmationNotice> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(ConfirmationNotice::getDel, 1)
                .set(ConfirmationNotice::getUpdateBy, employeeCode)
                .in(ids.length > 0, ConfirmationNotice::getConfirmationId, Arrays.asList(ids));
        return this.update(null, updateWrapper);
    }

    /**
     * 删除确认书下达表信息（逻辑删除）
     *
     * @param id 确认书下达表主键
     * @return 结果
     */
    @Override
    public boolean deleteConfirmationNoticeById(Long id) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<ConfirmationNotice> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(ConfirmationNotice::getDel, 1)
                .set(ConfirmationNotice::getUpdateBy, employeeCode)
                .eq(ConfirmationNotice::getConfirmationId, id);
        return this.update(null, updateWrapper);
    }

    @Override
    public boolean deleteConfirmationNoticeByDjbh(String djbh) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<ConfirmationNotice> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(ConfirmationNotice::getDel, 1)
                .set(ConfirmationNotice::getUpdateBy, employeeCode)
                .eq(ConfirmationNotice::getDjbh, djbh);
        return this.update(null, updateWrapper);
    }

    @Override
    public boolean deleteConfirmationNoticeByDjbhs(String[] djbhs) {
        String employeeCode = LoginInfo.getCurEmployeeCode();
        LambdaUpdateWrapper<ConfirmationNotice> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.set(ConfirmationNotice::getDel, 1)
                .set(ConfirmationNotice::getUpdateBy, employeeCode)
                .in(djbhs.length > 0, ConfirmationNotice::getDjbh, Arrays.asList(djbhs));
        return this.update(null, updateWrapper);
    }

    @Override
    public String generateBillCode() {
        final String prefix = "XDD";
        String dateStr = new SimpleDateFormat("yyyyMMdd").format(new Date());
        String likePrefix = prefix + dateStr;

        Page<ConfirmationNotice> page = new Page<>(1, 1);
        LambdaQueryWrapper<ConfirmationNotice> wrapper = new LambdaQueryWrapper<>();
        wrapper.likeRight(ConfirmationNotice::getDjbh, likePrefix)
                .orderByDesc(ConfirmationNotice::getDjbh);
        IPage<ConfirmationNotice> resultPage = this.page(page, wrapper);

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
    public PageInfo<ConfirmationNoticeVO> queryDxdList(SubscribeQryParam dto) {
        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
        List<ConfirmationNoticeVO> list = sgProcurementInformationEntityMapper.queryDxdList(dto, LoginInfo.getCurrCorpCode(), LoginInfo.getCurEmployeeCode());
        list.forEach(item -> {
            if(StringTool.isNotEmpty(item.getDjbh())){
                item.setXdzt("已下达");
                item.setState(String.valueOf(item.getShzt()));
            }else {
                item.setXdzt("未下达");
            }

            List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.XDD.getModCode(), item.getCgfabh(), "项目申购","采购方案");
            item.setCgfaFileList(attachmentVOS);
        });
        return new PageInfo<>(list);
    }
    @Override
    public PageInfo<ConfirmationNoticeVO> queryYxdList(SubscribeQryParam dto) {
        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
        List<ConfirmationNoticeVO> list = sgProcurementInformationEntityMapper.queryYxdList(dto, LoginInfo.getCurrCorpCode(),LoginInfo.getCurrAccountantYear());
        list.forEach(item -> {
            List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.XDD.getModCode(), item.getCgfabh(), "确认书下达","相关确认书");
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
    public ContractRecordQrsxxVO findByCgfabh(String cgfabh) {
        LambdaQueryWrapper<ConfirmationNotice> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ConfirmationNotice::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ConfirmationNotice::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(ConfirmationNotice::getDel, 0)
                .eq(ConfirmationNotice::getCgfabh, cgfabh);
        ConfirmationNotice notice = getOne(wrapper);
        ContractRecordQrsxxVO vo = new ContractRecordQrsxxVO();
        vo.setQrsje(notice.getQrsje());
        vo.setQrsjeJedx(AmountToChineseUtil.convert(notice.getQrsje()));
        vo.setQrsbh(notice.getQrsbh());
        return vo;
    }

    /**
     * Entity转VO
     *
     * @param entity 实体对象
     * @return VO对象
     */
    private ConfirmationNoticeVO convertToVO(ConfirmationNotice entity) {
        ConfirmationNoticeVO vo = new ConfirmationNoticeVO();
        BeanUtils.copyProperties(entity, vo);
        
        // 转换日期字段
        if (entity.getXdsj() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            vo.setXdsj(sdf.format(entity.getXdsj()));
        }
        
        return vo;
    }

    @Override
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        ConfirmationNotice entity = this.getOne(new LambdaQueryWrapper<ConfirmationNotice>()
                .eq(ConfirmationNotice::getDjbh, param.getBillNo()));
        if (entity == null) {
            throw new RuntimeException("确认书单据不存在");
        }
        entity.setShzt(shzt);
        entity.setCurrentShjd(currSHJD);
        entity.setNextShjd(nextSHJD);
        entity.setFlowCode(flowCode);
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
                        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.XDD,
                                BillEventType.COMMONCHECK,entity.getConfirmationId()
                                , entity.getDjbh(),entity.getXmbh(), null,DocumentStatus.YSG.getModeCode());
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
            return this.getOne(new LambdaQueryWrapper<ConfirmationNotice>().eq(ConfirmationNotice::getDjbh, bh));
        }
        return null;
    }
    @Override
    public boolean validAuditNode(String mlid, String jdshtj, String kjnd, String gsdm) {
        return commonAuditMapper.validAuditNodeCommon("JSXMK.CONFIRMATION_NOTICE",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        ConfirmationNotice entity = this.getOne(new LambdaQueryWrapper<ConfirmationNotice>()
                .eq(ConfirmationNotice::getDjbh, moduleNO));
        return entity != null ? convertToVO(entity) : null;
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return commonAuditMapper.findCheckBillTotal("JSXMK.CONFIRMATION_NOTICE",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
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
                        json1.put("label", "项目编号");
                        json1.put("value", item.getXmbh() != null ? item.getXmbh() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "项目名称");
                        json2.put("value", item.getXmmc() != null ? item.getXmmc() : "");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "采购方案编号");
                        json3.put("value", item.getCgfabh() != null ? item.getCgfabh() : "");
                        JSONObject json4 = new JSONObject();
                        json4.put("label", "采购方案名称");
                        json4.put("value", item.getCgnrmc() != null ? item.getCgnrmc() : "");
                        JSONObject json5 = new JSONObject();
                        json5.put("label", "采购方案金额");
                        json5.put("value", item.getCgfaje() != null ? item.getCgfaje() : 0);
                        JSONObject json6 = new JSONObject();
                        json6.put("label", "确认书编号");
                        json6.put("value", item.getQrsbh() != null ? item.getQrsbh() : "");
                        JSONObject json7 = new JSONObject();
                        json7.put("label", "确认书金额");
                        json7.put("value", item.getQrsje() != null ? item.getQrsje() : 0);
                        JSONObject json8 = new JSONObject();
                        json8.put("label", "确认书下达时间");
                        json8.put("value", item.getXdsj() != null ? item.getXdsj() : "");
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        jsonArray.add(json6);
                        jsonArray.add(json7);
                        jsonArray.add(json8);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.XDD.getComment());
                        checkBillVO.setBillTypeId(BillnoType.XDD.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return commonAuditMapper.findLogTotal("JSXMK.CONFIRMATION_NOTICE",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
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
                        json1.put("label", "项目编号");
                        json1.put("value", item.getXmbh() != null ? item.getXmbh() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "项目名称");
                        json2.put("value", item.getXmmc() != null ? item.getXmmc() : "");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "采购方案编号");
                        json3.put("value", item.getCgfabh() != null ? item.getCgfabh() : "");
                        JSONObject json4 = new JSONObject();
                        json4.put("label", "采购方案名称");
                        json4.put("value", item.getCgnrmc() != null ? item.getCgnrmc() : "");
                        JSONObject json5 = new JSONObject();
                        json5.put("label", "采购方案金额");
                        json5.put("value", item.getCgfaje() != null ? item.getCgfaje() : 0);
                        JSONObject json6 = new JSONObject();
                        json6.put("label", "确认书编号");
                        json6.put("value", item.getQrsbh() != null ? item.getQrsbh() : "");
                        JSONObject json7 = new JSONObject();
                        json7.put("label", "确认书金额");
                        json7.put("value", item.getQrsje() != null ? item.getQrsje() : 0);
                        JSONObject json8 = new JSONObject();
                        json8.put("label", "确认书下达时间");
                        json8.put("value", item.getXdsj() != null ? item.getXdsj() : "");

                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        jsonArray.add(json6);
                        jsonArray.add(json7);
                        jsonArray.add(json8);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.XDD.getComment());
                        checkBillVO.setBillTypeId(BillnoType.XDD.getBillType());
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
                        json1.put("label", "项目编号");
                        json1.put("value", item.getXmbh() != null ? item.getXmbh() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "项目名称");
                        json2.put("value", item.getXmmc() != null ? item.getXmmc() : "");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "采购方案编号");
                        json3.put("value", item.getCgfabh() != null ? item.getCgfabh() : "");
                        JSONObject json4 = new JSONObject();
                        json4.put("label", "采购方案名称");
                        json4.put("value", item.getCgnrmc() != null ? item.getCgnrmc() : "");
                        JSONObject json5 = new JSONObject();
                        json5.put("label", "采购方案金额");
                        json5.put("value", item.getCgfaje() != null ? item.getCgfaje() : 0);
                        JSONObject json6 = new JSONObject();
                        json6.put("label", "确认书编号");
                        json6.put("value", item.getQrsbh() != null ? item.getQrsbh() : "");
                        JSONObject json7 = new JSONObject();
                        json7.put("label", "确认书金额");
                        json7.put("value", item.getQrsje() != null ? item.getQrsje() : 0);
                        JSONObject json8 = new JSONObject();
                        json8.put("label", "确认书下达时间");
                        json8.put("value", item.getXdsj() != null ? item.getXdsj() : "");
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        jsonArray.add(json6);
                        jsonArray.add(json7);
                        jsonArray.add(json8);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.XDD.getComment());
                        checkBillVO.setBillTypeId(BillnoType.XDD.getBillType());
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

