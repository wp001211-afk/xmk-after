package com.gg.grp.project.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.model.LzglMlEntity;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.dto.ProjectChangeDTO;
import com.gg.grp.project.mapStruct.*;
import com.gg.grp.project.model.PmsXmxxEntity;
import com.gg.grp.project.model.ProjectChangeEntity;
import com.gg.grp.project.param.ProjectChangeBillParam;
import com.gg.grp.project.service.*;
import com.gg.grp.project.mapper.ProjectChangeEntityMapper;
import com.gg.grp.project.vo.PmsFundsSourceVO;
import com.gg.grp.project.vo.PmsGroupMemberVO;
import com.gg.grp.project.vo.ProjectChangeVO;
import com.gg.grp.projectLife.service.ProjectLifeService;
import com.sun.org.apache.regexp.internal.RE;
import com.sun.xml.internal.bind.v2.TODO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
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
        LambdaUpdateWrapper<ProjectChangeEntity> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(ProjectChangeEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ProjectChangeEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(ProjectChangeEntity::isDel, false)
                .eq(ProjectChangeEntity::getDjbh, projectChangeDTO.getDjbh())
                .set(ProjectChangeEntity::getZjjhysAfter, projectChangeDTO.getZjjhysAfter())
                .set(ProjectChangeEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(ProjectChangeEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName());
        update(wrapper);
        return selectByDjbh(projectChangeDTO.getDjbh());
    }

    @Override
    public ProjectChangeDTO selectByDjbh(String djbh) {
        ProjectChangeEntity projectChangeEntity = getOne(new LambdaQueryWrapper<ProjectChangeEntity>()
                .eq(ProjectChangeEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ProjectChangeEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(ProjectChangeEntity::isDel, false)
                .eq(ProjectChangeEntity::getDjbh, djbh));
        return projectChangeEDMapStruct.toDTO(projectChangeEntity);
    }

    @Override
    public void deleteByDjbh(String  djbh) {
        LambdaUpdateWrapper<ProjectChangeEntity> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(ProjectChangeEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ProjectChangeEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(ProjectChangeEntity::isDel, false)
                .eq(ProjectChangeEntity::getDjbh, djbh)
                .set(ProjectChangeEntity::isDel, true)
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
        projectChangeDTO.setZjjhysBefore(lzglXmxxDTO.getXmys());
        projectChangeDTO.setGsdm(LoginInfo.getCurrCorpCode());
        projectChangeDTO.setKjnd(LoginInfo.getCurrAccountantYear());
        projectChangeDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
        projectChangeDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
        projectChangeDTO.setCreateTime(LocalDateTime.now());
        projectChangeDTO.setTbrdm(LoginInfo.getCurrEmployeeCode());
        projectChangeDTO.setTbrmc(LoginInfo.getCurrEmployeeName());
        projectChangeDTO.setTbbmdm(LoginInfo.getCurrDeptCode());
        projectChangeDTO.setTbbmmc(LoginInfo.getCurrDeptName());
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
                .eq(ProjectChangeEntity::isDel, false)
                .eq(ProjectChangeEntity::getXmbh, xmbh);
        return projectChangeEDMapStruct.toDTO( getOne(ew));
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
                        System.out.println("entity = " + entity);
                    }
                    entity.setShrid(LoginInfo.getCurrEmployeeCode());
                    entity.setShrmc(LoginInfo.getCurrEmployeeName());
                    entity.setShrq(LocalDateTime.now());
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
        return baseMapper.validAuditNode(mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return baseMapper.findAuditorInfo(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {

        ProjectChangeVO projectChangeVO = new ProjectChangeVO();
        PmsXmxxDTO dto = pmsXmxxEntityService.findByXmbh(moduleNO);
        BeanUtils.copyProperties(dto,projectChangeVO);
        ProjectChangeDTO cahngedto = selectByDjbh(moduleNO);
        projectChangeVO = projectChangeDVMapStruct.toVO(cahngedto);

        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(moduleNO);
        List<PmsFundsSourceVO> fundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
        List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(moduleNO);
        List<PmsGroupMemberVO> groupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);

        ProjectChangeBillParam param = new ProjectChangeBillParam();
        param.setProjectChangeVO(projectChangeVO);
        param.setFundsSourceList(fundsSourceVOS);
        param.setGroupMemberList(groupMemberVOS);
        return param;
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
        return 0L;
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
}




