package com.gg.grp.project.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.check.model.PubWorkFlowEntity;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.service.PubWorkFlowEntityService;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.project.dto.PmsXmbgsqdDTO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.mapStruct.PmsXmxxEDMapStruct;
import com.gg.grp.project.mapper.PmsXmxxEntityMapper;
import com.gg.grp.project.model.PmsXmxxEntity;
import com.gg.grp.project.param.ProjectQueryParams;
import com.gg.grp.project.service.PmsXmbgsqdEntityService;
import com.gg.grp.project.service.ProjectQryService;
import com.gg.grp.project.vo.ProjectProgressVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 17:26
 * @description:
 * @version: v1.0
 */
@Transactional
@Service("ProjectQryServiceImpl")
public class ProjectQryServiceImpl implements ProjectQryService, CheckBillMet {

    @Autowired
    private PmsXmxxEntityMapper pmsXmxxMapper;
    @Autowired
    private PmsXmxxEDMapStruct pmsXmxxMapStruct;
    @Autowired
    private PubWorkFlowEntityService pubworkflowEntityService;
    @Autowired
    private PmsXmbgsqdEntityService pmsXmbgsqdEntityService;

    private void buildCommonQueryParams(Map<String, Object> params, ProjectQueryParams queryParams) {
        // 通用参数处理逻辑
        if (queryParams.getStartTime() != null && queryParams.getEndTime() != null) {
            params.put("startTime", queryParams.getStartTime());
            params.put("endTime", queryParams.getEndTime());
        }
        // 项目编号
        if(StringUtils.isNotEmpty(queryParams.getXmbh())){
            params.put("xmbh", queryParams.getXmbh());
        }
        //申报部门
        if(StringUtils.isNotEmpty(queryParams.getSbbm())){
            params.put("sbbm", queryParams.getSbbm());
        }
        //项目名称
        if(StringUtils.isNotEmpty(queryParams.getXmmc())){
            params.put("xmmc", StringTool.getFHString(queryParams.getXmmc()));
        }
        //项目负责人
        if(StringUtils.isNotEmpty(queryParams.getXmfzr())){
            params.put("xmfzr",StringTool.getFHString(queryParams.getXmfzr()));
        }
        //审核状态
        if(StringUtils.isNotEmpty(queryParams.getZt())){
            params.put("shzt",queryParams.getZt());
        }
        //专项名称
        if(StringUtils.isNotEmpty(queryParams.getZxmc())){
            params.put("zxmc",queryParams.getZxmc());
        }
        //专项类型
        if(StringUtils.isNotEmpty(queryParams.getZxlx())){
            params.put("zxlx",queryParams.getZxlx());
        }
        //项目性质
        if(StringUtils.isNotEmpty(queryParams.getXmxz())){
            params.put("xmxz",queryParams.getXmxz());
        }
        //年度
        if(StringUtils.isNotEmpty(queryParams.getKjnd())){
            params.put("sbnd",queryParams.getKjnd());
        }
        //流程状态
        if(StringUtils.isNotEmpty(queryParams.getLczt())){
            params.put("lczt",queryParams.getLczt());
        }
        if (StringUtils.isNotEmpty(queryParams.getCondition())){
            params.put("condition",queryParams.getCondition());
        }

    }
    private PageInfo<PmsXmxxDTO> executePagedQuery(Map<String, Object> params, ProjectQueryParams queryParams) {
        PageHelper.startPage(queryParams.getPageNum(), queryParams.getPageSize());
        List<PmsXmxxEntity> entities = pmsXmxxMapper.queryProjectList(params);
        PageInfo pageInfo = new PageInfo<>(entities);
        pageInfo.setList(pmsXmxxMapStruct.toDTO(entities));
        return pageInfo;
    }
    @Override
    public PageInfo<PmsXmxxDTO> queryProjectList(ProjectQueryParams queryParams) {
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", LoginInfo.getCurrCorpCode());
        params.put("sbrdm", LoginInfo.getCurrEmployeeCode());
        buildCommonQueryParams(params, queryParams);
        PageInfo<PmsXmxxDTO> pmsXmxxDTOPageInfo = executePagedQuery(params, queryParams);
        if (pmsXmxxDTOPageInfo.getList().size() > 0) {
            List<PmsXmxxDTO> list = pmsXmxxDTOPageInfo.getList();
            list.forEach(dto -> {
                if (dto.getShzt() == 4){
                    List<PmsXmbgsqdDTO> xmbgsqdDTOSmlist = pmsXmbgsqdEntityService.findByXmbh(dto.getXmbh());
                    if (xmbgsqdDTOSmlist.size() > 0) {
                        PmsXmbgsqdDTO pmsXmbgsqdDTO = xmbgsqdDTOSmlist.get(0);
                        dto.setXxmfxrmc(pmsXmbgsqdDTO.getXXmfzrmc());
                        dto.setXxmfzrdm(pmsXmbgsqdDTO.getXXmfzrdm());
                        dto.setXxmys(pmsXmbgsqdDTO.getXXmys());
                        dto.setDjbh(pmsXmbgsqdDTO.getDjbh());
                    }
                }
            });
        }
        return pmsXmxxDTOPageInfo;
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryProjectSummaryList(ProjectQueryParams queryParams) {
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", LoginInfo.getCurrCorpCode());
        buildCommonQueryParams(params, queryParams);
        return executePagedQuery(params, queryParams);
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryProjectSummaryListShow(ProjectQueryParams queryParams) throws RuntimeException {
        return null;
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryProjectDeptSummaryList(ProjectQueryParams queryParams) {
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", LoginInfo.getCurrCorpCode());
        params.put("sbbm",LoginInfo.getCurrDeptCode());
        buildCommonQueryParams(params, queryParams);
        return executePagedQuery(params, queryParams);
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryProjectCheckList(ProjectQueryParams queryParams) {
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", LoginInfo.getCurrCorpCode());
        params.put("proposer", LoginInfo.getCurrEmployeeCode());
        params.put("zyxm", LoginInfo.getCurrEmployeeName());
        buildCommonQueryParams(params, queryParams);
        PageHelper.startPage(queryParams.getPageNum(), queryParams.getPageSize());
        List<PmsXmxxEntity> entities = pmsXmxxMapper.queryProjectCheckList(params);
        PageInfo pageInfo = new PageInfo<>(entities);
        pageInfo.setList(pmsXmxxMapStruct.toDTO(entities));
        return pageInfo;
    }
    @Override
    public PageInfo<PmsXmxxDTO> queryProjectCheckedList(ProjectQueryParams queryParams) {
        PubWorkFlowEntity pubworkflow = pubworkflowEntityService.findByCon(BillnoType.PMS.getModCode(), BillnoType.PMS.getCode());
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", LoginInfo.getCurrCorpCode());
        params.put("kjnd", LoginInfo.getCurrAccountantYear());
        params.put("auditorId", LoginInfo.getCurrEmployeeCode());
        params.put("flowCode", pubworkflow.getFlowCode());
        params.put("modeName", "PMS");
        buildCommonQueryParams(params, queryParams);
        PageHelper.startPage(queryParams.getPageNum(), queryParams.getPageSize());
        List<PmsXmxxEntity> entities = pmsXmxxMapper.queryProjectCheckedList(params);
        PageInfo pageInfo = new PageInfo<>(entities);
        pageInfo.setList(pmsXmxxMapStruct.toDTO(entities));
        return pageInfo;
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryCheckLogList(ProjectQueryParams queryParams) {
        PubWorkFlowEntity pubworkflow = pubworkflowEntityService.findByCon(BillnoType.PMS.getModCode(), BillnoType.PMS.getCode());
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", LoginInfo.getCurrCorpCode());
        params.put("flowCode", pubworkflow.getFlowCode());
        params.put("modeName", "PMS");
        buildCommonQueryParams(params, queryParams);
        PageHelper.startPage(queryParams.getPageNum(), queryParams.getPageSize());
        List<PmsXmxxEntity> entities = pmsXmxxMapper.queryCheckLogList(params);
        PageInfo pageInfo = new PageInfo<>(entities);
        pageInfo.setList(pmsXmxxMapStruct.toDTO(entities));
        return pageInfo;

    }

    @Override
    public PageInfo<ProjectProgressVO> queryProjectProgress(ProjectQueryParams params) {
        // 当exportBs为空或等于"当前页"时都需要分页
        if (StringUtils.isEmpty(params.getExportBs()) || "当前页".equals(params.getExportBs())) {
            PageHelper.startPage(params.getPageNum(), params.getPageSize());
        }
        List<ProjectProgressVO> list =pmsXmxxMapper.queryProjectProgress( params, LoginInfo.getCurrCorpCode(), params.getKjnd());
        return new PageInfo<>(list);
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return pmsXmxxMapper.findCheckBillTotal(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param) {
        return queryCheckBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
        List<?> items = pmsXmxxMapper.queryCheckBill(
            LoginInfo.getCurrCorpCode(),
            LoginInfo.getCurrAccountantYear(),
            param, rn, total,
            LoginInfo.getCurrEmployeeCode(),
            LoginInfo.getCurrEmployeeName()
        );
        return convertToCheckBillVOList(items);
    }

//    @Override
//    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
//        return pmsXmxxMapper.queryCheckBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
//                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
//                .map(item -> {
//                    if (item != null) {
//                        JSONArray jsonArray = new JSONArray();
//                        CheckBillVO checkBillVO = new CheckBillVO();
//                        BeanUtils.copyProperties(item,checkBillVO);
//                        JSONObject json1 = new JSONObject();
//                        json1.put(AuditStatusConstants.LABEL_KEY, "年度");
//                        json1.put(AuditStatusConstants.VALUE_KEY, item.getYear());
//                        JSONObject json2 = new JSONObject();
//                        json2.put(AuditStatusConstants.LABEL_KEY, "类型");
//                        json2.put(AuditStatusConstants.VALUE_KEY,item.getXmlx() );
//                        JSONObject json3 = new JSONObject();
//                        json3.put(AuditStatusConstants.LABEL_KEY, "项目名称");
//                        json3.put(AuditStatusConstants.VALUE_KEY, item.getBillName());
//                        JSONObject json4 = new JSONObject();
//                        json4.put(AuditStatusConstants.LABEL_KEY, "申报部门");
//                        json4.put(AuditStatusConstants.VALUE_KEY, item.getSbbmmc());
//                        JSONObject json5 = new JSONObject();
//                        json5.put(AuditStatusConstants.LABEL_KEY, "项目负责人");
//                        json5.put(AuditStatusConstants.VALUE_KEY, item.getXmfzrmc());
//                        JSONObject json6 = new JSONObject();
//                        json6.put(AuditStatusConstants.LABEL_KEY, "项目性质");
//                        json6.put(AuditStatusConstants.VALUE_KEY, item.getXmxz());
//                        JSONObject json7 = new JSONObject();
//                        json7.put(AuditStatusConstants.LABEL_KEY, "项目计划预算");
//                        json7.put(AuditStatusConstants.VALUE_KEY, item.getMoney());
//                        jsonArray.add(json1);
//                        jsonArray.add(json2);
//                        jsonArray.add(json3);
//                        jsonArray.add(json4);
//                        jsonArray.add(json5);
//                        jsonArray.add(json6);
//                        jsonArray.add(json7);
//                        checkBillVO.setZhaiYaoList(jsonArray);
//                        checkBillVO.setBillType(BillnoType.PMS.getComment());
//                        checkBillVO.setBillTypeId(BillnoType.PMS.getBillType());
//                        return checkBillVO;
//                    }
//                    return null;
//                }).collect(Collectors.toList());
//    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return pmsXmxxMapper.findLogTotal(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                LoginInfo.getCurrEmployeeCode());
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param) {
        return queryCheckedBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param, Long rn, Long total) {
        List<?> items = pmsXmxxMapper.queryCheckedBill(
            LoginInfo.getCurrCorpCode(),
            LoginInfo.getCurrAccountantYear(),
            param, rn, total,
            LoginInfo.getCurrEmployeeCode(),
            LoginInfo.getCurrEmployeeName()
        );
        return convertToCheckBillVOList(items);
    }
//    @Override
//    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param, Long rn, Long total) {
//        return pmsXmxxMapper.queryCheckedBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
//                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
//                .map(item -> {
//                    if (item != null) {
//                        JSONArray jsonArray = new JSONArray();
//                        CheckBillVO checkBillVO = new CheckBillVO();
//                        BeanUtils.copyProperties(item,checkBillVO);
//                        JSONObject json1 = new JSONObject();
//                        json1.put(AuditStatusConstants.LABEL_KEY, "年度");
//                        json1.put(AuditStatusConstants.VALUE_KEY, item.getYear());
//                        JSONObject json2 = new JSONObject();
//                        json2.put(AuditStatusConstants.LABEL_KEY, "类型");
//                        json2.put(AuditStatusConstants.VALUE_KEY,item.getXmlx() );
//                        JSONObject json3 = new JSONObject();
//                        json3.put(AuditStatusConstants.LABEL_KEY, "项目名称");
//                        json3.put(AuditStatusConstants.VALUE_KEY, item.getBillName());
//                        JSONObject json4 = new JSONObject();
//                        json4.put(AuditStatusConstants.LABEL_KEY, "申报部门");
//                        json4.put(AuditStatusConstants.VALUE_KEY, item.getSbbmmc());
//                        JSONObject json5 = new JSONObject();
//                        json5.put(AuditStatusConstants.LABEL_KEY, "项目负责人");
//                        json5.put(AuditStatusConstants.VALUE_KEY, item.getXmfzrmc());
//                        JSONObject json6 = new JSONObject();
//                        json6.put(AuditStatusConstants.LABEL_KEY, "项目性质");
//                        json6.put(AuditStatusConstants.VALUE_KEY, item.getXmxz());
//                        JSONObject json7 = new JSONObject();
//                        json7.put(AuditStatusConstants.LABEL_KEY, "项目计划预算");
//                        json7.put(AuditStatusConstants.VALUE_KEY, item.getMoney());
//                        jsonArray.add(json1);
//                        jsonArray.add(json2);
//                        jsonArray.add(json3);
//                        jsonArray.add(json4);
//                        jsonArray.add(json5);
//                        jsonArray.add(json6);
//                        jsonArray.add(json7);
//                        checkBillVO.setZhaiYaoList(jsonArray);
//                        checkBillVO.setBillType(BillnoType.PMS.getComment());
//                        checkBillVO.setBillTypeId(BillnoType.PMS.getBillType());
//                        return checkBillVO;
//                    }
//                    return null;
//                }).collect(Collectors.toList());
//    }


    @Override
    public Long findMyApplicationsTotal(QueryCheckParam param) {
        return pmsXmxxMapper.findMyApplicationsTotal(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param) {
        return queryMyApplications(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param, Long rn, Long total) {
        List<?> items = pmsXmxxMapper.queryMyApplications(
            LoginInfo.getCurrCorpCode(),
            LoginInfo.getCurrAccountantYear(),
            param, rn, total,
            LoginInfo.getCurrEmployeeCode(),
            LoginInfo.getCurrEmployeeName()
        );
        return convertToCheckBillVOList(items);
    }

//    @Override
//    public List<CheckBillVO> queryMyApplications(QueryCheckParam param, Long rn, Long total) {
//        return pmsXmxxMapper.queryMyApplications(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
//                rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
//                .map(item -> {
//                    if (item != null) {
//                        JSONArray jsonArray = new JSONArray();
//                        CheckBillVO checkBillVO = new CheckBillVO();
//                        BeanUtils.copyProperties(item,checkBillVO);
//                        JSONObject json1 = new JSONObject();
//                        json1.put(AuditStatusConstants.LABEL_KEY, "年度");
//                        json1.put(AuditStatusConstants.VALUE_KEY, item.getYear());
//                        JSONObject json2 = new JSONObject();
//                        json2.put(AuditStatusConstants.LABEL_KEY, "类型");
//                        json2.put(AuditStatusConstants.VALUE_KEY,item.getXmlx() );
//                        JSONObject json3 = new JSONObject();
//                        json3.put(AuditStatusConstants.LABEL_KEY, "项目名称");
//                        json3.put(AuditStatusConstants.VALUE_KEY, item.getBillName());
//                        JSONObject json4 = new JSONObject();
//                        json4.put(AuditStatusConstants.LABEL_KEY, "申报部门");
//                        json4.put(AuditStatusConstants.VALUE_KEY, item.getSbbmmc());
//                        JSONObject json5 = new JSONObject();
//                        json5.put(AuditStatusConstants.LABEL_KEY, "项目负责人");
//                        json5.put(AuditStatusConstants.VALUE_KEY, item.getXmfzrmc());
//                        JSONObject json6 = new JSONObject();
//                        json6.put(AuditStatusConstants.LABEL_KEY, "项目性质");
//                        json6.put(AuditStatusConstants.VALUE_KEY, item.getXmxz());
//                        JSONObject json7 = new JSONObject();
//                        json7.put(AuditStatusConstants.LABEL_KEY, "项目计划预算");
//                        json7.put(AuditStatusConstants.VALUE_KEY, item.getMoney());
//                        jsonArray.add(json1);
//                        jsonArray.add(json2);
//                        jsonArray.add(json3);
//                        jsonArray.add(json4);
//                        jsonArray.add(json5);
//                        jsonArray.add(json6);
//                        jsonArray.add(json7);
//                        checkBillVO.setZhaiYaoList(jsonArray);
//                        checkBillVO.setBillType(BillnoType.PMS.getComment());
//                        checkBillVO.setBillTypeId(BillnoType.PMS.getBillType());
//                        return checkBillVO;
//                    }
//                    return null;
//                }).collect(Collectors.toList());
//    }

    @Override
    public Long findMyPendingTasksTotal(QueryCheckParam param) {
        param.setStatus(BillCheckStatusEnum.SAVE.getStatus());
        return findMyApplicationsTotal(param);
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

    /**
     * 通用的CheckBillVO转换方法
     * @param items 项目数据列表
     * @return CheckBillVO列表
     */
    private List<CheckBillVO> convertToCheckBillVOList(List<?> items) {
        if (items == null || items.isEmpty()) {
            return Collections.emptyList();
        }

        return items.stream()
                .filter(item -> item != null)
                .map(item -> {
                    JSONArray jsonArray = new JSONArray();
                    CheckBillVO checkBillVO = new CheckBillVO();
                    BeanUtils.copyProperties(item, checkBillVO);

                    // 添加摘要信息
                    addSummaryItem(jsonArray, "年度", getPropertyValue(item, "year"));
                    addSummaryItem(jsonArray, "类型", getPropertyValue(item, "xmlx"));
                    addSummaryItem(jsonArray, "项目名称", getPropertyValue(item, "billName"));
                    addSummaryItem(jsonArray, "申报部门", getPropertyValue(item, "sbbmmc"));
                    addSummaryItem(jsonArray, "项目负责人", getPropertyValue(item, "xmfzrmc"));
                    addSummaryItem(jsonArray, "项目性质", getPropertyValue(item, "xmxz"));
                    addSummaryItem(jsonArray, "项目计划预算", getPropertyValue(item, "money"));

                    checkBillVO.setZhaiYaoList(jsonArray);
                    checkBillVO.setBillType(BillnoType.PMS.getComment());
                    checkBillVO.setBillTypeId(BillnoType.PMS.getBillType());

                    return checkBillVO;
                })
                .collect(Collectors.toList());
    }

    /**
     * 添加单个摘要项
     */
    private void addSummaryItem(JSONArray jsonArray, String label, Object value) {
        JSONObject json = new JSONObject();
        json.put(AuditStatusConstants.LABEL_KEY, label);
        json.put(AuditStatusConstants.VALUE_KEY, value);
        jsonArray.add(json);
    }
    /**
     * 通过反射获取对象属性值
     */
    private Object getPropertyValue(Object obj, String propertyName) {
        try {
            java.lang.reflect.Method method = obj.getClass().getMethod("get" +
                Character.toUpperCase(propertyName.charAt(0)) + propertyName.substring(1));
            return method.invoke(obj);
        } catch (Exception e) {
            return "";
        }
    }

}
