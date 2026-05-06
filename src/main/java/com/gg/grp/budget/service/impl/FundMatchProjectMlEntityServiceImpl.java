package com.gg.grp.budget.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.enums.ProjectLcztEnums;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.budget.dto.FundMatchDetailsDTO;
import com.gg.grp.budget.dto.FundMatchProjectMlDTO;
import com.gg.grp.budget.dto.YssqMlDTO;
import com.gg.grp.budget.mapStruct.FundMatchDetailsDVMapStruct;
import com.gg.grp.budget.mapStruct.FundMatchProjectMlDVMapStruct;
import com.gg.grp.budget.mapStruct.FundMatchProjectMlEDMapStruct;
import com.gg.grp.budget.mapper.FundMatchProjectMlEntityMapper;
import com.gg.grp.budget.model.FundMatchProjectMlEntity;
import com.gg.grp.budget.model.YssqMlEntity;
import com.gg.grp.budget.param.BudgetQueryParam;
import com.gg.grp.budget.param.FundMatchBillParam;
import com.gg.grp.budget.service.FundMatchDetailsEntityService;
import com.gg.grp.budget.service.FundMatchProjectMlEntityService;
import com.gg.grp.budget.vo.FundMatchDetailsVO;
import com.gg.grp.budget.vo.FundMatchProjectMlVO;
import com.gg.grp.budget.vo.YssqMlVO;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.mapper.CommonAuditMapper;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.service.PmsXmxxEntityService;
import com.gg.grp.projectLife.Interface.ProjectLifeService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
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
 * @author: WangPeng
 * @createTime: 2026/03/27 14:29
 * @description:
 * @version: v1.0
 */
@Service("fundMatchProjectMlEntityServiceImpl")
@RequiredArgsConstructor
public class FundMatchProjectMlEntityServiceImpl extends ServiceImpl<FundMatchProjectMlEntityMapper, FundMatchProjectMlEntity> implements FundMatchProjectMlEntityService, ProjectLifeService, ProjectUpdateAudit, CheckBillMet {
    
    private final FundMatchProjectMlEDMapStruct fundMatchProjectMlEDMapStruct;
    private final CommonAuditMapper commonAuditMapper;
    private final FundMatchDetailsEntityService fundMatchDetailsEntityService;
    private final FundMatchProjectMlDVMapStruct fundMatchProjectMlDVMapStruct;
    private final FundMatchDetailsDVMapStruct fundMatchDetailsDVMapStruct;
    private final PmsXmxxEntityService pmsXmxxEntityService;

    @Override
    public int updateBatch(List<FundMatchProjectMlEntity> list) {
        return baseMapper.updateBatch(list);
    }
    
    @Override
    public int updateBatchSelective(List<FundMatchProjectMlEntity> list) {
        return baseMapper.updateBatchSelective(list);
    }
    
    @Override
    public int batchInsert(List<FundMatchProjectMlEntity> list) {
        return baseMapper.batchInsert(list);
    }

    @Override
    public FundMatchProjectMlDTO saveOne(FundMatchProjectMlDTO fundMatchProjectMlDTO, String djbh) {
        try {
            // 设置创建相关信息
            fundMatchProjectMlDTO.setGsdm(LoginInfo.getCurrCorpCode());
            fundMatchProjectMlDTO.setKjnd(LoginInfo.getCurrAccountantYear());
            fundMatchProjectMlDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            fundMatchProjectMlDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            fundMatchProjectMlDTO.setCreateTime(LocalDateTime.now());
            fundMatchProjectMlDTO.setDjbh(djbh);
            fundMatchProjectMlDTO.setShzt(1);
            fundMatchProjectMlDTO.setTbrdm(LoginInfo.getCurrEmployeeCode());
            fundMatchProjectMlDTO.setTbrmc(LoginInfo.getCurrEmployeeName());
            fundMatchProjectMlDTO.setTbbmdm(LoginInfo.getCurrDeptCode());
            fundMatchProjectMlDTO.setTbbmmc(LoginInfo.getCurrDeptName());
            fundMatchProjectMlDTO.setZjjhysJedx(AmountToChineseUtil.convert(fundMatchProjectMlDTO.getZjjhys()));
            fundMatchProjectMlDTO.setZjppjeJedx(AmountToChineseUtil.convert(fundMatchProjectMlDTO.getZjppje()));
            fundMatchProjectMlDTO.setFlowCode(DocumentStatus.FMP.getFlowCode());
            fundMatchProjectMlDTO.setCurrentShjd(0);
            fundMatchProjectMlDTO.setNextShjd(-9);
            fundMatchProjectMlDTO.setFlowCode(DocumentStatus.FMP.getFlowCode());
            fundMatchProjectMlDTO.setCurrentShjd(AuditStatusConstants.CURRENT_CHECK_NODE);
            fundMatchProjectMlDTO.setNextShjd(AuditStatusConstants.START_CHECK_NODE);
            FundMatchProjectMlEntity entity = fundMatchProjectMlEDMapStruct.toEntity(fundMatchProjectMlDTO);
            boolean saved = save(entity);
            if (saved){
                return findByDjbh(djbh);
            }else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存异常：" + e.getMessage());
        }
    }

