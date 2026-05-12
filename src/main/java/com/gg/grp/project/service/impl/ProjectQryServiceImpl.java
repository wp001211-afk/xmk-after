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
import com.gg.grp.project.param.ProjectPanoramaStatisticsQueryParams;
import com.gg.grp.project.param.ProjectQueryParams;
import com.gg.grp.project.service.PmsXmbgsqdEntityService;
import com.gg.grp.project.service.ProjectQryService;
import com.gg.grp.project.vo.ProjectPanoramaStatisticsResultVO;
import com.gg.grp.project.vo.ProjectPanoramaStatisticsVO;
import com.gg.grp.project.vo.ProjectProgressVO;
import com.gg.grp.project.vo.ProjectStatisticsChartItemVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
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
    public ProjectPanoramaStatisticsResultVO queryProjectPanoramaStatistics(ProjectPanoramaStatisticsQueryParams params) {
        if (params == null) {
            params = new ProjectPanoramaStatisticsQueryParams();
        }
        normalizePanoramaStatisticsParams(params);

        String gsdm = LoginInfo.getCurrCorpCode();
        List<ProjectPanoramaStatisticsVO> allRows = pmsXmxxMapper.queryProjectPanoramaStatistics(params, gsdm);

        PageHelper.startPage(params.getPageNum(), params.getPageSize());
        List<ProjectPanoramaStatisticsVO> pageRows = pmsXmxxMapper.queryProjectPanoramaStatistics(params, gsdm);
        PageInfo<ProjectPanoramaStatisticsVO> pageInfo = new PageInfo<>(pageRows);

        ProjectPanoramaStatisticsResultVO result = new ProjectPanoramaStatisticsResultVO();
        result.setTotal(pageInfo.getTotal());
        result.setList(pageInfo.getList());
        ProjectPanoramaStatisticsVO summary = buildPanoramaSummary(allRows);
        result.setSummary(summary);
        result.setCharts(Boolean.TRUE.equals(params.getIncludeChart()) ? buildPanoramaCharts(summary, allRows) : Collections.emptyMap());
        return result;
    }

    private void normalizePanoramaStatisticsParams(ProjectPanoramaStatisticsQueryParams params) {
        if (params.getPageNum() == null || params.getPageNum() <= 0) {
            params.setPageNum(1);
        }
        if (params.getPageSize() == null || params.getPageSize() <= 0) {
            params.setPageSize(10);
        }
        if (StringUtils.isBlank(params.getYearType())) {
            params.setYearType("KJND");
        }
        if (!"SBND".equalsIgnoreCase(params.getYearType())) {
            params.setYearType("KJND");
        } else {
            params.setYearType("SBND");
        }
        if (params.getIncludeFund() == null) {
            params.setIncludeFund(true);
        }
        if (params.getIncludeChart() == null) {
            params.setIncludeChart(false);
        }
        if (params.getNearDueDays() == null || params.getNearDueDays() < 0) {
            params.setNearDueDays(30);
        }
    }

    private ProjectPanoramaStatisticsVO buildPanoramaSummary(List<ProjectPanoramaStatisticsVO> rows) {
        ProjectPanoramaStatisticsVO summary = new ProjectPanoramaStatisticsVO();
        summary.setSpecialProjectName("合计");
        summary.setProjectCount(0);
        summary.setApplyAmountTotal(BigDecimal.ZERO);
        summary.setPlanBudgetTotal(BigDecimal.ZERO);
        summary.setExecutionBudgetTotal(BigDecimal.ZERO);
        summary.setContractAmountTotal(BigDecimal.ZERO);
        summary.setPaidAmountTotal(BigDecimal.ZERO);
        summary.setBudgetBalance(BigDecimal.ZERO);
        summary.setSavedCount(0);
        summary.setSubmittedCount(0);
        summary.setAuditingCount(0);
        summary.setFinalApprovedCount(0);
        summary.setReturnedCount(0);
        summary.setTemporaryCount(0);
        summary.setDeclareStageCount(0);
        summary.setArgumentStageCount(0);
        summary.setPurchaseStageCount(0);
        summary.setContractStageCount(0);
        summary.setConstructionStageCount(0);
        summary.setAcceptanceStageCount(0);
        summary.setPaymentStageCount(0);
        summary.setArguedProjectCount(0);
        summary.setSignedProjectCount(0);
        summary.setConstructionStartedCount(0);
        summary.setCompletedProjectCount(0);
        summary.setPaidProjectCount(0);
        summary.setOverdueProjectCount(0);
        summary.setNearDueProjectCount(0);

        LocalDateTime firstApplyTime = null;
        LocalDateTime lastApplyTime = null;
        for (ProjectPanoramaStatisticsVO row : rows) {
            summary.setProjectCount(add(summary.getProjectCount(), row.getProjectCount()));
            summary.setApplyAmountTotal(add(summary.getApplyAmountTotal(), row.getApplyAmountTotal()));
            summary.setPlanBudgetTotal(add(summary.getPlanBudgetTotal(), row.getPlanBudgetTotal()));
            summary.setExecutionBudgetTotal(add(summary.getExecutionBudgetTotal(), row.getExecutionBudgetTotal()));
            summary.setContractAmountTotal(add(summary.getContractAmountTotal(), row.getContractAmountTotal()));
            summary.setPaidAmountTotal(add(summary.getPaidAmountTotal(), row.getPaidAmountTotal()));
            summary.setBudgetBalance(add(summary.getBudgetBalance(), row.getBudgetBalance()));
            summary.setSavedCount(add(summary.getSavedCount(), row.getSavedCount()));
            summary.setSubmittedCount(add(summary.getSubmittedCount(), row.getSubmittedCount()));
            summary.setAuditingCount(add(summary.getAuditingCount(), row.getAuditingCount()));
            summary.setFinalApprovedCount(add(summary.getFinalApprovedCount(), row.getFinalApprovedCount()));
            summary.setReturnedCount(add(summary.getReturnedCount(), row.getReturnedCount()));
            summary.setTemporaryCount(add(summary.getTemporaryCount(), row.getTemporaryCount()));
            summary.setDeclareStageCount(add(summary.getDeclareStageCount(), row.getDeclareStageCount()));
            summary.setArgumentStageCount(add(summary.getArgumentStageCount(), row.getArgumentStageCount()));
            summary.setPurchaseStageCount(add(summary.getPurchaseStageCount(), row.getPurchaseStageCount()));
            summary.setContractStageCount(add(summary.getContractStageCount(), row.getContractStageCount()));
            summary.setConstructionStageCount(add(summary.getConstructionStageCount(), row.getConstructionStageCount()));
            summary.setAcceptanceStageCount(add(summary.getAcceptanceStageCount(), row.getAcceptanceStageCount()));
            summary.setPaymentStageCount(add(summary.getPaymentStageCount(), row.getPaymentStageCount()));
            summary.setArguedProjectCount(add(summary.getArguedProjectCount(), row.getArguedProjectCount()));
            summary.setSignedProjectCount(add(summary.getSignedProjectCount(), row.getSignedProjectCount()));
            summary.setConstructionStartedCount(add(summary.getConstructionStartedCount(), row.getConstructionStartedCount()));
            summary.setCompletedProjectCount(add(summary.getCompletedProjectCount(), row.getCompletedProjectCount()));
            summary.setPaidProjectCount(add(summary.getPaidProjectCount(), row.getPaidProjectCount()));
            summary.setOverdueProjectCount(add(summary.getOverdueProjectCount(), row.getOverdueProjectCount()));
            summary.setNearDueProjectCount(add(summary.getNearDueProjectCount(), row.getNearDueProjectCount()));
            if (row.getFirstApplyTime() != null && (firstApplyTime == null || row.getFirstApplyTime().isBefore(firstApplyTime))) {
                firstApplyTime = row.getFirstApplyTime();
            }
            if (row.getLastApplyTime() != null && (lastApplyTime == null || row.getLastApplyTime().isAfter(lastApplyTime))) {
                lastApplyTime = row.getLastApplyTime();
            }
        }
        summary.setFirstApplyTime(firstApplyTime);
        summary.setLastApplyTime(lastApplyTime);
        fillPanoramaRates(summary);
        return summary;
    }

    private void fillPanoramaRates(ProjectPanoramaStatisticsVO item) {
        item.setBudgetExecutionRate(percent(item.getPaidAmountTotal(), item.getExecutionBudgetTotal()));
        item.setContractBudgetRate(percent(item.getContractAmountTotal(), item.getExecutionBudgetTotal()));
        item.setPaymentContractRate(percent(item.getPaidAmountTotal(), item.getContractAmountTotal()));
        item.setBudgetApprovalRate(percent(item.getExecutionBudgetTotal(), item.getPlanBudgetTotal()));
        item.setFinalApprovedRate(percent(item.getFinalApprovedCount(), item.getProjectCount()));
        item.setReturnedRate(percent(item.getReturnedCount(), item.getProjectCount()));
        item.setPaymentStageRate(percent(item.getPaymentStageCount(), item.getProjectCount()));
        item.setArgumentRate(percent(item.getArguedProjectCount(), item.getProjectCount()));
        item.setSigningRate(percent(item.getSignedProjectCount(), item.getProjectCount()));
        item.setConstructionStartedRate(percent(item.getConstructionStartedCount(), item.getProjectCount()));
        item.setCompletionRate(percent(item.getCompletedProjectCount(), item.getProjectCount()));
        item.setPaymentRate(percent(item.getPaidProjectCount(), item.getProjectCount()));
        item.setOverdueRate(percent(item.getOverdueProjectCount(), item.getProjectCount()));
        item.setNearDueRate(percent(item.getNearDueProjectCount(), item.getProjectCount()));
    }

    private Map<String, List<ProjectStatisticsChartItemVO>> buildPanoramaCharts(ProjectPanoramaStatisticsVO summary,
                                                                                List<ProjectPanoramaStatisticsVO> rows) {
        Map<String, List<ProjectStatisticsChartItemVO>> charts = new LinkedHashMap<>();
        charts.put("amountChart", buildAmountChart(summary));
        charts.put("auditStatusChart", buildAuditStatusChart(summary));
        charts.put("stageChart", buildStageChart(summary));
        charts.put("progressRateChart", buildProgressRateChart(summary));
        charts.put("yearTrendChart", buildYearTrendChart(rows));
        return charts;
    }

    private List<ProjectStatisticsChartItemVO> buildAmountChart(ProjectPanoramaStatisticsVO summary) {
        List<ProjectStatisticsChartItemVO> chart = new ArrayList<>();
        chart.add(new ProjectStatisticsChartItemVO("计划预算", defaultValue(summary.getPlanBudgetTotal()), null));
        chart.add(new ProjectStatisticsChartItemVO("执行预算", defaultValue(summary.getExecutionBudgetTotal()), summary.getBudgetApprovalRate()));
        chart.add(new ProjectStatisticsChartItemVO("已签合同", defaultValue(summary.getContractAmountTotal()), summary.getContractBudgetRate()));
        chart.add(new ProjectStatisticsChartItemVO("已付款", defaultValue(summary.getPaidAmountTotal()), summary.getBudgetExecutionRate()));
        return chart;
    }

    private List<ProjectStatisticsChartItemVO> buildAuditStatusChart(ProjectPanoramaStatisticsVO summary) {
        List<ProjectStatisticsChartItemVO> chart = new ArrayList<>();
        Integer total = summary.getProjectCount();
        chart.add(new ProjectStatisticsChartItemVO("已保存", BigDecimal.valueOf(defaultValue(summary.getSavedCount())), percent(summary.getSavedCount(), total)));
        chart.add(new ProjectStatisticsChartItemVO("已提交", BigDecimal.valueOf(defaultValue(summary.getSubmittedCount())), percent(summary.getSubmittedCount(), total)));
        chart.add(new ProjectStatisticsChartItemVO("审核中", BigDecimal.valueOf(defaultValue(summary.getAuditingCount())), percent(summary.getAuditingCount(), total)));
        chart.add(new ProjectStatisticsChartItemVO("已终审", BigDecimal.valueOf(defaultValue(summary.getFinalApprovedCount())), summary.getFinalApprovedRate()));
        chart.add(new ProjectStatisticsChartItemVO("已退回", BigDecimal.valueOf(defaultValue(summary.getReturnedCount())), summary.getReturnedRate()));
        chart.add(new ProjectStatisticsChartItemVO("暂存", BigDecimal.valueOf(defaultValue(summary.getTemporaryCount())), percent(summary.getTemporaryCount(), total)));
        return chart;
    }

    private List<ProjectStatisticsChartItemVO> buildStageChart(ProjectPanoramaStatisticsVO summary) {
        List<ProjectStatisticsChartItemVO> chart = new ArrayList<>();
        Integer total = summary.getProjectCount();
        chart.add(new ProjectStatisticsChartItemVO("申报", BigDecimal.valueOf(defaultValue(summary.getDeclareStageCount())), percent(summary.getDeclareStageCount(), total)));
        chart.add(new ProjectStatisticsChartItemVO("论证", BigDecimal.valueOf(defaultValue(summary.getArgumentStageCount())), percent(summary.getArgumentStageCount(), total)));
        chart.add(new ProjectStatisticsChartItemVO("申购", BigDecimal.valueOf(defaultValue(summary.getPurchaseStageCount())), percent(summary.getPurchaseStageCount(), total)));
        chart.add(new ProjectStatisticsChartItemVO("签订", BigDecimal.valueOf(defaultValue(summary.getContractStageCount())), percent(summary.getContractStageCount(), total)));
        chart.add(new ProjectStatisticsChartItemVO("建设", BigDecimal.valueOf(defaultValue(summary.getConstructionStageCount())), percent(summary.getConstructionStageCount(), total)));
        chart.add(new ProjectStatisticsChartItemVO("验收", BigDecimal.valueOf(defaultValue(summary.getAcceptanceStageCount())), percent(summary.getAcceptanceStageCount(), total)));
        chart.add(new ProjectStatisticsChartItemVO("支付", BigDecimal.valueOf(defaultValue(summary.getPaymentStageCount())), summary.getPaymentStageRate()));
        return chart;
    }

    private List<ProjectStatisticsChartItemVO> buildProgressRateChart(ProjectPanoramaStatisticsVO summary) {
        List<ProjectStatisticsChartItemVO> chart = new ArrayList<>();
        chart.add(new ProjectStatisticsChartItemVO("论证率", BigDecimal.valueOf(defaultValue(summary.getArguedProjectCount())), summary.getArgumentRate()));
        chart.add(new ProjectStatisticsChartItemVO("签约率", BigDecimal.valueOf(defaultValue(summary.getSignedProjectCount())), summary.getSigningRate()));
        chart.add(new ProjectStatisticsChartItemVO("开工/建设率", BigDecimal.valueOf(defaultValue(summary.getConstructionStartedCount())), summary.getConstructionStartedRate()));
        chart.add(new ProjectStatisticsChartItemVO("完工率", BigDecimal.valueOf(defaultValue(summary.getCompletedProjectCount())), summary.getCompletionRate()));
        chart.add(new ProjectStatisticsChartItemVO("付款率", BigDecimal.valueOf(defaultValue(summary.getPaidProjectCount())), summary.getPaymentRate()));
        return chart;
    }

    private List<ProjectStatisticsChartItemVO> buildYearTrendChart(List<ProjectPanoramaStatisticsVO> rows) {
        Map<String, Integer> yearCountMap = new LinkedHashMap<>();
        for (ProjectPanoramaStatisticsVO row : rows) {
            String year = StringUtils.defaultIfBlank(row.getYear(), "未填年度");
            yearCountMap.put(year, yearCountMap.getOrDefault(year, 0) + defaultValue(row.getProjectCount()));
        }
        List<ProjectStatisticsChartItemVO> chart = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : yearCountMap.entrySet()) {
            chart.add(new ProjectStatisticsChartItemVO(entry.getKey(), BigDecimal.valueOf(entry.getValue()), null));
        }
        return chart;
    }

    private BigDecimal add(BigDecimal left, BigDecimal right) {
        return defaultValue(left).add(defaultValue(right));
    }

    private Integer add(Integer left, Integer right) {
        return defaultValue(left) + defaultValue(right);
    }

    private BigDecimal defaultValue(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }

    private int defaultValue(Integer value) {
        return value == null ? 0 : value;
    }

    private String percent(Integer numerator, Integer denominator) {
        return percent(BigDecimal.valueOf(defaultValue(numerator)), BigDecimal.valueOf(defaultValue(denominator)));
    }

    private String percent(BigDecimal numerator, BigDecimal denominator) {
        BigDecimal divisor = defaultValue(denominator);
        if (BigDecimal.ZERO.compareTo(divisor) == 0) {
            return "0%";
        }
        return defaultValue(numerator)
                .multiply(BigDecimal.valueOf(100))
                .divide(divisor, 2, RoundingMode.HALF_UP)
                .toPlainString() + "%";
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
