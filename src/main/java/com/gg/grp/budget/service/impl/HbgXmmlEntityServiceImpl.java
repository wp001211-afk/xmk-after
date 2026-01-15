package com.gg.grp.budget.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.budget.dto.*;
import com.gg.grp.budget.mapStruct.*;
import com.gg.grp.budget.model.HbgXmmlEntity;
import com.gg.grp.budget.param.BudgetBillParam;
import com.gg.grp.budget.service.*;
import com.gg.grp.budget.mapper.HbgXmmlEntityMapper;
import com.gg.grp.budget.vo.*;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
* @author 123
* @description 针对表【HBG_XMML(预算申报——项目目录表)】的数据库操作Service实现
* @createDate 2026-01-07 10:49:03
*/
@Service("hbgXmmlEntityServiceImpl")
@RequiredArgsConstructor
public class HbgXmmlEntityServiceImpl extends ServiceImpl<HbgXmmlEntityMapper, HbgXmmlEntity>
    implements HbgXmmlEntityService, ProjectUpdateAudit, ProjectLifeService {
    private final HbgXmmlEDMapStruct mapStruct;

    private final HbgXmmlDVMapStruct hbgXmmlDVMapStruct;

    private final HbgJfbEntityService hbgJfbEntityService;
    private final HbgJfbDVMapStruct hbgJfbDVMapStruct;

    private final HbgJxmbEntityService hbgJxmbEntityService;
    private final HbgJxmbDVMapStruct hbgJxmbDVMapStruct;

    private final HbgXmgsEntityService hbgXmgsEntityService;
    private final HbgXmgsDVMapStruct hbgXmgsDVMapStruct;

    private final HbgYsjxzbEntityService hbgYsjxzbEntityService;
    private final HbgYsjxzbDVMapStruct hbgYsjxzbDVMapStruct;
    @Override
    public String selectMaxDjbh() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,8);
        StringBuilder bef = new StringBuilder("GBS");
        LambdaQueryWrapper<HbgXmmlEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(HbgXmmlEntity::getGsdm, gsdm)
                .eq(HbgXmmlEntity::getKjnd, kjnd)
                .likeRight(HbgXmmlEntity::getYsbh, bef.append(busiDate))
                .orderByDesc(HbgXmmlEntity::getYsbh);

        List<HbgXmmlEntity> list = list(ew);
        if(!list.isEmpty()){
            HbgXmmlEntity entity = list.get(0);
            maxBillCode = Integer.parseInt(entity.getYsbh().substring(entity.getYsbh().length()-3, entity.getYsbh().length()));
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
    public HbgXmmlDTO saveOne(HbgXmmlDTO hbgXmmlDTO, String djbh) {
        try {
            // 设置创建相关信息
            hbgXmmlDTO.setGsdm(LoginInfo.getCurrCorpCode());
            hbgXmmlDTO.setKjnd(LoginInfo.getCurrAccountantYear());
            hbgXmmlDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            hbgXmmlDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            hbgXmmlDTO.setCreateTime(LocalDateTime.now());
            hbgXmmlDTO.setYsbh(djbh);
            hbgXmmlDTO.setYssbbmdm(LoginInfo.getCurrDeptCode());
            hbgXmmlDTO.setYssbbmmc(LoginInfo.getCurrDeptName());
            hbgXmmlDTO.setFlowCode(DocumentStatus.GBS.getFlowCode());
            hbgXmmlDTO.setShzt(BillCheckStatusEnum.SAVE.getStatus());
            hbgXmmlDTO.setXmsbjeJedx(AmountToChineseUtil.convert(hbgXmmlDTO.getXmsbje()));
            hbgXmmlDTO.setCzbkjeJedx(AmountToChineseUtil.convert(hbgXmmlDTO.getCzbkje()));
            hbgXmmlDTO.setXmpfjeJedx(AmountToChineseUtil.convert(hbgXmmlDTO.getXmpfje()));
            hbgXmmlDTO.setXmkzjeJedx(AmountToChineseUtil.convert(hbgXmmlDTO.getXmkzje()));
            hbgXmmlDTO.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            hbgXmmlDTO.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
            HbgXmmlEntity entity = mapStruct.toEntity(hbgXmmlDTO);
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
    public HbgXmmlDTO updateOne(HbgXmmlDTO hbgXmmlDTO, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        hbgXmmlDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        hbgXmmlDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        hbgXmmlDTO.setUpdateTime(LocalDateTime.now());
        hbgXmmlDTO.setXmsbjeJedx(AmountToChineseUtil.convert(hbgXmmlDTO.getXmsbje()));
        hbgXmmlDTO.setCzbkjeJedx(AmountToChineseUtil.convert(hbgXmmlDTO.getCzbkje()));
        hbgXmmlDTO.setXmpfjeJedx(AmountToChineseUtil.convert(hbgXmmlDTO.getXmpfje()));
        hbgXmmlDTO.setXmkzjeJedx(AmountToChineseUtil.convert(hbgXmmlDTO.getXmkzje()));
        HbgXmmlEntity entity = mapStruct.toEntity(hbgXmmlDTO);
        entity.setShzt(1);
        LambdaUpdateWrapper<HbgXmmlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(HbgXmmlEntity::getYsbh, djbh)
                .eq(HbgXmmlEntity::getGsdm, gsdm)
                .eq(HbgXmmlEntity::getDel, false)
                .eq(HbgXmmlEntity::getKjnd, kjnd);

        boolean updated = update(entity, ew);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public HbgXmmlDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<HbgXmmlEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(HbgXmmlEntity::getYsbh, djbh)
                .eq(HbgXmmlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(HbgXmmlEntity::getDel, false)
                .eq(HbgXmmlEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        return mapStruct.toDTO(getOne(ew));
    }

    @Override
    public void del(String djbh) {
        LambdaUpdateWrapper<HbgXmmlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(HbgXmmlEntity::getYsbh,djbh)
                .eq(HbgXmmlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(HbgXmmlEntity::getDel, false)
                .eq(HbgXmmlEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(HbgXmmlEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(HbgXmmlEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(HbgXmmlEntity::getUpdateTime, LocalDateTime.now())
                .set(HbgXmmlEntity::getDel, true)
                .set(HbgXmmlEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(HbgXmmlEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(HbgXmmlEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }

    @Override
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        HbgXmmlDTO dto  = Optional.ofNullable(findByDjbh(param.getBillNo())).orElseThrow(() -> new GlobalException("预算申请单不存在！"));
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
                        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
//                        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.AAB,
//                                BillEventType.COMMONCHECK,Long.valueOf(dto.getId())
//                                , dto.getDjbh(),dto.getXmbh(), null,DocumentStatus.YSJD.getModeCode());
//                        applicationEventPublisher.publishEvent(billCommonEvent);
                    }
                    dto.setShrid(LoginInfo.getCurrEmployeeCode());
                    dto.setShrmc(LoginInfo.getCurrEmployeeName());
                    dto.setShrq(LocalDateTime.now());
                    break;
                default:
                    break;
            }
        }
        HbgXmmlEntity entity = mapStruct.toEntity(dto);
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
        return baseMapper.validAuditNode(mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return baseMapper.findAuditorInfo(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        HbgXmmlDTO returnHbgXmmlDTO = findByDjbh(moduleNO);
        HbgJxmbDTO returnHbgJxmbDTO = hbgJxmbEntityService.findByDjbh(moduleNO);
        List<HbgJfbDTO> returnHbgJfbDTOList = hbgJfbEntityService.findByDjbh(moduleNO);
        HbgXmgsDTO returnHbgXmgsDTO = hbgXmgsEntityService.findByDjbh(moduleNO);
        List<HbgYsjxzbDTO> returnHbgYsjxzbDTOList = hbgYsjxzbEntityService.findByDjbh(moduleNO);

        HbgXmmlVO returnHbgXmmlVO = hbgXmmlDVMapStruct.toVO(returnHbgXmmlDTO);
        HbgJxmbVO returnHbgJxmbVO = hbgJxmbDVMapStruct.toVO(returnHbgJxmbDTO);
        List<HbgJfbVO> returnHbgJfbVOList = hbgJfbDVMapStruct.toVO(returnHbgJfbDTOList);
        HbgXmgsVO returnHbgXmgsVO = hbgXmgsDVMapStruct.toVO(returnHbgXmgsDTO);
        List<HbgYsjxzbVO> returnHbgYsjxzbVOList = hbgYsjxzbDVMapStruct.toVO(returnHbgYsjxzbDTOList);

        BudgetBillParam param = new BudgetBillParam();
        param.setHbgXmmlVO(returnHbgXmmlVO);
        param.setHbgJxmbVO(returnHbgJxmbVO);
        param.setHbgJfbVOList(returnHbgJfbVOList);
        param.setHbgXmgsVO(returnHbgXmgsVO);
        param.setHbgYsjxzbVOList(returnHbgYsjxzbVOList);

        return param;
    }
}




