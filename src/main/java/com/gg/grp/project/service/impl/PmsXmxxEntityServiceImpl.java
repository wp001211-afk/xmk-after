package com.gg.grp.project.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.argument.dto.LzglMlDTO;
import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.dto.LzglZjxxDTO;
import com.gg.grp.argument.mapper.LzglXmxxEntityMapper;
import com.gg.grp.argument.model.LzglXmxxEntity;
import com.gg.grp.argument.service.LzglMlEntityService;
import com.gg.grp.argument.service.LzglXmxxEntityService;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.deserializer.BillLcztStatusJsonDeserializer;
import com.gg.grp.base.common.enums.*;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.model.pojo.PubBmxx;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.base.service.BmxxService;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.PubObjFlowEntityService;
import com.gg.grp.check.service.PubObjFlowTempEntityService;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.project.dto.*;
import com.gg.grp.project.mapStruct.*;
import com.gg.grp.project.model.PmsXmxxEntity;
import com.gg.grp.project.param.ProjectBillParam;
import com.gg.grp.project.service.*;
import com.gg.grp.project.mapper.PmsXmxxEntityMapper;
import com.gg.grp.project.vo.*;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sun.org.apache.bcel.internal.generic.LNEG;
import com.sun.org.apache.bcel.internal.generic.NEW;
import fr.opensagres.xdocreport.template.ITemplateEngine;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【PMS_XMXX(项目申报——项目信息主表)】的数据库操作Service实现
* @createDate 2025-11-12 11:32:14
*/
@Service("pmsXmxxEntityServiceImpl")
public class PmsXmxxEntityServiceImpl extends ServiceImpl<PmsXmxxEntityMapper, PmsXmxxEntity>
    implements PmsXmxxEntityService, ProjectUpdateAudit, ProjectLifeService {

    private  PmsXmxxEDMapStruct pmsXmxxEDMapStruct;
    private  PmsFundsSourceEntityService pmsFundsSourceEntityService;
    private  PmsGroupMemberEntityService pmsGroupMemberEntityService;
    private  PmsXmxxDVMapStruct pmsXmxxDVMapStruct;
    private  PmsFundsSourceDVMapStruct pmsFundsSourceDVMapStruct;
    private  PmsGroupMemberDVMapStruct pmsGroupMemberDVMapStruct;
    private  PmsXmylxEntityService pmsXmylxEntityService;
    private  BmxxService bmxxService;
    private  AttachmentService attachmentService;
    private  ApplicationEventPublisher applicationEventPublisher;
    private  PmsCsyjmxEntityService pmsCsyjmxEntityService;
    private  PmsCsyjDVMapStruct pmsCsyjDVMapStruct;
    private  PmsNdjxEntityService pmsNdjxEntityService;
    private  PmsNdJxDVMaPStruct pmsNdJxDVMaPStruct;
    private  PmsXmjxzbEntityService pmsXmjxzbEntityService;
    private  PmsXmjxzbDVMapStruct pmsXmjxzbDVMapStruct;
    private  PubObjFlowEntityService pubObjFlowEntityService;
    @Lazy  // 延迟注入，避免启动时立即解析循环
    private  LzglXmxxEntityMapper lzglXmxxEntityMapper;
    @Lazy
    private  LzglMlEntityService lzglMlEntityService;
    public PmsXmxxEntityServiceImpl(PmsXmxxEDMapStruct pmsXmxxEDMapStruct,
                                    PmsFundsSourceEntityService pmsFundsSourceEntityService,
                                    PmsGroupMemberEntityService pmsGroupMemberEntityService,
                                    PmsXmxxDVMapStruct pmsXmxxDVMapStruct,
                                    PmsFundsSourceDVMapStruct pmsFundsSourceDVMapStruct,
                                    PmsGroupMemberDVMapStruct pmsGroupMemberDVMapStruct,
                                    PmsXmylxEntityService pmsXmylxEntityService,
                                    BmxxService bmxxService,
                                    AttachmentService attachmentService,
                                    ApplicationEventPublisher applicationEventPublisher,
                                    PmsCsyjmxEntityService pmsCsyjmxEntityService,
                                    PmsCsyjDVMapStruct pmsCsyjDVMapStruct,
                                    PmsNdjxEntityService pmsNdjxEntityService,
                                    PmsNdJxDVMaPStruct pmsNdJxDVMaPStruct,
                                    PmsXmjxzbEntityService pmsXmjxzbEntityService,
                                    PmsXmjxzbDVMapStruct pmsXmjxzbDVMapStruct,
                                    PubObjFlowEntityService pubObjFlowEntityService,
                                    LzglXmxxEntityMapper lzglXmxxEntityMapper,
                                    LzglMlEntityService lzglMlEntityService) {
        this.pmsXmxxEDMapStruct = pmsXmxxEDMapStruct;
        this.pmsFundsSourceEntityService = pmsFundsSourceEntityService;
        this.pmsGroupMemberEntityService = pmsGroupMemberEntityService;
        this.pmsXmxxDVMapStruct = pmsXmxxDVMapStruct;
        this.pmsFundsSourceDVMapStruct = pmsFundsSourceDVMapStruct;
        this.pmsGroupMemberDVMapStruct = pmsGroupMemberDVMapStruct;
        this.pmsXmylxEntityService = pmsXmylxEntityService;
        this.bmxxService = bmxxService;
        this.attachmentService = attachmentService;
        this.applicationEventPublisher = applicationEventPublisher;
        this.pmsCsyjmxEntityService = pmsCsyjmxEntityService;
        this.pmsCsyjDVMapStruct = pmsCsyjDVMapStruct;
        this.pmsNdjxEntityService = pmsNdjxEntityService;
        this.pmsNdJxDVMaPStruct = pmsNdJxDVMaPStruct;
        this.pmsXmjxzbEntityService = pmsXmjxzbEntityService;
        this.pmsXmjxzbDVMapStruct = pmsXmjxzbDVMapStruct;
        this.pubObjFlowEntityService = pubObjFlowEntityService;
        this.lzglXmxxEntityMapper = lzglXmxxEntityMapper;
        this.lzglMlEntityService = lzglMlEntityService;
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public PmsXmxxDTO saveOne(PmsXmxxDTO pmsXmxxDTO,Integer xmlsh,String xmbh) {
        try {
            // 设置创建相关信息
            pmsXmxxDTO.setGsdm(LoginInfo.getCurrCorpCode());
            pmsXmxxDTO.setKjnd(LoginInfo.getCurrAccountantYear());
            pmsXmxxDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            pmsXmxxDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            pmsXmxxDTO.setCreateTime(LocalDateTime.now());
            pmsXmxxDTO.setXmlsh(xmlsh);
            pmsXmxxDTO.setXmbh(xmbh);
            pmsXmxxDTO.setTbrdm(LoginInfo.getCurrEmployeeCode());
            pmsXmxxDTO.setTbrmc(LoginInfo.getCurrEmployeeName());
            pmsXmxxDTO.setLrrid(LoginInfo.getCurrEmployeeCode());
            pmsXmxxDTO.setLrrmc(LoginInfo.getCurrEmployeeName());
            pmsXmxxDTO.setLrrq(LocalDateTime.now());
            pmsXmxxDTO.setShzt(1);
            pmsXmxxDTO.setLczt(1);
            pmsXmxxDTO.setDel(0);
            pmsXmxxDTO.setFlowCode(DocumentStatus.PMS.getFlowCode());
            pmsXmxxDTO.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            pmsXmxxDTO.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
            PmsXmxxEntity entity = pmsXmxxEDMapStruct.toEntity(pmsXmxxDTO);
            entity.setId(null);
            boolean saved = save(entity);
            if (saved) {
                pmsXmylxEntityService.updateSbzt(xmbh,"已申报");
                return pmsXmxxEDMapStruct.toDTO(entity);
            } else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存异常: " + e.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PmsXmxxDTO findByXmbh(String xmbh) {
        LambdaQueryWrapper<PmsXmxxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PmsXmxxEntity::getXmbh, xmbh)
                .eq(PmsXmxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsXmxxEntity::getDel, 0);
//                .eq(PmsXmxxEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        PmsXmxxEntity entity = getOne(ew);
        return entity != null ? pmsXmxxEDMapStruct.toDTO(entity) : null;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PmsXmxxDTO updateOne(PmsXmxxDTO pmsXmxxDTO, String xmbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        pmsXmxxDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        pmsXmxxDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        pmsXmxxDTO.setUpdateTime(LocalDateTime.now());
        //TODO 如果流程状态是1 项目申报阶段的修改状态为保存
        if (pmsXmxxDTO.getLczt() == 1) {
            pmsXmxxDTO.setShzt(BillCheckStatusEnum.SAVE.getStatus());
        }
        PmsXmxxEntity entity = pmsXmxxEDMapStruct.toEntity(pmsXmxxDTO);

        LambdaUpdateWrapper<PmsXmxxEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PmsXmxxEntity::getXmbh, xmbh)
                .eq(PmsXmxxEntity::getGsdm, gsdm)
                .eq(PmsXmxxEntity::getDel, 0);
//                .eq(PmsXmxxEntity::getKjnd, kjnd);

        boolean updated = update(entity, ew);
        if (updated) {
            return findByXmbh(xmbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void del(String xmbh) {
        LambdaUpdateWrapper<PmsXmxxEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PmsXmxxEntity::getXmbh, xmbh)
                .eq(PmsXmxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsXmxxEntity::getDel, 0)
//                .eq(PmsXmxxEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(PmsXmxxEntity::getDel, 1)
                .set(PmsXmxxEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(PmsXmxxEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(PmsXmxxEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        pmsXmylxEntityService.updateSbzt(xmbh,"未申报");
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }

    /**
     * 获取最新项目编号
     * @return
     */
    @Override
    public String getNewXmbh(String gsdm,String kjnd){

        StringBuilder bef = new StringBuilder("PMS-JHW");
        LambdaQueryWrapper<PmsXmxxEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(PmsXmxxEntity::getGsdm, gsdm)
                .eq(PmsXmxxEntity::getKjnd, kjnd)
                        .likeRight(PmsXmxxEntity::getXmbh, bef.append(kjnd))
                                .orderByDesc(PmsXmxxEntity::getXmbh);

        List<PmsXmxxEntity> list = list(ew);
        if(!list.isEmpty()){
            PmsXmxxEntity pmsXmxxEntity = list.get(0);
            maxBillCode = Integer.parseInt(pmsXmxxEntity.getXmbh().substring(pmsXmxxEntity.getXmbh().length()-6, pmsXmxxEntity.getXmbh().length()));
        }
        int newBillCode = maxBillCode +1;
        String billCode = String.valueOf(newBillCode);
        while(true){
            if(billCode.length() == 6){
                break;
            }else{
                billCode = "0"+billCode;
            }
        }

        return bef.append("-").append(billCode).toString();
    }

    @Override
    @SuppressWarnings("unchecked")
    public PageInfo<PmsXmxxDTO> queryXmxxByLczt(Integer lczt, QueryCheckParam param) {

        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String zydm = LoginInfo.getCurEmployeeCode();
        String deptCode = LoginInfo.getCurrDeptCode();
        PubBmxx pubBmxx = bmxxService.getByDeptCode(deptCode);
        LambdaQueryWrapper<PmsXmxxEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PmsXmxxEntity::getGsdm, gsdm)
//                .eq(PmsXmxxEntity::getKjnd, kjnd)
                .eq(PmsXmxxEntity::getDel, 0)
                .eq(PmsXmxxEntity::getShzt, BillCheckStatusEnum.REVIEWED.getStatus())
                .eq(PmsXmxxEntity::getLczt, lczt);

        if (lczt == 2){
            wrapper.and(w -> w.eq(PmsXmxxEntity::getSfjslz, false)
                    .or()
                    .eq(PmsXmxxEntity::getSfkxxlz, false));
        }else {
            wrapper.eq(PmsXmxxEntity::getLczt,lczt);
        }
        if ( pubBmxx.getFzrdm()!=null && pubBmxx.getFzrdm().equals(zydm)){
            wrapper.eq(PmsXmxxEntity::getSbbmdm,deptCode);
        }else {
            wrapper.eq(PmsXmxxEntity::getTbrdm, zydm);
        }
        if (StringUtils.isNotBlank(param.getKjnd())){
            wrapper.eq(PmsXmxxEntity::getSbnd, param.getKjnd());
        }
        if (StringUtils.isNotBlank(param.getBillNo())){
            wrapper.like(PmsXmxxEntity::getXmbh, param.getBillNo());
        }
        wrapper.orderByDesc(PmsXmxxEntity::getCreateTime);

        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<PmsXmxxEntity> list = list(wrapper);
        PageInfo<PmsXmxxEntity> pageInfo = new PageInfo<>(list);
        PageInfo<PmsXmxxDTO> xmxxDTOPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(pageInfo, xmxxDTOPageInfo);
        List<PmsXmxxDTO> dto = pmsXmxxEDMapStruct.toDTO(list);
        dto.forEach(item -> {
            List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), item.getXmbh(), null,null);
            List<AttachmentVO> sbsattachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), item.getXmbh(), "项目申报","申报书");
            List<AttachmentVO> jsfaattachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), item.getXmbh(), "项目申报","建设方案");
            item.setFiles(attachmentVOS);
            item.setSbsfiles(sbsattachmentVOS);
            item.setJsfafiles(jsfaattachmentVOS);
            if (item.getSfjslz() && item.getSfkxxlz()) {
                item.setLzzt("技术论证、可行性论证已论证");
            } else if (item.getSfjslz()) {
                item.setLzzt("技术论证已论证，待可行性论证");
            } else if (item.getSfkxxlz()) {
                item.setLzzt("可行性论证已论证，待技术论证");
            } else {
                // 如果都不通过
                 item.setLzzt("未论证");
            }
        });

//        // 批量获取所有附件信息
//        List<String> xmbhList = dto.stream().map(PmsXmxxDTO::getXmbh).collect(Collectors.toList());
//        Map<String, List<AttachmentVO>> attachmentMap = new HashMap<>();
//        if (!xmbhList.isEmpty()) {
//            attachmentMap = attachmentService.batchQueryAttachmentsByBill(BillnoType.PMS.getModCode(), xmbhList);
//        }
//        Map<String, List<AttachmentVO>> finalAttachmentMap = attachmentMap;
//        dto.forEach(item -> {
//            List<AttachmentVO> attachmentVOS = finalAttachmentMap.getOrDefault(item.getXmbh(), new ArrayList<>());
//            if (attachmentVOS == null) {
//                attachmentVOS = new ArrayList<>();
//            }
//            // 初始化标识字段
//            boolean sfscsbs = false;
//            boolean sfscjsfa = false;
//            // 单次遍历同时处理标识字段和查找附件
//            for (AttachmentVO model : attachmentVOS) {
//                if ("申报书".equals(model.getLevelTwoType())) {
//                    sfscsbs = true;
//                }
//                if ("建设方案".equals(model.getLevelTwoType())) {
//                    sfscjsfa = true;
//                }
//            }
//            item.setSfscsbs(sfscsbs);
//            item.setSfscjsfa(sfscjsfa);
//            item.setFiles(attachmentVOS);
//        });
        xmxxDTOPageInfo.setList(dto);
        return xmxxDTOPageInfo;
    }

    @Override
    public void updateLcztByXmbhList(String xmbh,Integer lczt) {
        LambdaUpdateWrapper<PmsXmxxEntity> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(PmsXmxxEntity::getXmbh, xmbh)
                .eq(PmsXmxxEntity::getDel, 0)
                .eq(PmsXmxxEntity::getShzt, BillCheckStatusEnum.REVIEWED.getStatus())
                .eq(PmsXmxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
//                .eq(PmsXmxxEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(PmsXmxxEntity::getLczt, lczt);
        boolean updated = update(wrapper);
    }

    @Override
    public void updateByxmbh(PmsXmxxDTO pmsXmxxDTO, String xmbh) {
        String gsdm = LoginInfo.getCurrCorpCode();

        // 设置更新相关信息
        pmsXmxxDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        pmsXmxxDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        pmsXmxxDTO.setUpdateTime(LocalDateTime.now());

        PmsXmxxEntity entity = pmsXmxxEDMapStruct.toEntity(pmsXmxxDTO);

        LambdaUpdateWrapper<PmsXmxxEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PmsXmxxEntity::getXmbh, xmbh)
                .eq(PmsXmxxEntity::getGsdm, gsdm)
                .eq(PmsXmxxEntity::getDel, 0);

        boolean updated = update(entity, ew);
        if (!updated) {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryDlzList(QueryCheckParam dto) {

        List<ProjectStatisticsVO> stats = pmsXmylxEntityService.queryProjectStatistics();
        List<String> zxlxList = stats.stream().map(item -> item.getProjectTypeCode()).collect(Collectors.toList());
        
        // 如果zxlxList为空，直接返回空结果
        if (zxlxList == null || zxlxList.isEmpty()) {
            PageInfo<PmsXmxxDTO> emptyPageInfo = new PageInfo<>();
            emptyPageInfo.setList(new ArrayList<>());
            emptyPageInfo.setTotal(0);
            emptyPageInfo.setPages(0);
            emptyPageInfo.setPageNum(dto.getPageNum());
            emptyPageInfo.setPageSize(dto.getPageSize());
            return emptyPageInfo;
        }
        
        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<PmsXmxxEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PmsXmxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .in(PmsXmxxEntity::getZxlxdm, zxlxList)
                .eq(PmsXmxxEntity::getShzt, BillCheckStatusEnum.REVIEWED.getStatus())
                .eq(PmsXmxxEntity::getDel, 0);
//                .eq(PmsXmxxEntity::getLczt, 2);
        //TODO 这里目前是不论两种论证状态如何都查出来 如果需要筛选至少有一种未论证的 就放开注释
        wrapper.and(w -> w.eq(PmsXmxxEntity::getSfjslz, false)
                    .or()
                    .eq(PmsXmxxEntity::getSfkxxlz, false));
        if (StringUtils.isNotBlank(dto.getKjnd())){
            wrapper.eq(PmsXmxxEntity::getSbnd, dto.getKjnd());
        }
        if (StringUtils.isNotBlank(dto.getCondition())){
            wrapper.like(PmsXmxxEntity::getXmbh, dto.getCondition())
                    .or()
                    .like(PmsXmxxEntity::getXmmc, dto.getCondition());
        }
        wrapper.orderByDesc(PmsXmxxEntity::getCreateTime);
        List<PmsXmxxEntity> list = list(wrapper);
        PageInfo<PmsXmxxEntity> pageInfo = new PageInfo<>(list);
        PageInfo<PmsXmxxDTO> dtoPageInfo = new PageInfo<>();
        List<PmsXmxxDTO> dtos = pmsXmxxEDMapStruct.toDTO(list);
        dtos.forEach(item -> {
            LambdaQueryWrapper<LzglXmxxEntity> lzglXmxxWrapper = new LambdaQueryWrapper<>();
            lzglXmxxWrapper.eq(LzglXmxxEntity::getXmbh, item.getXmbh())
                    .eq(LzglXmxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                    .eq(LzglXmxxEntity::getDjlx, BillnoType.LZD.getCode())
                    .eq(LzglXmxxEntity::isDel,false)
                    .orderByDesc(LzglXmxxEntity::getCreateTime);
            List<LzglXmxxEntity> lzglXmxxEntities = lzglXmxxEntityMapper.selectList(lzglXmxxWrapper);
            if (lzglXmxxEntities != null && !lzglXmxxEntities.isEmpty()){
                LzglXmxxEntity lzglXmxx = lzglXmxxEntities.get(0);
                if (lzglXmxx != null){
                    item.setDjbh(lzglXmxx.getDjbh());
                }
            }

            List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), item.getXmbh(), null,null);
            List<AttachmentVO> sbsattachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), item.getXmbh(), "项目申报","申报书");
            List<AttachmentVO> jsfaattachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), item.getXmbh(), "项目申报","建设方案");
            item.setFiles(attachmentVOS);
            item.setSbsfiles(sbsattachmentVOS);
            item.setJsfafiles(jsfaattachmentVOS);
            if (item.getSfjslz() && item.getSfkxxlz()) {
                item.setLzzt("技术论证、可行性论证已论证");
            } else if (item.getSfjslz()) {
                item.setLzzt("技术论证已论证，待可行性论证");
            } else if (item.getSfkxxlz()) {
                item.setLzzt("可行性论证已论证，待技术论证");
            } else {
                // 如果都不通过
                item.setLzzt("未论证");
            }
        });
        BeanUtils.copyProperties(pageInfo, dtoPageInfo);
        dtoPageInfo.setList(dtos);
        return dtoPageInfo;
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryDsxbghList(QueryCheckParam dto) {
        List<ProjectStatisticsVO> stats = pmsXmylxEntityService.queryProjectStatistics();
        List<String> zxlxList = stats.stream().map(item -> item.getProjectTypeCode()).collect(Collectors.toList());

        // 如果zxlxList为空，直接返回空结果
        if (zxlxList == null || zxlxList.isEmpty()) {
            PageInfo<PmsXmxxDTO> emptyPageInfo = new PageInfo<>();
            emptyPageInfo.setList(new ArrayList<>());
            emptyPageInfo.setTotal(0);
            emptyPageInfo.setPages(0);
            emptyPageInfo.setPageNum(dto.getPageNum());
            emptyPageInfo.setPageSize(dto.getPageSize());
            return emptyPageInfo;
        }
        LambdaQueryWrapper<PmsXmxxEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PmsXmxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsXmxxEntity::getShzt, BillCheckStatusEnum.REVIEWED.getStatus())
                .eq(PmsXmxxEntity::getDel, 0)
                .in(PmsXmxxEntity::getZxlxdm, zxlxList)
                .eq(PmsXmxxEntity::getLczt, ProjectLcztEnums.PRINCIPAL_OFFICE_MEETING.getCode());
        //TODO 这里目前是不论两种论证状态如何都查出来 如果需要筛选至少有一种已经论证的 就放开注释
        wrapper.and(w -> w.eq(PmsXmxxEntity::getSfjslz, true)
                .or()
                .eq(PmsXmxxEntity::getSfkxxlz, true));
        if (StringUtils.isNotBlank(dto.getKjnd())){
            wrapper.eq(PmsXmxxEntity::getSbnd, dto.getKjnd());
        }
        if (StringUtils.isNotBlank(dto.getCondition())){
            wrapper.like(PmsXmxxEntity::getXmbh, dto.getCondition())
                    .or()
                    .like(PmsXmxxEntity::getXmmc, dto.getCondition());
        }
        wrapper.orderByDesc(PmsXmxxEntity::getCreateTime);
        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
        List<PmsXmxxEntity> list = list(wrapper);
        PageInfo<PmsXmxxEntity> pageInfo = new PageInfo<>(list);
        PageInfo<PmsXmxxDTO> dtoPageInfo = new PageInfo<>();
        List<PmsXmxxDTO> dtos = pmsXmxxEDMapStruct.toDTO(list);

        if (dtos != null && !dtos.isEmpty()){
            dtos.forEach(item -> {
                LambdaQueryWrapper<LzglXmxxEntity> lzglXmxxWrapper = new LambdaQueryWrapper<>();
                lzglXmxxWrapper.eq(LzglXmxxEntity::getXmbh, item.getXmbh())
                        .eq(LzglXmxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                        .eq(LzglXmxxEntity::getDjlx, BillnoType.POM.getCode())
                        .eq(LzglXmxxEntity::isDel,false)
                        .orderByDesc(LzglXmxxEntity::getCreateTime);
                List<LzglXmxxEntity> lzglXmxxEntities = lzglXmxxEntityMapper.selectList(lzglXmxxWrapper);
                LzglMlDTO lzglMlDTO = null;
                if (lzglXmxxEntities != null && !lzglXmxxEntities.isEmpty()){
                    LzglXmxxEntity lzglXmxx = lzglXmxxEntities.get(0);
                    if (lzglXmxx != null && StringUtils.isNotBlank(lzglXmxx.getDjbh())){
                        item.setDjbh(lzglXmxx.getDjbh());
                        lzglMlDTO = lzglMlEntityService.findByDjbh(lzglXmxx.getDjbh());
                    }
                }
                if (Boolean.TRUE.equals(item.getIsPrincipalOfficeMeeting()) && lzglMlDTO != null && Objects.equals(lzglMlDTO.getShzt(), BillCheckStatusEnum.REVIEWED.getStatus())) {
                    item.setXzbghShzt("校办公上会已完结");
                } else if (Boolean.TRUE.equals(item.getIsPrincipalOfficeMeeting()) && lzglMlDTO != null && Objects.equals(lzglMlDTO.getShzt(), BillCheckStatusEnum.AUDIT.getStatus())) {
                    item.setXzbghShzt("校办公会申请，审核中");
                } else if (Boolean.TRUE.equals(item.getIsPrincipalOfficeMeeting()) && lzglMlDTO != null && Objects.equals(lzglMlDTO.getShzt(), BillCheckStatusEnum.COMMIT.getStatus())) {
                    item.setXzbghShzt("校办公会申请，已提交");
                } else if(Boolean.TRUE.equals(item.getIsPrincipalOfficeMeeting()) && lzglMlDTO != null && Objects.equals(lzglMlDTO.getShzt(), BillCheckStatusEnum.RETURN.getStatus())){
                    item.setXzbghShzt("校办公会申请，已退回");
                } else if(Boolean.TRUE.equals(item.getIsPrincipalOfficeMeeting()) && lzglMlDTO != null && Objects.equals(lzglMlDTO.getShzt(), BillCheckStatusEnum.REFUSED.getStatus())){
                    item.setXzbghShzt("校办公会申请,已拒绝");
                } else if(Boolean.TRUE.equals(item.getIsPrincipalOfficeMeeting()) && lzglMlDTO != null && Objects.equals(lzglMlDTO.getShzt(), BillCheckStatusEnum.SAVE.getStatus())){
                    item.setXzbghShzt("校办公会申请，已保存");
                } else if(Boolean.TRUE.equals(item.getIsPrincipalOfficeMeeting()) && lzglMlDTO != null && Objects.equals(lzglMlDTO.getShzt(), BillCheckStatusEnum.ACCOUNTED.getStatus())){
                    item.setXzbghShzt("校办公会申请，已收回");
                }else if(!Boolean.TRUE.equals(item.getIsPrincipalOfficeMeeting())){
                    item.setXzbghShzt("待校办公会上会");
                }
            });
        }
        BeanUtils.copyProperties(pageInfo, dtoPageInfo);
        dtoPageInfo.setList(dtos);
        return dtoPageInfo;
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryDdwhList(QueryCheckParam dto) {

        List<ProjectStatisticsVO> stats = pmsXmylxEntityService.queryProjectStatistics();
        List<String> zxlxList = stats.stream().map(item -> item.getProjectTypeCode()).collect(Collectors.toList());

        // 如果zxlxList为空，直接返回空结果
        if (zxlxList == null || zxlxList.isEmpty()) {
            PageInfo<PmsXmxxDTO> emptyPageInfo = new PageInfo<>();
            emptyPageInfo.setList(new ArrayList<>());
            emptyPageInfo.setTotal(0);
            emptyPageInfo.setPages(0);
            emptyPageInfo.setPageNum(dto.getPageNum());
            emptyPageInfo.setPageSize(dto.getPageSize());
            return emptyPageInfo;
        }
        LambdaQueryWrapper<PmsXmxxEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PmsXmxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsXmxxEntity::getShzt, BillCheckStatusEnum.REVIEWED.getStatus())
                .eq(PmsXmxxEntity::getDel, 0)
                .in(PmsXmxxEntity::getZxlxdm, zxlxList)
                .eq(PmsXmxxEntity::getLczt, ProjectLcztEnums.PARTY_COMMITTEE_OFFICE_MEETING.getCode());
        //TODO 这里目前是不论两种论证状态如何都查出来 如果需要筛选至少有一种已经论证的 就放开注释
        wrapper.and(w -> w.eq(PmsXmxxEntity::getSfjslz, true)
                .or()
                .eq(PmsXmxxEntity::getSfkxxlz, true));
        if (StringUtils.isNotBlank(dto.getKjnd())){
            wrapper.eq(PmsXmxxEntity::getSbnd, dto.getKjnd());
        }
        if (StringUtils.isNotBlank(dto.getCondition())){
            wrapper.like(PmsXmxxEntity::getXmbh, dto.getCondition())
                    .or()
                    .like(PmsXmxxEntity::getXmmc, dto.getCondition());
        }
        wrapper.orderByDesc(PmsXmxxEntity::getCreateTime);
        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
        List<PmsXmxxEntity> list = list(wrapper);
        PageInfo<PmsXmxxEntity> pageInfo = new PageInfo<>(list);
        PageInfo<PmsXmxxDTO> dtoPageInfo = new PageInfo<>();
        List<PmsXmxxDTO> dtos = pmsXmxxEDMapStruct.toDTO(list);
        dtos.forEach(item -> {
            LambdaQueryWrapper<LzglXmxxEntity> lzglXmxxWrapper = new LambdaQueryWrapper<>();
            lzglXmxxWrapper.eq(LzglXmxxEntity::getXmbh, item.getXmbh())
                    .eq(LzglXmxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                    .eq(LzglXmxxEntity::getDjlx, BillnoType.PCO.getCode())
                    .eq(LzglXmxxEntity::isDel,false)
                    .orderByDesc(LzglXmxxEntity::getCreateTime);
            List<LzglXmxxEntity> lzglXmxxEntities = lzglXmxxEntityMapper.selectList(lzglXmxxWrapper);
            LzglMlDTO lzglMlDTO = null;
            if (lzglXmxxEntities != null && !lzglXmxxEntities.isEmpty()){
                LzglXmxxEntity lzglXmxx = lzglXmxxEntities.get(0);
                if (lzglXmxx != null && StringUtils.isNotBlank(lzglXmxx.getDjbh())){
                    item.setDjbh(lzglXmxx.getDjbh());
                    lzglMlDTO = lzglMlEntityService.findByDjbh(lzglXmxx.getDjbh());
                }
            }
//            List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), item.getXmbh(), null,null);
//            List<AttachmentVO> sbsattachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), item.getXmbh(), "项目申报","申报书");
//            List<AttachmentVO> jsfaattachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), item.getXmbh(), "项目申报","建设方案");
//            item.setFiles(attachmentVOS);
//            item.setSbsfiles(sbsattachmentVOS);
//            item.setJsfafiles(jsfaattachmentVOS);
            if (Boolean.TRUE.equals(item.getIsPartyCommitOfficeMeeting()) && lzglMlDTO != null && Objects.equals(lzglMlDTO.getShzt(), BillCheckStatusEnum.REVIEWED.getStatus())) {
                item.setXzbghShzt("党委会上会已完结");
            } else if (Boolean.TRUE.equals(item.getIsPartyCommitOfficeMeeting()) && lzglMlDTO != null && Objects.equals(lzglMlDTO.getShzt(), BillCheckStatusEnum.AUDIT.getStatus())) {
                item.setXzbghShzt("党委会上会，审核中");
            } else if (Boolean.TRUE.equals(item.getIsPartyCommitOfficeMeeting()) && lzglMlDTO != null && Objects.equals(lzglMlDTO.getShzt(), BillCheckStatusEnum.COMMIT.getStatus())) {
                item.setXzbghShzt("党委会上会，已提交");
            } else if(Boolean.TRUE.equals(item.getIsPartyCommitOfficeMeeting()) && lzglMlDTO != null && Objects.equals(lzglMlDTO.getShzt(), BillCheckStatusEnum.RETURN.getStatus())){
                item.setXzbghShzt("党委会上会，已退回");
            } else if(Boolean.TRUE.equals(item.getIsPartyCommitOfficeMeeting()) && lzglMlDTO != null && Objects.equals(lzglMlDTO.getShzt(), BillCheckStatusEnum.REFUSED.getStatus())){
                item.setXzbghShzt("党委会上会,已拒绝");
            } else if(Boolean.TRUE.equals(item.getIsPartyCommitOfficeMeeting()) && lzglMlDTO != null && Objects.equals(lzglMlDTO.getShzt(), BillCheckStatusEnum.SAVE.getStatus())){
                item.setXzbghShzt("党委会上会，已保存");
            } else if(Boolean.TRUE.equals(item.getIsPartyCommitOfficeMeeting()) && lzglMlDTO != null && Objects.equals(lzglMlDTO.getShzt(), BillCheckStatusEnum.ACCOUNTED.getStatus())){
                item.setXzbghShzt("党委会上会，已收回");
            }else if(!Boolean.TRUE.equals(item.getIsPartyCommitOfficeMeeting())){
                item.setXzbghShzt("待党委会上会");
            }
        });
        BeanUtils.copyProperties(pageInfo, dtoPageInfo);
        dtoPageInfo.setList(dtos);
        return dtoPageInfo;
    }

    @Override
    public PageInfo<PmsXmxxVO> queryDsqBudgetProject(QueryCheckParam param) {
        PageHelper.startPage(param.getPageNum(),param.getPageSize());
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        List<PmsXmxxVO> list = baseMapper.queryDsqBudgetProject(param,gsdm,null);
        return new PageInfo<>(list);
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryReserveList(QueryCheckParam param) {
        PageHelper.startPage(param.getPageNum(),param.getPageSize());
        String gsdm = LoginInfo.getCurrCorpCode();
        LambdaQueryWrapper<PmsXmxxEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PmsXmxxEntity::getGsdm, gsdm);
        if (StringUtils.isNotBlank(param.getKjnd())){
            wrapper.eq(PmsXmxxEntity::getSbnd, param.getKjnd());
        }
        if (StringUtils.isNotBlank(param.getCondition())){
            wrapper.and(w -> w.like(PmsXmxxEntity::getXmbh, param.getCondition())
                    .or()
                    .like(PmsXmxxEntity::getXmmc, param.getCondition())
            );
        }
        wrapper.in(PmsXmxxEntity::getShzt,
                BillCheckStatusEnum.SAVE.getStatus(),
                BillCheckStatusEnum.COMMIT.getStatus(),
                BillCheckStatusEnum.AUDIT.getStatus(),
                BillCheckStatusEnum.RETURN.getStatus());
        wrapper.orderByDesc(PmsXmxxEntity::getCreateTime);
        List<PmsXmxxEntity> list = list(wrapper);

        PageInfo<PmsXmxxEntity> pageInfo = new PageInfo<>(list);
        PageInfo<PmsXmxxDTO> dtoPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(pageInfo, dtoPageInfo);
        List<PmsXmxxDTO> dtos = pmsXmxxEDMapStruct.toDTO(list);
        dtoPageInfo.setList(dtos);
        return dtoPageInfo;
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryEstablishList(QueryCheckParam param) {
        PageHelper.startPage(param.getPageNum(),param.getPageSize());
        String gsdm = LoginInfo.getCurrCorpCode();
        LambdaQueryWrapper<PmsXmxxEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PmsXmxxEntity::getGsdm, gsdm);
        if (StringUtils.isNotBlank(param.getKjnd())){
            wrapper.eq(PmsXmxxEntity::getSbnd, param.getKjnd());
        }
        if (StringUtils.isNotBlank(param.getCondition())){
            wrapper.and(w -> w.like(PmsXmxxEntity::getXmbh, param.getCondition())
                    .or()
                    .like(PmsXmxxEntity::getXmmc, param.getCondition())
            );
        }
        wrapper.in(PmsXmxxEntity::getLczt, 2,3);
        wrapper.orderByDesc(PmsXmxxEntity::getCreateTime);
        List<PmsXmxxEntity> list = list(wrapper);

        PageInfo<PmsXmxxEntity> pageInfo = new PageInfo<>(list);
        PageInfo<PmsXmxxDTO> dtoPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(pageInfo, dtoPageInfo);
        List<PmsXmxxDTO> dtos = pmsXmxxEDMapStruct.toDTO(list);
        dtoPageInfo.setList(dtos);
        return dtoPageInfo;
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryExecutionList(QueryCheckParam param) {
        PageHelper.startPage(param.getPageNum(),param.getPageSize());
        String gsdm = LoginInfo.getCurrCorpCode();
        LambdaQueryWrapper<PmsXmxxEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PmsXmxxEntity::getGsdm, gsdm);
        if (StringUtils.isNotBlank(param.getKjnd())){
            wrapper.eq(PmsXmxxEntity::getSbnd, param.getKjnd());
        }
        if (StringUtils.isNotBlank(param.getCondition())){
            wrapper.and(w -> w.like(PmsXmxxEntity::getXmbh, param.getCondition())
                    .or()
                    .like(PmsXmxxEntity::getXmmc, param.getCondition())
            );
        }
        wrapper.in(PmsXmxxEntity::getLczt, 4,5,6,7,8,9,10,11,12,13,14);
        wrapper.orderByDesc(PmsXmxxEntity::getCreateTime);
        List<PmsXmxxEntity> list = list(wrapper);

        PageInfo<PmsXmxxEntity> pageInfo = new PageInfo<>(list);
        PageInfo<PmsXmxxDTO> dtoPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(pageInfo, dtoPageInfo);
        List<PmsXmxxDTO> dtos = pmsXmxxEDMapStruct.toDTO(list);
        dtoPageInfo.setList(dtos);
        return dtoPageInfo;
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryDoneList(QueryCheckParam param) {
        PageHelper.startPage(param.getPageNum(),param.getPageSize());
        String gsdm = LoginInfo.getCurrCorpCode();
        List<PmsXmxxEntity> list = baseMapper.queryDoneList(param,gsdm);
        PageInfo<PmsXmxxEntity> pageInfo = new PageInfo<>(list);
        PageInfo<PmsXmxxDTO> dtoPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(pageInfo, dtoPageInfo);
        List<PmsXmxxDTO> dtos = pmsXmxxEDMapStruct.toDTO(list);
        dtoPageInfo.setList(dtos);
        return dtoPageInfo;
    }

    @Override
    public Integer getNewXmlsh(String gsdm, String kjnd) {
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", gsdm);
        params.put("kjnd",kjnd);
        Integer newXmlsh = baseMapper.getNewXmlsh(params);

        if(newXmlsh == null){
            newXmlsh = 1;
        }
        return newXmlsh;
    }

    @Override
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer  nextSHJD) {
        PmsXmxxDTO entity = Optional.ofNullable(findByXmbh(param.getBillNo())).orElseThrow(() -> new GlobalException("项目申报单不存在！"));
        entity.setShzt(shzt);
        entity.setCurrentShjd(currSHJD);
        entity.setNextShjd(nextSHJD);
        entity.setFlowCode(flowCode);
        entity.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        entity.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        entity.setUpdateTime(LocalDateTime.now());
        if (StringUtils.isNotBlank(param.getCzmc())) {
            switch (param.getCzmc()) {
                case "提交":
                    entity.setSsrid(LoginInfo.getCurrEmployeeCode());
                    entity.setSsrmc(LoginInfo.getCurrEmployeeName());
                    entity.setSsrq(LocalDateTime.now());
                    //获取项目申报的项目小组成员的信息列表
                    List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(param.getBillNo());
                    if (pmsGroupMemberDTOS != null && !pmsGroupMemberDTOS.isEmpty()) {
                        // 提取 GroupMemberId 字段并拼接成以逗号开头和结尾的 shrdm 字符串
                        String shrdm = "," + pmsGroupMemberDTOS.stream()
                                .map(PmsGroupMemberDTO::getGroupMemberId)
                                .filter(StringUtils::isNotBlank)
                                .collect(Collectors.joining(",")) + ",";
                        // 提取 GroupMemberName 字段并拼接成中间用逗号分隔的 shrmc 字符串
                        String shrmc = pmsGroupMemberDTOS.stream()
                                .map(PmsGroupMemberDTO::getGroupMemberName)
                                .filter(StringUtils::isNotBlank)
                                .collect(Collectors.joining(","));
                        //TODO 方案一、配置一条专家审核的节点 审核人初始为空 提交时修改 查询最后一条审核流程
                        PubObjFlowEntity pubObjFlowEntity = pubObjFlowEntityService.selectNowNodeByCon(
                                flowCode,  String.valueOf(BillnoType.PMS.getCode()), param.getBillNo(), 1);
                        pubObjFlowEntity.setShr1(shrdm);
                        pubObjFlowEntity.setShrmc(shrmc);
                        PubObjFlowEntity flowEntity = new PubObjFlowEntity();
                        //4.储存PUB_OBJ_FLOW
                        flowEntity.setPofId(UUID.randomUUID().toString().toUpperCase());
                        flowEntity.setGsdm(LoginInfo.getCurrCorpCode());
                        flowEntity.setKjnd(LoginInfo.getCurrAccountantYear());
                        flowEntity.setModcode(BillnoType.PMS.getModCode());
                        flowEntity.setDjlx(String.valueOf(BillnoType.PMS.getCode()));
                        flowEntity.setDjh(param.getBillNo());
                        flowEntity.setFlowcode(flowCode);
                        flowEntity.setShr1(shrdm);
                        flowEntity.setShrmc(shrmc);
                        //当前节点 先写死100
                        flowEntity.setAuditFlag("100");
                        //获取下一个节点
                        flowEntity.setAuditAftFlag(pubObjFlowEntity.getAuditFlag());
                        flowEntity.setIsaudit("0");
                        flowEntity.setSpecificCheckPerson("");
                        flowEntity.setNodeName("项目小组建设成员审核");
                        //设置会签标识
                        flowEntity.setCountersignFlag(true);
                        pubObjFlowEntityService.insert(flowEntity);
                        entity.setNextShjd(100);
                    }
                    break;
                case "审核":
                    if (shzt == 4) {
                        entity.setLczt(2);
                        List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), param.getBillNo(), null,null);
                        // 初始化标识字段为false
                        boolean sfscsbs = false;
                        boolean sfscjsfa = false;
                        // 使用或逻辑设置标识字段，避免后续遍历覆盖之前的结果
                        for (AttachmentVO model : attachmentVOS){
                            if ("申报书".equals(model.getLevelTwoType())) {
                                sfscsbs = true ;
                            }
                            if ("建设方案".equals(model.getLevelTwoType())) {
                                sfscjsfa = true;
                            }
                        }
                        entity.setSfscjsfa(sfscjsfa);
                        entity.setSfscsbs(sfscsbs);
                        if (sfscsbs || sfscjsfa){
                            entity.setFjshzt(1);
                        }
                        if (sfscsbs && sfscjsfa){
                            entity.setFjshzt(2);
                        }
                        //发布审核事件
                        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.PMS,
                                BillEventType.COMMONCHECK, entity.getId()
                                , entity.getXmbh(), entity.getXmbh(), entity.getId(),null);
                        //默认为1 ，如果扩展的项目过程可以跳过部分，请求该此部分
                        applicationEventPublisher.publishEvent(billCommonEvent);
                    }
                    entity.setShrid(LoginInfo.getCurrEmployeeCode());
                    entity.setShrmc(LoginInfo.getCurrEmployeeName());
                    entity.setShrq(LocalDateTime.now());
                    break;
                default:
                    break;
            }
        }
        PmsXmxxEntity xmxxEntity = pmsXmxxEDMapStruct.toEntity(entity);
        updateById(xmxxEntity);

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Object getByIdOrBh(Long id, String bh) {
        if (id != null){
            return getById(id);
        }
        if (bh != null){
            return findByXmbh(bh);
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
    @Transactional(rollbackFor = Exception.class)
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        PmsXmxxDTO pmsXmxxDTO = findByXmbh(moduleNO);
        PmsXmxxVO pmsXmxxVO = pmsXmxxDVMapStruct.toVO(pmsXmxxDTO);

        List<PmsFundsSourceDTO> fundsSourceDTOS = pmsFundsSourceEntityService.findByBid(moduleNO);
        List<PmsFundsSourceVO> fundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(fundsSourceDTOS);

        List<PmsGroupMemberDTO> groupMemberDTOS = pmsGroupMemberEntityService.findByBid(moduleNO);
        List<PmsGroupMemberVO> groupMemberVOS = pmsGroupMemberDVMapStruct.toVO(groupMemberDTOS);

        PmsNdJxDTO ndJxDTO = pmsNdjxEntityService.findByDjbh(moduleNO);
        PmsNdjxVO ndjxVO = pmsNdJxDVMaPStruct.toVO(ndJxDTO);

        List<PmsXmjxzbDTO> xmjxzbDTOS = pmsXmjxzbEntityService.findByDjbh(moduleNO);
        List<PmsXmjxzbVO> xmjxzbVOS = pmsXmjxzbDVMapStruct.toVO(xmjxzbDTOS);

        List<PmsCsyjDTO> csyjDTOS = pmsCsyjmxEntityService.findByDjbh(moduleNO);
        List<PmsCsyjVO> csyjVOS = pmsCsyjDVMapStruct.toVO(csyjDTOS);

        ProjectBillParam param = new ProjectBillParam();
        param.setPmsXmxxVO(pmsXmxxVO);
        param.setFundsSourceList(fundsSourceVOS);
        param.setGroupMemberList(groupMemberVOS);
        param.setNdjxVO(ndjxVO);
        param.setXmjxzbList(xmjxzbVOS);
        param.setCsyjList(csyjVOS);
        return param;
    }
}




