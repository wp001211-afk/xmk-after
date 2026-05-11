package com.gg.grp.construction.service.impl;

import com.alibaba.druid.sql.visitor.functions.If;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.acceptance.vo.AcceptanceAdvanceApplyMlVO;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.mapper.CommonAuditMapper;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.construction.dto.ConstructionContentDTO;
import com.gg.grp.construction.dto.ConstructionHtmxDTO;
import com.gg.grp.construction.dto.ConstructionMlDTO;
import com.gg.grp.construction.dto.ConstructionPlanDTO;
import com.gg.grp.construction.mapStruct.*;
import com.gg.grp.construction.model.ConstructionMlEntity;
import com.gg.grp.construction.param.ConstructionBillParam;
import com.gg.grp.construction.service.ConstructionContentEntityService;
import com.gg.grp.construction.service.ConstructionHtmxEntityService;
import com.gg.grp.construction.service.ConstructionMlEntityService;
import com.gg.grp.construction.mapper.ConstructionMlEntityMapper;
import com.gg.grp.construction.service.ConstructionPlanEntityService;
import com.gg.grp.construction.vo.ConstructionContentVO;
import com.gg.grp.construction.vo.ConstructionHtmxVO;
import com.gg.grp.construction.vo.ConstructionMlVO;
import com.gg.grp.construction.vo.ConstructionPlanVO;
import com.gg.grp.contract.dto.ContractProjectGlmxDTO;
import com.gg.grp.contract.service.ContractProjectGlmxEntityService;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.gg.grp.subscribe.dto.SgglMlDTO;
import com.gg.grp.subscribe.model.SgglMlEntity;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.annotation.Id;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【CONSTRUCTION_PROJECT_ML(项目建设目录表)】的数据库操作Service实现
* @createDate 2025-12-16 09:26:36
*/
@Service("constructionMlEntityServiceImpl")
public class ConstructionMlEntityServiceImpl extends ServiceImpl<ConstructionMlEntityMapper, ConstructionMlEntity>
    implements ConstructionMlEntityService, ProjectUpdateAudit, ProjectLifeService, CheckBillMet {

    @Autowired
    private ConstructionMlEDMapStruct constructionMlEDMapStruct;
    @Autowired
    private ConstructionMlDVMapStruct constructionMlDVMapStruct;
    @Autowired
    private CommonAuditMapper commonAuditMapper;
    @Autowired
    private ConstructionContentEntityService constructionContentEntityService;
    @Autowired
    private ConstructionPlanEntityService constructionPlanEntityService;
    @Autowired
    private ConstructionContentDVMapStruct constructionContentDVMapStruct;
    @Autowired
    private ConstructionPlanDVMapStruct constructionPlanDVMapStruct;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private ContractProjectGlmxEntityService contractProjectGlmxEntityService;
    @Autowired
    private ConstructionHtmxEntityService constructionHtmxEntityService;
    @Autowired
    private ConstructionHtmxDVMapStruct constructionHtmxDVMapStruct;

    @Override
    public PageInfo<ConstructionMlVO> queryDjsList(SubscribeQryParam dto) {
        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
        List<ConstructionMlVO> page = baseMapper.queryDjsList1(dto, LoginInfo.getCurrCorpCode(), LoginInfo.getCurEmployeeCode());
        
        page.forEach(item -> {
            if (StringUtils.isNotBlank(item.getDjbh())){
                List<ConstructionPlanDTO> constructionPlanDTOS = constructionPlanEntityService.findByDjbh(item.getDjbh());
                constructionPlanDTOS.sort((a, b) -> b.getCreateTime().compareTo(a.getCreateTime()));
                LocalDateTime createTime = constructionPlanDTOS.get(0).getCreateTime();
                LocalDateTime now = LocalDateTime.now();
                // 计算时间差，判断是否超过一个月
                long monthsBetween = java.time.temporal.ChronoUnit.MONTHS.between(createTime, now);
                if (monthsBetween > 1) {
                    item.setJszt("待补充");
                }else {
                    item.setJszt("已补充");
                }
                
            }else {
                item.setJszt("待补充");
            }
        });
        return new PageInfo<>(page);
    }

    @Override
    public PageInfo<AcceptanceAdvanceApplyMlVO> queryDjsHtList(SubscribeQryParam dto) {
        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
        List<AcceptanceAdvanceApplyMlVO> page = baseMapper.queryDjsHtList(dto, LoginInfo.getCurrCorpCode());
        page.forEach(item -> {
            if ("1".equals(item.getJszt())){
                item.setJszt("已建设");
            }else if ("0".equals(item.getJszt())){
                item.setJszt("未建设");
            }
        });
        return new PageInfo<>(page);
    }

    @Override
    public List<String> findCgfabhByXmbh(String xmbh) {
        return baseMapper.findCgfabhByXmbh(xmbh, LoginInfo.getCurrCorpCode());
    }

    @Override
    public ConstructionMlDTO saveOne(ConstructionMlDTO constructionMlDTO, String djbh) {
        try {
            // 设置创建相关信息
            constructionMlDTO.setGsdm(LoginInfo.getCurrCorpCode());
            constructionMlDTO.setKjnd(LoginInfo.getCurrAccountantYear());
            constructionMlDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            constructionMlDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            constructionMlDTO.setCreateTime(LocalDateTime.now());
            constructionMlDTO.setDjbh(djbh);
            constructionMlDTO.setTbnd(LoginInfo.getCurrAccountantYear());
            constructionMlDTO.setTbrdm(LoginInfo.getCurrEmployeeCode());
            constructionMlDTO.setTbrmc(LoginInfo.getCurrEmployeeName());
            constructionMlDTO.setTbbmdm(LoginInfo.getCurrDeptCode());
            constructionMlDTO.setTbbmmc(LoginInfo.getCurrDeptName());
            constructionMlDTO.setShzt(BillCheckStatusEnum.SAVE.getStatus());
            constructionMlDTO.setFlowCode(DocumentStatus.CPD.getFlowCode());
            constructionMlDTO.setXmcgzjeJedx(AmountToChineseUtil.convert(constructionMlDTO.getXmcgzje()));
            constructionMlDTO.setXmzxysJedx(AmountToChineseUtil.convert(constructionMlDTO.getXmzxys()));
            constructionMlDTO.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            constructionMlDTO.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
            ConstructionMlEntity entity = constructionMlEDMapStruct.toEntity(constructionMlDTO);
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
    public ConstructionMlDTO updateOne(ConstructionMlDTO constructionMlDTO, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        constructionMlDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        constructionMlDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        constructionMlDTO.setUpdateTime(LocalDateTime.now());
        constructionMlDTO.setXmcgzjeJedx(AmountToChineseUtil.convert(constructionMlDTO.getXmcgzje()));
        constructionMlDTO.setXmzxysJedx(AmountToChineseUtil.convert(constructionMlDTO.getXmzxys()));
        ConstructionMlEntity entity = constructionMlEDMapStruct.toEntity(constructionMlDTO);

        LambdaUpdateWrapper<ConstructionMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(ConstructionMlEntity::getDjbh, djbh)
                .eq(ConstructionMlEntity::getGsdm, gsdm)
                .eq(ConstructionMlEntity::getDel, false)
                .eq(ConstructionMlEntity::getKjnd, kjnd);

        boolean updated = update(entity, ew);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public ConstructionMlDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<ConstructionMlEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ConstructionMlEntity::getDjbh, djbh)
                .eq(ConstructionMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ConstructionMlEntity::getDel, false);
        return constructionMlEDMapStruct.toDTO(getOne(ew));
    }

    @Override
    public void del(String djbh) {
        LambdaUpdateWrapper<ConstructionMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(ConstructionMlEntity::getDjbh, djbh)
                .eq(ConstructionMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ConstructionMlEntity::getDel, false)
                .set(ConstructionMlEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(ConstructionMlEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(ConstructionMlEntity::getUpdateTime, LocalDateTime.now())
                .set(ConstructionMlEntity::getDel, true)
                .set(ConstructionMlEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(ConstructionMlEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(ConstructionMlEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }

    @Override
    public String selectMaxDjbh() {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String busiDate = LoginInfo.getCurrBusiDate();
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,8);
        StringBuilder bef = new StringBuilder("CPD");
        LambdaQueryWrapper<ConstructionMlEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(ConstructionMlEntity::getGsdm, gsdm)
                .eq(ConstructionMlEntity::getKjnd, kjnd)
                .likeRight(ConstructionMlEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(ConstructionMlEntity::getDjbh);

        List<ConstructionMlEntity> list = list(ew);
        if(!list.isEmpty()){
            ConstructionMlEntity constructionMlEntity = list.get(0);
            maxBillCode = Integer.parseInt(constructionMlEntity.getDjbh().substring(constructionMlEntity.getDjbh().length()-3, constructionMlEntity.getDjbh().length()));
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
    public ConstructionMlDTO findByXmbh(String xmbh) {
        LambdaQueryWrapper<ConstructionMlEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ConstructionMlEntity::getXmbh, xmbh)
                .eq(ConstructionMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ConstructionMlEntity::getDel, false)
                .eq(ConstructionMlEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .orderByDesc(ConstructionMlEntity::getCreateTime);
        List<ConstructionMlEntity> list = list(ew);
        if(!list.isEmpty()){
            return constructionMlEDMapStruct.toDTO(list.get(0));
        }else {
            return null;
        }
    }

    @Override
    public ConstructionMlVO findBaseInfoByXmbh(String xmbh) {
        return baseMapper.findBaseInfoByXmbh(xmbh, LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear());
    }

    @Override
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        ConstructionMlDTO dto = Optional.ofNullable(findByDjbh(param.getBillNo())).orElseThrow(() -> new GlobalException("项目申报单不存在！"));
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
                    //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
                    BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.CPD,
                            BillEventType.COMMONCHECK,Long.valueOf(dto.getId())
                            , dto.getDjbh(),dto.getXmbh(), null,DocumentStatus.JSJD.getModeCode());
                    applicationEventPublisher.publishEvent(billCommonEvent);
                    break;
                case "审核":
//                    if (shzt == 4) {
                        //TODO 终审后修改金额 和附件
//                        PmsXmxxDTO xmxxDTO = pmsXmxxService.findByXmbh(entity.getXmbh());
//                        xmxxDTO.setLczt(5);
//                        pmsXmxxService.updateOne(xmxxDTO,entity.getXmbh());
//                    }
                    dto.setShrid(LoginInfo.getCurrEmployeeCode());
                    dto.setShrmc(LoginInfo.getCurrEmployeeName());
                    dto.setShrq(LocalDateTime.now());
                    break;
                default:
                    break;
            }
        }
        ConstructionMlEntity constructionMlEntity = constructionMlEDMapStruct.toEntity(dto);
        updateById(constructionMlEntity);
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
        return commonAuditMapper.validAuditNodeCommon("JSXMK.CONSTRUCTION_PROJECT_ML",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        ConstructionMlDTO constructionMlDTO1 = findByDjbh( moduleNO);
        ConstructionMlVO rfeturnConstructionMlVO = constructionMlDVMapStruct.toVO(constructionMlDTO1);

        List<ConstructionContentDTO> contentDTOS1 = constructionContentEntityService.findByDjbh(moduleNO);
        List<ConstructionContentVO> returnContentVOList = constructionContentDVMapStruct.toVO(contentDTOS1);

        List<ConstructionPlanDTO> planDTOS1 = constructionPlanEntityService.findByDjbh(moduleNO);
        List<ConstructionPlanVO> returnPlanVOList = constructionPlanDVMapStruct.toVO(planDTOS1);

        List<ConstructionHtmxDTO> htmxDTOS = constructionHtmxEntityService.findByDjbh(moduleNO);
        List<ConstructionHtmxVO> returnHtmxVOList = constructionHtmxDVMapStruct.toVO(htmxDTOS);

        ConstructionBillParam param = new ConstructionBillParam();
        param.setConstructionMlVO(rfeturnConstructionMlVO);
        param.setConstructionContentVOList(returnContentVOList);
        param.setConstructionPlanVOList(returnPlanVOList);
        param.setConstructionHtmxVOList(returnHtmxVOList);
        return param;
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return commonAuditMapper.findCheckBillTotal("JSXMK.CONSTRUCTION_PROJECT_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
//        return 0L;
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param) {
        return queryCheckBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
//        //TODO 合同暂时不需要审核 需要的时候直接打开注释即可
        return baseMapper.queryCheckBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        AtomicInteger xh = new AtomicInteger(1);
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
//                        List<ContractProjectGlmxDTO> contractProjectGlmxDTOS = contractProjectGlmxEntityService.findByDjbh(item.getBillNo());
//                        contractProjectGlmxDTOS.forEach(glmxDTO -> {
                            int increment = xh.getAndIncrement();
                            JSONObject json1 = new JSONObject();
                            json1.put("label", "项目编号");
                            json1.put("value",item.getXmbh());
                            JSONObject json2 = new JSONObject();
                            json2.put("label", "项目名称");
                            json2.put("value",item.getXmmc());
                            JSONObject json3 = new JSONObject();
                            json3.put("label","项目执行预算");
                            json3.put("value",item.getXmzxys());
                        JSONObject json4 = new JSONObject();
                        json4.put("label","项目采购总金额");
                        json4.put("value",item.getXmcgzje());
                            jsonArray.add(json1);
                            jsonArray.add(json2);
                            jsonArray.add(json3);
                            jsonArray.add(json4);
//                        });
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.CPD.getComment());
                        checkBillVO.setBillTypeId(BillnoType.CPD.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
//        return Collections.emptyList();
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return commonAuditMapper.findLogTotal("JSXMK.CONSTRUCTION_PROJECT_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                LoginInfo.getCurrEmployeeCode());
//        return 0L;
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param) {
        return queryCheckedBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param, Long rn, Long total) {
        //TODO 合同暂时不需要审核 需要的时候直接打开注释即可
        return baseMapper.queryCheckedBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        AtomicInteger xh = new AtomicInteger(1);
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        List<ContractProjectGlmxDTO> contractProjectGlmxDTOS = contractProjectGlmxEntityService.findByDjbh(item.getBillNo());
//                        contractProjectGlmxDTOS.forEach(glmxDTO -> {
                        int increment = xh.getAndIncrement();
                        JSONObject json1 = new JSONObject();
                        json1.put("label", "项目编号");
                        json1.put("value",item.getXmbh());
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "项目名称");
                        json2.put("value",item.getXmmc());
                        JSONObject json3 = new JSONObject();
                        json3.put("label","项目执行预算");
                        json3.put("value",item.getXmzxys());
                        JSONObject json4 = new JSONObject();
                        json4.put("label","项目采购总金额");
                        json4.put("value",item.getXmcgzje());
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
//                        });
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.CPD.getComment());
                        checkBillVO.setBillTypeId(BillnoType.CPD.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
//        return Collections.emptyList();
    }


    @Override
    public Long findMyApplicationsTotal(QueryCheckParam param) {
        return commonAuditMapper.findMyApplicationsTotal("JSXMK.CONSTRUCTION_PROJECT_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param) {
        return queryMyApplications(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param, Long rn, Long total) {
        return baseMapper.queryMyApplications(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(), LoginInfo.getCurrEmployeeName()).stream()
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
                        json3.put("label", "项目执行预算");
                        json3.put("value", item.getXmzxys() != null ? item.getXmzxys() : 0);
                        JSONObject json4 = new JSONObject();
                        json4.put("label", "项目采购总金额");
                        json4.put("value", item.getXmcgzje() != null ? item.getXmcgzje() : 0);
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.CPD.getComment());
                        checkBillVO.setBillTypeId(BillnoType.CPD.getBillType());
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