    @Override
    public FundMatchProjectMlDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<FundMatchProjectMlEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(FundMatchProjectMlEntity::getDjbh, djbh)
                .eq(FundMatchProjectMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(FundMatchProjectMlEntity::getDel, false);
        FundMatchProjectMlEntity entity = getOne(ew);
        FundMatchProjectMlDTO dto = new FundMatchProjectMlDTO();
        if (entity != null) {
            dto = fundMatchProjectMlEDMapStruct.toDTO(entity);
            PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(entity.getXmbh());
            dto.setZxdm(xmxxDTO.getZxdm());
            dto.setZxmc(xmxxDTO.getZxmc());
            dto.setJscybmdm(xmxxDTO.getJscybmdm());
            dto.setJscybmmc(xmxxDTO.getJscybmmc());
            dto.setXmfzrPhone(xmxxDTO.getXmfzrPhone());
            dto.setXmxzdm(xmxxDTO.getXmxzdm());
            dto.setXmxzmc(xmxxDTO.getXmxzmc());
            dto.setSbsj(xmxxDTO.getSbsj());
            dto.setSbje(xmxxDTO.getSbje());
            dto.setSylxdm(xmxxDTO.getSylxdm());
            dto.setSylxmc(xmxxDTO.getSylxmc());
            dto.setSybmdm(xmxxDTO.getSybmdm());
            dto.setSybmmc(xmxxDTO.getSybmmc());
            dto.setNdxtglydm(xmxxDTO.getNdxtglydm());
            dto.setNdxtglymc(xmxxDTO.getNdxtglymc());
            dto.setIsNeedFwq(xmxxDTO.getIsNeedFwq());
            dto.setGlfwq(xmxxDTO.getGlfwq());
        }
        return dto;
    }

