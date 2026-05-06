package com.gg.grp.acceptance.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.acceptance.dto.AcceptanceApplyDTO;
import com.gg.grp.acceptance.dto.AcceptanceProjectDTO;
import com.gg.grp.acceptance.dto.AcceptanceProjectMxxxDTO;
import com.gg.grp.acceptance.mapStruct.AcceptanceProjectDVMapStruct;
import com.gg.grp.acceptance.mapStruct.AcceptanceProjectEDMapStruct;
import com.gg.grp.acceptance.model.AcceptanceApplyEntity;
import com.gg.grp.acceptance.model.AcceptanceProjectEntity;
import com.gg.grp.acceptance.service.AcceptanceProjectEntityService;
import com.gg.grp.acceptance.mapper.AcceptanceProjectEntityMapper;
import com.gg.grp.acceptance.service.AcceptanceProjectMxxxEntityService;
import com.gg.grp.acceptance.vo.AcceptanceProjectVO;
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
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.event.model.BillOneToManyEvent;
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

import java.io.FileInputStream;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【ACCEPTANCE_PROJECT_ML(项目验收目录表)】的数据库操作Service实现
* @createDate 2025-12-16 17:23:24
*/
@Service("acceptanceProjectEntityServiceImpl")
@RequiredArgsConstructor
public class AcceptanceProjectEntityServiceImpl extends ServiceImpl<AcceptanceProjectEntityMapper, AcceptanceProjectEntity>
    implements AcceptanceProjectEntityService, ProjectLifeService, ProjectUpdateAudit, CheckBillMet {

    private final AcceptanceProjectDVMapStruct acceptanceProjectDVMapStruct;

    private final AcceptanceProjectEDMapStruct acceptanceProjectEDMapStruct;

    private final CommonAuditMapper commonAuditMapper;

    private final ApplicationEventPublisher applicationEventPublisher;

    private final AcceptanceProjectMxxxEntityService acceptanceProjectMxxxEntityService;
    @Override
    public AcceptanceProjectDTO saveOne(AcceptanceProjectDTO acceptanceProjectDTO, String djbh) {
        try {
            // 设置创建相关信息
            acceptanceProjectDTO.setGsdm(LoginInfo.getCurrCorpCode());
            acceptanceProjectDTO.setKjnd(LoginInfo.getCurrAccountantYear());
            acceptanceProjectDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            acceptanceProjectDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            acceptanceProjectDTO.setCreateTime(LocalDateTime.now());
            acceptanceProjectDTO.setDjbh(djbh);
            acceptanceProjectDTO.setTbnd(LoginInfo.getCurrAccountantYear());
            acceptanceProjectDTO.setTbrdm(LoginInfo.getCurrEmployeeCode());
            acceptanceProjectDTO.setTbrmc(LoginInfo.getCurrEmployeeName());
            acceptanceProjectDTO.setTbbmdm(LoginInfo.getCurrDeptCode());
            acceptanceProjectDTO.setTbbmmc(LoginInfo.getCurrDeptName());
            acceptanceProjectDTO.setFlowCode(DocumentStatus.PAB.getFlowCode());
            acceptanceProjectDTO.setShzt(BillCheckStatusEnum.SAVE.getStatus());
            acceptanceProjectDTO.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            acceptanceProjectDTO.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
            AcceptanceProjectEntity entity = acceptanceProjectEDMapStruct.toEntity(acceptanceProjectDTO);
            entity.setId(null);
            boolean saved = save(entity);
            UpdateAttachmentRelUtils.updateRel(BillnoType.PAB, djbh);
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
    public AcceptanceProjectDTO updateOne(AcceptanceProjectDTO acceptanceProjectDTO, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        acceptanceProjectDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        acceptanceProjectDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        acceptanceProjectDTO.setUpdateTime(LocalDateTime.now());
        AcceptanceProjectEntity entity = acceptanceProjectEDMapStruct.toEntity(acceptanceProjectDTO);

        LambdaUpdateWrapper<AcceptanceProjectEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(AcceptanceProjectEntity::getDjbh, djbh)
                .eq(AcceptanceProjectEntity::getGsdm, gsdm)
                .eq(AcceptanceProjectEntity::getDel, false);
//                .eq(AcceptanceProjectEntity::getKjnd, kjnd);

        boolean updated = update(entity, ew);
        UpdateAttachmentRelUtils.updateRel(BillnoType.PAB, djbh);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public AcceptanceProjectDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<AcceptanceProjectEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(AcceptanceProjectEntity::getDjbh, djbh)
                .eq(AcceptanceProjectEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(AcceptanceProjectEntity::getDel, false);
        return acceptanceProjectEDMapStruct.toDTO(getOne(ew));
    }

    @Override
    public String selectMaxDjbh() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,8);
        StringBuilder bef = new StringBuilder("PAB");
        LambdaQueryWrapper<AcceptanceProjectEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(AcceptanceProjectEntity::getGsdm, gsdm)
                .eq(AcceptanceProjectEntity::getKjnd, kjnd)
                .likeRight(AcceptanceProjectEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(AcceptanceProjectEntity::getDjbh);

        List<AcceptanceProjectEntity> list = list(ew);
        if(!list.isEmpty()){
            AcceptanceProjectEntity entity = list.get(0);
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

        LambdaUpdateWrapper<AcceptanceProjectEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(AcceptanceProjectEntity::getDjbh, djbh)
                .eq(AcceptanceProjectEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(AcceptanceProjectEntity::getDel, false)
                .set(AcceptanceProjectEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(AcceptanceProjectEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(AcceptanceProjectEntity::getUpdateTime, LocalDateTime.now())
                .set(AcceptanceProjectEntity::getDel, true)
                .set(AcceptanceProjectEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(AcceptanceProjectEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(AcceptanceProjectEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }

    @Override
    public PageInfo<AcceptanceProjectVO> queryDxmysList(SubscribeQryParam dto) {
        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());

        List<AcceptanceProjectVO> list = baseMapper.queryDxmysList1(dto, LoginInfo.getCurrCorpCode());
        list.forEach(item -> {
            if (StringUtils.isNotBlank(item.getDjbh()) && item.getShzt() != null) {
                switch (item.getShzt()) {
                    case 1:
                        item.setApplyState("已验收，待提交");
                        break;
                    case 2:
                        item.setApplyState("已验收，待审核");
                        break;
                    case 3:
                        item.setApplyState("已验收，审核中");
                        break;
                    case 4:
                        item.setApplyState("验收完成");
                        break;
                    case 5:
                        item.setApplyState("已验收，审核退回");
                        break;
                    case 6:
                        item.setApplyState("已验收收回");
                        break;
                    case 7:
                        item.setApplyState("已验收，审核拒绝");
                        break;
                    default:
                        item.setApplyState("未验收");
                        break;
                }
            } else {
                item.setApplyState("未验收");
            }
        });
        return new PageInfo<>(list);
    }

    @Override
    public PageInfo<AcceptanceProjectVO> queryYysApplyList(SubscribeQryParam dto) {
        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
        List<AcceptanceProjectVO> list = baseMapper.queryYysApplyList(dto,LoginInfo.getCurrEmployeeCode(), LoginInfo.getCurrCorpCode());
        list.forEach(item -> {
            if (StringUtils.isNotBlank(item.getDjbh()) && item.getShzt() != null) {
                switch (item.getShzt()) {
                    case 1:
                        item.setApplyState("已验收，待提交");
                        break;
                    case 2:
                        item.setApplyState("已验收，待审核");
                        break;
                    case 3:
                        item.setApplyState("已验收，审核中");
                        break;
                    case 4:
                        item.setApplyState("验收完成");
                        break;
                    case 5:
                        item.setApplyState("已验收，审核退回");
                        break;
                    default:
                        item.setApplyState("未验收");
                        break;
                }
            } else {
                item.setApplyState("未验收");
            }
        });
        return new PageInfo<>(list);
    }

    @Override
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        AcceptanceProjectDTO dto  = Optional.ofNullable(findByDjbh(param.getBillNo())).orElseThrow(() -> new GlobalException("项目申报单不存在！"));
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
                        List<AcceptanceProjectMxxxDTO> acceptanceProjectMxxxDTOS = acceptanceProjectMxxxEntityService.findByDjbh(dto.getDjbh());
                        List<String> xmbhList = acceptanceProjectMxxxDTOS.stream().map(AcceptanceProjectMxxxDTO::getXmbh).collect(Collectors.toList());
                        BillOneToManyEvent billCommonEvent = new BillOneToManyEvent(this, DocumentStatus.PAB,
                                BillEventType.COMMONCHECK,Long.valueOf(dto.getId())
                                , dto.getDjbh(),xmbhList, null, DocumentStatus.YSJD.getModeCode());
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
        AcceptanceProjectEntity entity = acceptanceProjectEDMapStruct.toEntity(dto);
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
        return commonAuditMapper.validAuditNodeCommon("JSXMK.ACCEPTANCE_PROJECT_ML",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        AcceptanceProjectDTO dto = findByDjbh(moduleNO);
        return acceptanceProjectDVMapStruct.toVO(dto);
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return commonAuditMapper.findCheckBillTotal("JSXMK.ACCEPTANCE_PROJECT_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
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
                        acceptanceProjectMxxxEntityService.findByDjbh(item.getBillNo()).stream().forEach(mxxxDto -> {
                            int increment = xh.getAndIncrement();
                            JSONObject json1 = new JSONObject();
                            json1.put("label", "项目名称");
                            json1.put("value", item.getXmmc() != null ? item.getXmmc() : "");
                            JSONObject json2 = new JSONObject();
                            json2.put("label", "采购方案名称" + increment);
                            json2.put("value", mxxxDto.getCgfamc() != null ? mxxxDto.getCgfamc() : "");
                            JSONObject json3 = new JSONObject();
                            json3.put("label", "合同编号" + increment);
                            json3.put("value", mxxxDto.getHtbh() != null ? mxxxDto.getHtbh() : "");
                            JSONObject json4 = new JSONObject();
                            json4.put("label", "合同金额" + increment);
                            json4.put("value", mxxxDto.getHtje() != null ? mxxxDto.getHtje() : 0);
                            jsonArray.add(json1);
                            jsonArray.add(json2);
                            jsonArray.add(json3);
                            jsonArray.add(json4);
                        });
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.PAB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.PAB.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return commonAuditMapper.findLogTotal("JSXMK.ACCEPTANCE_PROJECT_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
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
                        acceptanceProjectMxxxEntityService.findByDjbh(item.getBillNo()).stream().forEach(mxxxDto -> {
                            int increment = xh.getAndIncrement();
                            JSONObject json1 = new JSONObject();
                            json1.put("label", "项目名称");
                            json1.put("value", item.getXmmc() != null ? item.getXmmc() : "");
                            JSONObject json2 = new JSONObject();
                            json2.put("label", "采购方案名称" + increment);
                            json2.put("value", mxxxDto.getCgfamc() != null ? mxxxDto.getCgfamc() : "");
                            JSONObject json3 = new JSONObject();
                            json3.put("label", "合同编号" + increment);
                            json3.put("value", mxxxDto.getHtbh() != null ? mxxxDto.getHtbh() : "");
                            JSONObject json4 = new JSONObject();
                            json4.put("label", "合同金额" + increment);
                            json4.put("value", mxxxDto.getHtje() != null ? mxxxDto.getHtje() : 0);
                            jsonArray.add(json1);
                            jsonArray.add(json2);
                            jsonArray.add(json3);
                            jsonArray.add(json4);
                        });
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.PAB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.PAB.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findMyApplicationsTotal(QueryCheckParam param) {
        return commonAuditMapper.findMyApplicationsTotal("JSXMK.ACCEPTANCE_PROJECT_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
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
                        AtomicInteger xh = new AtomicInteger(1);
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        acceptanceProjectMxxxEntityService.findByDjbh(item.getBillNo()).stream().forEach(mxxxDto -> {
                            int increment = xh.getAndIncrement();
                            JSONObject json1 = new JSONObject();
                            json1.put("label", "项目名称");
                            json1.put("value", mxxxDto.getXmmc() != null ? mxxxDto.getXmmc() : "");
                            JSONObject json2 = new JSONObject();
                            json2.put("label", "采购方案名称" + increment);
                            json2.put("value", mxxxDto.getCgfamc() != null ? mxxxDto.getCgfamc() : "");
                            JSONObject json3 = new JSONObject();
                            json3.put("label", "合同编号" + increment);
                            json3.put("value", mxxxDto.getHtbh() != null ? mxxxDto.getHtbh() : "");
                            JSONObject json4 = new JSONObject();
                            json4.put("label", "合同金额" + increment);
                            json4.put("value", mxxxDto.getHtje() != null ? mxxxDto.getHtje() : 0);
                            jsonArray.add(json1);
                            jsonArray.add(json2);
                            jsonArray.add(json3);
                            jsonArray.add(json4);
                        });
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.PAB.getComment());
                        checkBillVO.setBillTypeId(BillnoType.PAB.getBillType());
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




