package com.gg.grp.budget.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.gg.grp.acceptance.dto.AcceptanceProjectDTO;
import com.gg.grp.acceptance.dto.AcceptanceProjectMxxxDTO;
import com.gg.grp.acceptance.model.AcceptanceProjectEntity;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.budget.dto.YssqMlDTO;
import com.gg.grp.budget.dto.YssqZjysmxDTO;
import com.gg.grp.budget.mapStruct.YssqMlDVMapStruct;
import com.gg.grp.budget.mapStruct.YssqMlEDMapStruct;
import com.gg.grp.budget.mapStruct.YssqZjysmxDVMapStrcut;
import com.gg.grp.budget.mapStruct.YssqZjysmxEDMapStrcut;
import com.gg.grp.budget.model.HbgXmmlEntity;
import com.gg.grp.budget.param.BudgetQueryParam;
import com.gg.grp.budget.param.YssqBillParam;
import com.gg.grp.budget.service.YssqZjysmxEntityService;
import com.gg.grp.budget.vo.YssqMlVO;
import com.gg.grp.budget.vo.YssqZjysmxVO;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.mapper.CommonAuditMapper;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.event.model.BillOneToManyEvent;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.mapStruct.PmsXmxxEDMapStruct;
import com.gg.grp.project.model.PmsXmxxEntity;
import com.gg.grp.project.service.PmsXmxxEntityService;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.gg.grp.subscribe.vo.SgglMlVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.budget.model.YssqMlEntity;
import com.gg.grp.budget.mapper.YssqMlEntityMapper;
import com.gg.grp.budget.service.YssqMlEntityService;
/**
 * @author: WangPeng
 * @createTime: 2026/02/04 17:51
 * @description:
 * @version: v1.0
 */
@Service("yssqMlEntityServiceImpl")
@RequiredArgsConstructor
public class YssqMlEntityServiceImpl extends ServiceImpl<YssqMlEntityMapper, YssqMlEntity> implements YssqMlEntityService, ProjectLifeService, ProjectUpdateAudit, CheckBillMet {

    private final YssqMlEDMapStruct yssqMlEDMapStruct;
    private final CommonAuditMapper commonAuditMapper;
    private final YssqMlDVMapStruct yssqMlDVMapStruct;
    private final PmsXmxxEntityService pmsXmxxEntityService;
    private final YssqZjysmxEntityService yssqZjysmxEntityService;
    private final YssqZjysmxDVMapStrcut yssqZjysmxDVMapStrcut;

    private final ApplicationEventPublisher applicationEventPublisher;
    @Override
    public int updateBatch(List<YssqMlEntity> list) {
        return baseMapper.updateBatch(list);
    }
    @Override
    public int updateBatchSelective(List<YssqMlEntity> list) {
        return baseMapper.updateBatchSelective(list);
    }
    @Override
    public int batchInsert(List<YssqMlEntity> list) {
        return baseMapper.batchInsert(list);
    }

    @Override
    public YssqMlDTO saveOne(YssqMlDTO yssqMlDTO, String djbh) {
        try {
            // 设置创建相关信息
            yssqMlDTO.setGsdm(LoginInfo.getCurrCorpCode());
            yssqMlDTO.setKjnd(LoginInfo.getCurrAccountantYear());
            yssqMlDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            yssqMlDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            yssqMlDTO.setCreateTime(LocalDateTime.now());
            yssqMlDTO.setDjbh(djbh);
            yssqMlDTO.setShzt(1);
            yssqMlDTO.setYssqsj(LocalDateTime.now());
            yssqMlDTO.setTbrdm(LoginInfo.getCurrEmployeeCode());
            yssqMlDTO.setTbrmc(LoginInfo.getCurrEmployeeName());
            yssqMlDTO.setXmsbjeJedx(AmountToChineseUtil.convert(yssqMlDTO.getXmsbje()));
            yssqMlDTO.setYssqjeJedx(AmountToChineseUtil.convert(yssqMlDTO.getYssqje()));
            yssqMlDTO.setYspfjeJedx(AmountToChineseUtil.convert(yssqMlDTO.getYspfje()));
            yssqMlDTO.setFlowCode(DocumentStatus.BAB.getFlowCode());
            yssqMlDTO.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            yssqMlDTO.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
            YssqMlEntity entity = yssqMlEDMapStruct.toEntity(yssqMlDTO);
            boolean saved = save(entity);
            if ( saved){
                return findByDjbh(djbh);
            }else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存异常: " + e.getMessage());
        }
    }