    @Override
    public FundMatchProjectMlDTO updateOne(FundMatchProjectMlDTO fundMatchProjectMlDTO, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();

        // 设置更新相关信息
        fundMatchProjectMlDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        fundMatchProjectMlDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        fundMatchProjectMlDTO.setUpdateTime(LocalDateTime.now());
        fundMatchProjectMlDTO.setZjjhysJedx(AmountToChineseUtil.convert(fundMatchProjectMlDTO.getZjjhys()));
        fundMatchProjectMlDTO.setZjppjeJedx(AmountToChineseUtil.convert(fundMatchProjectMlDTO.getZjppje()));
        FundMatchProjectMlEntity entity = fundMatchProjectMlEDMapStruct.toEntity(fundMatchProjectMlDTO);

        LambdaUpdateWrapper<FundMatchProjectMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(FundMatchProjectMlEntity::getDjbh, djbh)
                .eq(FundMatchProjectMlEntity::getGsdm, gsdm)
                .eq(FundMatchProjectMlEntity::getDel, false);

        boolean updated = update(entity, ew);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public void del(String djbh) {
        LambdaUpdateWrapper<FundMatchProjectMlEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(FundMatchProjectMlEntity::getDjbh, djbh)
                .eq(FundMatchProjectMlEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(FundMatchProjectMlEntity::getDel, false)
                .set(FundMatchProjectMlEntity::getDel, true)
                .set(FundMatchProjectMlEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(FundMatchProjectMlEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(FundMatchProjectMlEntity::getDelTime, LocalDateTime.now());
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
        StringBuilder bef = new StringBuilder("FMP");
        LambdaQueryWrapper<FundMatchProjectMlEntity> ew = new LambdaQueryWrapper<>();
        int maxBillCode = 0;
        ew.eq(FundMatchProjectMlEntity::getGsdm, gsdm)
                .eq(FundMatchProjectMlEntity::getKjnd, kjnd)
                .likeRight(FundMatchProjectMlEntity::getDjbh, bef.append(busiDate))
                .orderByDesc(FundMatchProjectMlEntity::getDjbh);

        List<FundMatchProjectMlEntity> list = list(ew);
        if(!list.isEmpty()){
            FundMatchProjectMlEntity entity = list.get(0);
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
    public PageInfo<FundMatchProjectMlVO> queryNeedFundMatchProject(BudgetQueryParam param) {
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();

        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<FundMatchProjectMlVO> list =baseMapper.queryNeedFundMatchProject(param,gsdm);
        list.forEach(item -> {
            item.setXmxz(StringTool.stringToList(item.getXmxzName()));
            item.setXmfzrdm(StringTool.stringToList(item.getFzrdm()));
            item.setXmfzrmc(StringTool.stringToList(item.getFzrmc()));
            if (StringTool.isNotEmpty(item.getDjbh())){
                item.setZjppState("已申请");
            }else {
                item.setZjppState("未申请");
            }
        });
        return new PageInfo<>(list);
    }

    @Override
    public void updateState(AuditParam param, String flowCode, Integer shzt, Integer currSHJD, Integer nextSHJD) {
        FundMatchProjectMlDTO dto  = Optional.ofNullable(findByDjbh(param.getBillNo())).orElseThrow(() -> new GlobalException("项目申报单不存在！"));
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
                        pmsXmxxEntityService.updateLcztByXmbhList(xmbh, ProjectLcztEnums.PRINCIPAL_OFFICE_MEETING.getCode());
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
        FundMatchProjectMlEntity entity = fundMatchProjectMlEDMapStruct.toEntity(dto);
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
    public Object getDetail(String projectId, Long moduleId, String moduleNO) {
        FundMatchProjectMlDTO dto = findByDjbh( moduleNO);
        if (dto != null) {
            PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(dto.getXmbh());
            dto.setZxdm(xmxxDTO.getZxdm());
            dto.setZxmc(xmxxDTO.getZxmc());
            dto.setJscybmdm(xmxxDTO.getJscybmdm());
            dto.setJscybmmc(xmxxDTO.getJscybmmc());
            dto.setXmfzrPhone(xmxxDTO.getXmfzrPhone());
            dto.setXmxzdm(xmxxDTO.getXmxzdm());
            dto.setXmxzmc(xmxxDTO.getXmxzmc());
            dto.setSbsj(xmxxDTO.getSbsj());
            dto.setSbje(xmxxDTO.getSbje());
            dto.setSylxdm(xmxxDTO.getSylxdm());
            dto.setSylxmc(xmxxDTO.getSylxmc());
            dto.setSybmdm(xmxxDTO.getSybmdm());
            dto.setSybmmc(xmxxDTO.getSybmmc());
            dto.setNdxtglydm(xmxxDTO.getNdxtglydm());
            dto.setNdxtglymc(xmxxDTO.getNdxtglymc());
            dto.setIsNeedFwq(xmxxDTO.getIsNeedFwq());
            dto.setGlfwq(xmxxDTO.getGlfwq());
        }
        FundMatchProjectMlVO returnFundMatchProjectMlVO = fundMatchProjectMlDVMapStruct.toVO(dto);

        List<FundMatchDetailsDTO> fundMatchDetailsDTOS = fundMatchDetailsEntityService.findByDjbh(moduleNO);
        List<FundMatchDetailsVO> returnFundMatchDetailsVOList = fundMatchDetailsDVMapStruct.toVO(fundMatchDetailsDTOS);

        FundMatchBillParam param = new FundMatchBillParam();
        param.setFundMatchProjectMlVO(returnFundMatchProjectMlVO);
        param.setFundMatchDetailsVOS(returnFundMatchDetailsVOList);

        return param;
    }

    @Override
    public boolean validAuditNode(String mlid, String jdshtj, String kjnd, String gsdm) {
        return commonAuditMapper.validAuditNodeCommon("JSXMK.FUND_MATCH_PROJECT_ML",
                mlid, jdshtj, kjnd, gsdm);
    }

    @Override
    public JSONObject findAuditorInfo(String mlid, String shtj, String kjnd, String gsdm) {
        return commonAuditMapper.findAuditorInfoCommon(mlid, shtj, kjnd, gsdm);
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return commonAuditMapper.findCheckBillTotal("JSXMK.FUND_MATCH_PROJECT_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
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
                        BeanUtils.copyProperties(item,checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put(AuditStatusConstants.LABEL_KEY, "项目编号");
                        json1.put(AuditStatusConstants.VALUE_KEY, item.getXmbh());
                        JSONObject json2 = new JSONObject();
                        json2.put(AuditStatusConstants.LABEL_KEY, "项目名称");
                        json2.put(AuditStatusConstants.VALUE_KEY, item.getBillName());
                        JSONObject json3 = new JSONObject();
                        json3.put(AuditStatusConstants.LABEL_KEY, "项目类型");
                        json3.put(AuditStatusConstants.VALUE_KEY,item.getXmlx() );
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
                        json8.put(AuditStatusConstants.LABEL_KEY, "资金匹配总金额");
                        json8.put(AuditStatusConstants.VALUE_KEY, item.getZjppje());
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        jsonArray.add(json6);
                        jsonArray.add(json7);
                        jsonArray.add(json8);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.FMP.getComment());
                        checkBillVO.setBillTypeId(BillnoType.FMP.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return commonAuditMapper.findLogTotal("JSXMK.FUND_MATCH_PROJECT_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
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
                        json1.put(AuditStatusConstants.LABEL_KEY, "项目编号");
                        json1.put(AuditStatusConstants.VALUE_KEY, item.getXmbh());
                        JSONObject json2 = new JSONObject();
                        json2.put(AuditStatusConstants.LABEL_KEY, "项目名称");
                        json2.put(AuditStatusConstants.VALUE_KEY, item.getBillName());
                        JSONObject json3 = new JSONObject();
                        json3.put(AuditStatusConstants.LABEL_KEY, "项目类型");
                        json3.put(AuditStatusConstants.VALUE_KEY,item.getXmlx() );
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
                        json8.put(AuditStatusConstants.LABEL_KEY, "资金匹配总金额");
                        json8.put(AuditStatusConstants.VALUE_KEY, item.getZjppje());
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        jsonArray.add(json6);
                        jsonArray.add(json7);
                        jsonArray.add(json8);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.FMP.getComment());
                        checkBillVO.setBillTypeId(BillnoType.FMP.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }
    @Override
    public Long findMyApplicationsTotal(QueryCheckParam param) {
        return commonAuditMapper.findMyApplicationsTotal("JSXMK.FUND_MATCH_PROJECT_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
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
                        json1.put(AuditStatusConstants.LABEL_KEY, "项目编号");
                        json1.put(AuditStatusConstants.VALUE_KEY, item.getXmbh());
                        JSONObject json2 = new JSONObject();
                        json2.put(AuditStatusConstants.LABEL_KEY, "项目名称");
                        json2.put(AuditStatusConstants.VALUE_KEY, item.getBillName());
                        JSONObject json3 = new JSONObject();
                        json3.put(AuditStatusConstants.LABEL_KEY, "项目类型");
                        json3.put(AuditStatusConstants.VALUE_KEY,item.getXmlx() );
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
                        json8.put(AuditStatusConstants.LABEL_KEY, "资金匹配总金额");
                        json8.put(AuditStatusConstants.VALUE_KEY, item.getZjppje());
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        jsonArray.add(json4);
                        jsonArray.add(json5);
                        jsonArray.add(json6);
                        jsonArray.add(json7);
                        jsonArray.add(json8);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.FMP.getComment());
                        checkBillVO.setBillTypeId(BillnoType.FMP.getBillType());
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
