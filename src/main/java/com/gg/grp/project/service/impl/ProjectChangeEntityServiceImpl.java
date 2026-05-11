package com.gg.grp.project.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.base.service.impl.AttachmentRelService;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.mapper.CommonAuditMapper;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.dto.ProjectChangeDTO;
import com.gg.grp.project.mapStruct.*;
import com.gg.grp.project.mapper.ProjectChangeEntityMapper;
import com.gg.grp.project.model.ProjectChangeEntity;
import com.gg.grp.project.param.ProjectChangeBillParam;
import com.gg.grp.project.param.ProjectPreQueryParams;
import com.gg.grp.project.service.*;
import com.gg.grp.project.vo.*;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【PMS_XMXX_CHANGE(项目变更记录表)】的数据库操作Service实现
* @createDate 2025-12-05 10:09:19
*/
@Service("projectChangeEntityServiceImpl")
public class ProjectChangeEntityServiceImpl extends ServiceImpl<ProjectChangeEntityMapper, ProjectChangeEntity>
    implements ProjectChangeEntityService, ProjectLifeService, ProjectUpdateAudit, CheckBillMet {

    @Autowired
    private ProjectChangeEDMapStruct projectChangeEDMapStruct;
    @Autowired
    private PmsXmxxEntityService pmsXmxxEntityService;
    @Autowired
    private PmsFundsSourceEntityService pmsFundsSourceEntityService;
    @Autowired
    private PmsGroupMemberEntityService pmsGroupMemberEntityService;
    @Autowired
    private PmsFundsSourceDVMapStruct pmsFundsSourceDVMapStruct;
    @Autowired
    private PmsGroupMemberDVMapStruct pmsGroupMemberDVMapStruct;
    @Autowired
    private ProjectChangeDVMapStruct projectChangeDVMapStruct;
    @Autowired
    private AttachmentService attachmentService;
    @Autowired
    private AttachmentRelService attachmentRelService;
    @Autowired
    private CommonAuditMapper commonAuditMapper;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private PmsXmxxDVMapStruct pmsXmxxDVMapStruct;
    /**
     * 插入变更记录 PCB ProjectChangeBill
     * @param projectChangeDTO 参数
     * @return
     */
    @Override
    public ProjectChangeDTO insert(ProjectChangeDTO projectChangeDTO) {
        String djbh = selectMaxDjbh();
        projectChangeDTO.setDjbh(djbh);
        projectChangeDTO.setBgsx(0);
        projectChangeDTO.setGsdm(LoginInfo.getCurrCorpCode());
        projectChangeDTO.setKjnd(LoginInfo.getCurrAccountantYear());
        projectChangeDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
        projectChangeDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
        projectChangeDTO.setCreateTime(LocalDateTime.now());
        projectChangeDTO.setTbrdm(LoginInfo.getCurrEmployeeCode());
        projectChangeDTO.setTbrmc(LoginInfo.getCurrEmployeeName());
        projectChangeDTO.setTbbmdm(LoginInfo.getCurrDeptCode());
        projectChangeDTO.setTbbmmc(LoginInfo.getCurrDeptName());
        projectChangeDTO.setFlowCode(DocumentStatus.PCB.getFlowCode());
        projectChangeDTO.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
        projectChangeDTO.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
        ProjectChangeEntity entity = projectChangeEDMapStruct.toEntity(projectChangeDTO);
        boolean save = save(entity);
        if ( save){
            return selectByDjbh(djbh);
        }else {
            return null;
        }
    }

    @Override
    public ProjectChangeDTO update(ProjectChangeDTO projectChangeDTO) {
        LambdaQueryWrapper<ProjectChangeEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProjectChangeEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ProjectChangeEntity::getDel, false)
                .eq(ProjectChangeEntity::getDjbh, projectChangeDTO.getDjbh());
        ProjectChangeEntity changeEntity = getOne(wrapper);
        if (changeEntity != null && changeEntity.getTbrdm() !=null){
            changeEntity.setXdzt(1);
            changeEntity.setZjjhysAfter( projectChangeDTO.getZjjhysAfter());
            changeEntity.setUpdatePeopleId( LoginInfo.getCurrEmployeeCode());
            changeEntity.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        }else if (changeEntity.getTbrdm() == null || changeEntity.getTbrdm().isEmpty()) {
            changeEntity.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            changeEntity.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            changeEntity.setCreateTime(LocalDateTime.now());
            changeEntity.setTbrdm(LoginInfo.getCurrEmployeeCode());
            changeEntity.setTbrmc(LoginInfo.getCurrEmployeeName());
            changeEntity.setTbbmdm(LoginInfo.getCurrDeptCode());
            changeEntity.setTbbmmc(LoginInfo.getCurrDeptName());
            changeEntity.setXdzt(1);
            changeEntity.setZjjhysAfter( projectChangeDTO.getZjjhysAfter());
        }
        update(changeEntity, wrapper);
        return selectByDjbh(projectChangeDTO.getDjbh());
    }

    @Override
    public ProjectChangeDTO selectByDjbh(String djbh) {
        ProjectChangeEntity projectChangeEntity = getOne(new LambdaQueryWrapper<ProjectChangeEntity>()
                .eq(ProjectChangeEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ProjectChangeEntity::getDel, false)
                .eq(ProjectChangeEntity::getDjbh, djbh));
        return projectChangeEDMapStruct.toDTO(projectChangeEntity);
    }

    @Override
    public void deleteByDjbh(String  djbh) {
        LambdaUpdateWrapper<ProjectChangeEntity> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(ProjectChangeEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ProjectChangeEntity::getDel, false)
                .eq(ProjectChangeEntity::getDjbh, djbh)
                .set(ProjectChangeEntity::getDel, true)
                .set(ProjectChangeEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(ProjectChangeEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(ProjectChangeEntity::getUpdateTime, LocalDateTime.now())
                .set(ProjectChangeEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(ProjectChangeEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName());
        update(wrapper);
    }

    @Override
    public void insert(LzglXmxxDTO lzglXmxxDTO) {
        String djbh = selectMaxDjbh();
        ProjectChangeEntity projectChangeDTO = new ProjectChangeEntity();
        projectChangeDTO.setXmbh(lzglXmxxDTO.getXmbh());
        projectChangeDTO.setDjbh(djbh);
        projectChangeDTO.setBgsx(0);
        projectChangeDTO.setXdzt(0);
        projectChangeDTO.setZjjhysBefore(lzglXmxxDTO.getXmys());
        projectChangeDTO.setGsdm(LoginInfo.getCurrCorpCode());
        projectChangeDTO.setKjnd(LoginInfo.getCurrAccountantYear());
//        projectChangeDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
//        projectChangeDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
//        projectChangeDTO.setCreateTime(LocalDateTime.now());
//        projectChangeDTO.setTbrdm(LoginInfo.getCurrEmployeeCode());
//        projectChangeDTO.setTbrmc(LoginInfo.getCurrEmployeeName());
//        projectChangeDTO.setTbbmdm(LoginInfo.getCurrDeptCode());
//        projectChangeDTO.setTbbmmc(LoginInfo.getCurrDeptName());
        projectChangeDTO.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
        projectChangeDTO.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
        save(projectChangeDTO);
    }

    @Override
    public String selectMaxDjbh() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();

        // 修复空指针问题
        if (busiDate == null) {
            throw new IllegalStateException("业务日期不能为空");
        }
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,8);
        StringBuilder bef = new StringBuilder("PCB");
        LambdaQueryWrapper<ProjectChangeEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(ProjectChangeEntity::getGsdm, gsdm)
                .eq(ProjectChangeEntity::getKjnd, kjnd)
                .likeRight(ProjectChangeEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(ProjectChangeEntity::getDjbh);

        List<ProjectChangeEntity> list = list(ew);
        if(!list.isEmpty()){
            ProjectChangeEntity projectChangeEntity = list.get(0);
            maxBillCode = Integer.parseInt(projectChangeEntity.getDjbh().substring(projectChangeEntity.getDjbh().length()-3, projectChangeEntity.getDjbh().length()));
        }
        int newBillCode = maxBillCode +1;
        String billCode = String.valueOf(newBillCode);
        while(true){
            if(billCode.length() == 3){
                break;
            }else{
                billCode = String.format("%03d", newBillCode);

            }
        }
        return bef.append(billCode).toString();
    }

    @Override
    public ProjectChangeDTO selectByXmbh(String xmbh) {
        LambdaQueryWrapper<ProjectChangeEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ProjectChangeEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ProjectChangeEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(ProjectChangeEntity::getDel, false)
                .eq(ProjectChangeEntity::getXmbh, xmbh);
        return projectChangeEDMapStruct.toDTO( getOne(ew));
    }

    @Override
    public PageInfo<DxdProjectVO> queryDxdList(ProjectPreQueryParams params) {

        LambdaQueryWrapper<ProjectChangeEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProjectChangeEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ProjectChangeEntity::getDel, false);
        wrapper.ne(ProjectChangeEntity::getShzt, 4);
        String zydm = LoginInfo.getCurEmployeeCode();
        if (StringUtils.isNotBlank(zydm)) {
            wrapper.apply("EXISTS (SELECT 1 FROM PMS_XMXX xmxx WHERE xmxx.XMBH = PMS_XMXX_CHANGE.XMBH AND xmxx.GSDM = PMS_XMXX_CHANGE.GSDM AND xmxx.KJND = PMS_XMXX_CHANGE.KJND AND (xmxx.DEL = 0 OR xmxx.DEL = '0') AND xmxx.ZXLXDM IN (SELECT PYSP.TYPE_CODE FROM PMS_YEARLY_SPECIAL_PROJECT PYSP LEFT JOIN GPM_USERDATA userData ON userData.DATACODE = PYSP.YEARLY_SPECIAL_PROJECT_ID WHERE PYSP.TYPE_NAME IS NOT NULL AND PYSP.DEL = 0 AND PYSP.END_DATE IS NOT NULL AND userData.ZYDM = {0} GROUP BY PYSP.TYPE_CODE))", zydm);
        } else {
            wrapper.apply("1 = 0");
        }
//                .eq(ProjectChangeEntity::getXdzt, 0);
        if (StringUtils.isNotBlank(params.getCondition())){
            wrapper.like(ProjectChangeEntity::getXmbh, params.getCondition())
                    .or()
                    .like(ProjectChangeEntity::getXmmc, params.getCondition());
        }
//        if (StringUtils.isNotBlank(params.getXmbh())){
//            wrapper.eq(ProjectChangeEntity::getXmbh, params.getXmbh());
//        }
        if (StringUtils.isNotBlank(params.getKjnd())){
            wrapper.eq(ProjectChangeEntity::getKjnd, params.getKjnd());
        }
        wrapper.orderByDesc(ProjectChangeEntity::getCreateTime);
        PageHelper.startPage(params.getPageNum(), params.getPageSize());
        List<ProjectChangeEntity> projectChangeEntities = list(wrapper);
        PageInfo<ProjectChangeEntity> projectChangeEntityPageInfo = new PageInfo<>(projectChangeEntities);
        List<DxdProjectVO> dxdProjectVOList = new ArrayList<>();
        projectChangeEntities.forEach(item -> {
            PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(item.getXmbh());
            DxdProjectVO dxdProjectVO = new DxdProjectVO();
            dxdProjectVO.setDjbh(item.getDjbh());
            dxdProjectVO.setXmbh(xmxxDTO.getXmbh());
            dxdProjectVO.setSbnd(xmxxDTO.getSbnd());
            dxdProjectVO.setSbsj(xmxxDTO.getSbsj());
            dxdProjectVO.setXmmc(xmxxDTO.getXmmc());
            dxdProjectVO.setSybmmc(xmxxDTO.getSybmmc());
            dxdProjectVO.setXmfzrmc(xmxxDTO.getXmfzrmc());
            dxdProjectVO.setZjjhys(xmxxDTO.getZjjhys());
            dxdProjectVO.setState(String.valueOf(item.getShzt()));
            if (item.getXdzt() == 0 && item.getShzt() == 1) {
                dxdProjectVO.setState("待修订");
                dxdProjectVO.setXdzt("未修订");
            }
            else  if (item.getXdzt() == 1  && item.getShzt() == 1) {
                dxdProjectVO.setState("已保存");
                dxdProjectVO.setXdzt("已修订");
            }
            else  if (item.getXdzt() == -1) {
                dxdProjectVO.setXdzt("已退回");
            }
            dxdProjectVOList.add(dxdProjectVO);
        });
        PageInfo<DxdProjectVO> pageInfo = new PageInfo<>(dxdProjectVOList);
        BeanUtils.copyProperties(projectChangeEntityPageInfo, pageInfo);
        pageInfo.setList(dxdProjectVOList);
        return pageInfo;
    }

    @Override
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {

        ProjectChangeDTO entity = Optional.ofNullable(selectByDjbh(param.getBillNo())).orElseThrow(() -> new GlobalException("项目申报单不存在！"));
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
                    break;
                case "审核":
                    if (shzt == 4) {
                        //TODO 终审后修改金额 和附件
                        PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(entity.getXmbh());
                        xmxxDTO.setZjjhys(entity.getZjjhysAfter());
                        xmxxDTO.setLczt(4);
                        pmsXmxxEntityService.updateOne(xmxxDTO,entity.getXmbh());

                        List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), xmxxDTO.getXmbh(), null, null);

                        attachmentRelService.updateBydjbh(attachmentVOS,xmxxDTO.getXmbh());

                        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
                        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.PCB,
                                BillEventType.COMMONCHECK,Long.valueOf(entity.getId())
                                , entity.getDjbh(),entity.getXmbh(), null,DocumentStatus.XDJD.getModeCode());
                        applicationEventPublisher.publishEvent(billCommonEvent);
                    }
                    entity.setShrid(LoginInfo.getCurrEmployeeCode());
                    entity.setShrmc(LoginInfo.getCurrEmployeeName());
                    entity.setShrq(LocalDateTime.now());
                    break;
                case "退回制编人":
                    entity.setXdzt(-1);
                    break;
                default:
                    break;
            }
        }
        ProjectChangeEntity projectChangeEntity = projectChangeEDMapStruct.toEntity(entity);
        updateById(projectChangeEntity);
    }

    @Override
    public Object getByIdOrBh(Long id, String djbh) {
        if (id != null){
            return getById(id);
        }
        if (djbh != null){
            return selectByDjbh(djbh);
        }
        return null;
    }

    @Override
    public boolean validAuditNode(String mlid, String jdshtj, String kjnd, String gsdm) {
        return commonAuditMapper.validAuditNodeCommon("JSXMK.PMS_XMXX_CHANGE",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        ProjectChangeDTO cahngedto = selectByDjbh(moduleNO);
        ProjectChangeVO projectChangeVO = new ProjectChangeVO();
        PmsXmxxDTO dto = pmsXmxxEntityService.findByXmbh(cahngedto.getXmbh());

        projectChangeVO = projectChangeDVMapStruct.toVO(cahngedto);

        PmsXmxxVO pmsXmxxVO = pmsXmxxDVMapStruct.toVO(dto);
        BeanUtils.copyProperties(pmsXmxxVO,projectChangeVO);

        projectChangeVO.setState(String.valueOf(dto.getShzt()));
        projectChangeVO.setShzt(cahngedto.getShzt());
        projectChangeVO.setDjbh(cahngedto.getDjbh());

        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(cahngedto.getXmbh());
        List<PmsFundsSourceVO> fundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
        List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(cahngedto.getXmbh());
        List<PmsGroupMemberVO> groupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);

        ProjectChangeBillParam param = new ProjectChangeBillParam();
        param.setProjectChangeVO(projectChangeVO);
        param.setFundsSourceList(fundsSourceVOS);
        param.setGroupMemberList(groupMemberVOS);
        return param;
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return commonAuditMapper.findCheckBillTotal("JSXMK.PMS_XMXX_CHANGE",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param) {
        return queryCheckBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
//        return Collections.emptyList();
        return baseMapper.queryCheckBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put("label", "项目编号");
                        json1.put("value",item.getXmbh());
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "修订前——资金计划金额");
                        json2.put("value",item.getZjjhysBefore());
                        JSONObject json3 = new JSONObject();
                        json3.put("label","修订后——资金计划金额");
                        json3.put("value",item.getZjjhysAfter());
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.PCB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.PCB.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return commonAuditMapper.findLogTotal("JSXMK.PMS_XMXX_CHANGE",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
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
                        json1.put("value",item.getXmbh());
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "修订前——资金计划金额");
                        json2.put("value",item.getZjjhysBefore());
                        JSONObject json3 = new JSONObject();
                        json3.put("label","修订后——资金计划金额");
                        json3.put("value",item.getZjjhysAfter());
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.PCB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.PCB.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }


    @Override
    public Long findMyApplicationsTotal(QueryCheckParam param) {
        return baseMapper.findMyApplicationsTotal(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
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
                        json1.put("value",item.getXmbh());
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "修订前——资金计划金额");
                        json2.put("value",item.getZjjhysBefore());
                        JSONObject json3 = new JSONObject();
                        json3.put("label","修订后——资金计划金额");
                        json3.put("value",item.getZjjhysAfter());
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.PCB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.PCB.getBillType());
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