    @Override
    public YssqMlDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<YssqMlEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(YssqMlEntity::getDjbh, djbh)
                .eq(YssqMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(YssqMlEntity::getDel, false);
        YssqMlEntity entity = getOne(ew);
        return entity != null ? yssqMlEDMapStruct.toDTO(entity) : null;
    }

    @Override
    public YssqMlDTO updateOne(YssqMlDTO yssqMlDTO, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();

        // 设置更新相关信息
        yssqMlDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        yssqMlDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        yssqMlDTO.setUpdateTime(LocalDateTime.now());
        yssqMlDTO.setXmsbjeJedx(AmountToChineseUtil.convert(yssqMlDTO.getXmsbje()));
        yssqMlDTO.setYssqjeJedx(AmountToChineseUtil.convert(yssqMlDTO.getYssqje()));
        yssqMlDTO.setYspfjeJedx(AmountToChineseUtil.convert(yssqMlDTO.getYspfje()));
        YssqMlEntity entity = yssqMlEDMapStruct.toEntity(yssqMlDTO);

        LambdaUpdateWrapper<YssqMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(YssqMlEntity::getDjbh, djbh)
                .eq(YssqMlEntity::getGsdm, gsdm)
                .eq(YssqMlEntity::getDel, false);

        boolean updated = update(entity, ew);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public void del(String djbh) {
        LambdaUpdateWrapper<YssqMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(YssqMlEntity::getDjbh, djbh)
                .eq(YssqMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(YssqMlEntity::getDel, false)
                .set(YssqMlEntity::getDel, true)
                .set(YssqMlEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(YssqMlEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(YssqMlEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }

    @Override
    public String getNewDjbh(String gsdm, String kjnd) {
        String busiDate = LoginInfo.getCurrBusiDate();
        busiDate = busiDate.replace("-", "");
        busiDate = busiDate.substring(0,8);
        StringBuilder bef = new StringBuilder("BAB");
        LambdaQueryWrapper<YssqMlEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(YssqMlEntity::getGsdm, gsdm)
                .eq(YssqMlEntity::getKjnd, kjnd)
                .likeRight(YssqMlEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(YssqMlEntity::getDjbh);

        List<YssqMlEntity> list = list(ew);
        if(!list.isEmpty()){
            YssqMlEntity entity = list.get(0);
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
    public PageInfo<YssqMlVO> finDyssqList(BudgetQueryParam param) {
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();

        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<YssqMlVO> list =baseMapper.finDyssqList(param,gsdm);
        list.forEach(item -> {
            item.setXmxzdm(StringTool.stringToList(item.getXmxzCode()));
            item.setXmxzmc(StringTool.stringToList(item.getXmxzName()));
            item.setXmfzrdm(StringTool.stringToList(item.getFzrdm()));
            item.setXmfzrmc(StringTool.stringToList(item.getFzrmc()));
            if (StringTool.isNotEmpty(item.getDjbh())){
                item.setYssqState("已申请");
            }else {
                item.setYssqState("未申请");
            }
        });
        return new PageInfo<>(list);
    }

    @Override
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        YssqMlDTO dto  = Optional.ofNullable(findByDjbh(param.getBillNo())).orElseThrow(() -> new GlobalException("项目申报单不存在！"));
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
                        //TODO 终审后修改项目的流程状态
                        String xmbh = dto.getXmbh();
                        pmsXmxxEntityService.updateLcztByXmbhList(xmbh, 5);
//                        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
//                        List<AcceptanceProjectMxxxDTO> acceptanceProjectMxxxDTOS = acceptanceProjectMxxxEntityService.findByDjbh(dto.getDjbh());
//                        List<String> xmbhList = acceptanceProjectMxxxDTOS.stream().map(AcceptanceProjectMxxxDTO::getXmbh).collect(Collectors.toList());
//                        BillOneToManyEvent billCommonEvent = new BillOneToManyEvent(this, DocumentStatus.PAB,
//                                BillEventType.COMMONCHECK,Long.valueOf(dto.getId())
//                                , dto.getDjbh(),xmbhList, null, DocumentStatus.YSJD.getModeCode());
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
        YssqMlEntity entity = yssqMlEDMapStruct.toEntity(dto);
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
        return commonAuditMapper.validAuditNodeCommon("JSXMK.YSSQ_ML",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {

        YssqMlDTO dto = findByDjbh(moduleNO);
        YssqMlVO yssqMlVO = yssqMlDVMapStruct.toVO(dto);

        List<YssqZjysmxDTO> zjysmxDTOS = yssqZjysmxEntityService.findByDjbh(moduleNO);
        List<YssqZjysmxVO> zjysmxVOList = yssqZjysmxDVMapStrcut.toVO(zjysmxDTOS);

        YssqBillParam param = new YssqBillParam();
        param.setBaseInfo(yssqMlVO);
        param.setZjysmxList(zjysmxVOList);

        return param;
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return commonAuditMapper.findCheckBillTotal("JSXMK.YSSQ_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param) {
        return queryCheckBill(param, 0L, 0L);
    }

//    @Override
//    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
//        return Collections.emptyList();
//    }
    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
        return baseMapper.queryCheckBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item,checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put(AuditStatusConstants.LABEL_KEY, "年度");
                        json1.put(AuditStatusConstants.VALUE_KEY, item.getYear());
                        JSONObject json2 = new JSONObject();
                        json2.put(AuditStatusConstants.LABEL_KEY, "类型");
                        json2.put(AuditStatusConstants.VALUE_KEY,item.getXmlx() );
                        JSONObject json3 = new JSONObject();
                        json3.put(AuditStatusConstants.LABEL_KEY, "项目名称");
                        json3.put(AuditStatusConstants.VALUE_KEY, item.getBillName());
                        JSONObject json4 = new JSONObject();
                        json4.put(AuditStatusConstants.LABEL_KEY, "申报部门");
                        json4.put(AuditStatusConstants.VALUE_KEY, item.getSbbmmc());
                        JSONObject json5 = new JSONObject();
                        json5.put(AuditStatusConstants.LABEL_KEY, "项目负责人");
                        json5.put(AuditStatusConstants.VALUE_KEY, item.getXmfzrmc());
                        JSONObject json6 = new JSONObject();
                        json6.put(AuditStatusConstants.LABEL_KEY, "项目性质");
                        json6.put(AuditStatusConstants.VALUE_KEY, item.getXmxz());
                        JSONObject json7 = new JSONObject();
                        json7.put(AuditStatusConstants.LABEL_KEY, "项目申报金额");
                        json7.put(AuditStatusConstants.VALUE_KEY, item.getMoney());
                        JSONObject json8 = new JSONObject();
                        json8.put(AuditStatusConstants.LABEL_KEY, "项目预算金额");
                        json8.put(AuditStatusConstants.VALUE_KEY, item.getYssqje());
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        jsonArray.add(json6);
                        jsonArray.add(json7);
                        jsonArray.add(json8);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.PMS.getComment());
                        checkBillVO.setBillTypeId(BillnoType.PMS.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return commonAuditMapper.findLogTotal("JSXMK.YSSQ_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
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
                        BeanUtils.copyProperties(item,checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put(AuditStatusConstants.LABEL_KEY, "年度");
                        json1.put(AuditStatusConstants.VALUE_KEY, item.getYear());
                        JSONObject json2 = new JSONObject();
                        json2.put(AuditStatusConstants.LABEL_KEY, "类型");
                        json2.put(AuditStatusConstants.VALUE_KEY,item.getXmlx() );
                        JSONObject json3 = new JSONObject();
                        json3.put(AuditStatusConstants.LABEL_KEY, "项目名称");
                        json3.put(AuditStatusConstants.VALUE_KEY, item.getBillName());
                        JSONObject json4 = new JSONObject();
                        json4.put(AuditStatusConstants.LABEL_KEY, "申报部门");
                        json4.put(AuditStatusConstants.VALUE_KEY, item.getSbbmmc());
                        JSONObject json5 = new JSONObject();
                        json5.put(AuditStatusConstants.LABEL_KEY, "项目负责人");
                        json5.put(AuditStatusConstants.VALUE_KEY, item.getXmfzrmc());
                        JSONObject json6 = new JSONObject();
                        json6.put(AuditStatusConstants.LABEL_KEY, "项目性质");
                        json6.put(AuditStatusConstants.VALUE_KEY, item.getXmxz());
                        JSONObject json7 = new JSONObject();
                        json7.put(AuditStatusConstants.LABEL_KEY, "项目申报金额");
                        json7.put(AuditStatusConstants.VALUE_KEY, item.getMoney());
                        JSONObject json8 = new JSONObject();
                        json8.put(AuditStatusConstants.LABEL_KEY, "项目预算金额");
                        json8.put(AuditStatusConstants.VALUE_KEY, item.getYssqje());
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        jsonArray.add(json6);
                        jsonArray.add(json7);
                        jsonArray.add(json8);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.PMS.getComment());
                        checkBillVO.setBillTypeId(BillnoType.PMS.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findMyApplicationsTotal(QueryCheckParam param) {
        return commonAuditMapper.findMyApplicationsTotal("JSXMK.YSSQ_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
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
                        BeanUtils.copyProperties(item,checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put(AuditStatusConstants.LABEL_KEY, "年度");
                        json1.put(AuditStatusConstants.VALUE_KEY, item.getYear());
                        JSONObject json2 = new JSONObject();
                        json2.put(AuditStatusConstants.LABEL_KEY, "类型");
                        json2.put(AuditStatusConstants.VALUE_KEY,item.getXmlx() );
                        JSONObject json3 = new JSONObject();
                        json3.put(AuditStatusConstants.LABEL_KEY, "项目名称");
                        json3.put(AuditStatusConstants.VALUE_KEY, item.getBillName());
                        JSONObject json4 = new JSONObject();
                        json4.put(AuditStatusConstants.LABEL_KEY, "申报部门");
                        json4.put(AuditStatusConstants.VALUE_KEY, item.getSbbmmc());
                        JSONObject json5 = new JSONObject();
                        json5.put(AuditStatusConstants.LABEL_KEY, "项目负责人");
                        json5.put(AuditStatusConstants.VALUE_KEY, item.getXmfzrmc());
                        JSONObject json6 = new JSONObject();
                        json6.put(AuditStatusConstants.LABEL_KEY, "项目性质");
                        json6.put(AuditStatusConstants.VALUE_KEY, item.getXmxz());
                        JSONObject json7 = new JSONObject();
                        json7.put(AuditStatusConstants.LABEL_KEY, "项目申报金额");
                        json7.put(AuditStatusConstants.VALUE_KEY, item.getMoney());
                        JSONObject json8 = new JSONObject();
                        json8.put(AuditStatusConstants.LABEL_KEY, "项目预算金额");
                        json8.put(AuditStatusConstants.VALUE_KEY, item.getYssqje());
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        jsonArray.add(json6);
                        jsonArray.add(json7);
                        jsonArray.add(json8);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.PMS.getComment());
                        checkBillVO.setBillTypeId(BillnoType.PMS.getBillType());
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
