package com.gg.grp.project.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 全景统计项目行数据
 */
@Data
public class ProjectPanoramaStatisticsVO {

    @JSONField(name = "specialProjectCode")
    @Schema(description = "专项代码")
    private String specialProjectCode;

    @JSONField(name = "specialProjectName")
    @Schema(description = "专项名称")
    private String specialProjectName;

    @JSONField(name = "year")
    @Schema(description = "年度")
    private String year;

    @JSONField(name = "projectTypeCode")
    @Schema(description = "专项类型代码")
    private String projectTypeCode;

    @JSONField(name = "projectTypeName")
    @Schema(description = "专项类型名称")
    private String projectTypeName;

    @JSONField(name = "projectCount")
    @Schema(description = "项目总数")
    private Integer projectCount;

    @JSONField(name = "applyAmountTotal")
    @Schema(description = "申报金额合计")
    private BigDecimal applyAmountTotal;

    @JSONField(name = "planBudgetTotal")
    @Schema(description = "计划预算合计")
    private BigDecimal planBudgetTotal;

    @JSONField(name = "executionBudgetTotal")
    @Schema(description = "执行预算合计")
    private BigDecimal executionBudgetTotal;

    @JSONField(name = "contractAmountTotal")
    @Schema(description = "已签合同金额")
    private BigDecimal contractAmountTotal;

    @JSONField(name = "paidAmountTotal")
    @Schema(description = "已付款金额")
    private BigDecimal paidAmountTotal;

    @JSONField(name = "budgetBalance")
    @Schema(description = "预算结余")
    private BigDecimal budgetBalance;

    @JSONField(name = "budgetExecutionRate")
    @Schema(description = "预算执行率")
    private String budgetExecutionRate;

    @JSONField(name = "contractBudgetRate")
    @Schema(description = "合同占预算比例")
    private String contractBudgetRate;

    @JSONField(name = "paymentContractRate")
    @Schema(description = "付款占合同比例")
    private String paymentContractRate;

    @JSONField(name = "budgetApprovalRate")
    @Schema(description = "预算批复率")
    private String budgetApprovalRate;

    @JSONField(name = "savedCount")
    @Schema(description = "已保存数")
    private Integer savedCount;

    @JSONField(name = "submittedCount")
    @Schema(description = "已提交数")
    private Integer submittedCount;

    @JSONField(name = "auditingCount")
    @Schema(description = "审核中数")
    private Integer auditingCount;

    @JSONField(name = "finalApprovedCount")
    @Schema(description = "已终审数")
    private Integer finalApprovedCount;

    @JSONField(name = "returnedCount")
    @Schema(description = "已退回数")
    private Integer returnedCount;

    @JSONField(name = "temporaryCount")
    @Schema(description = "暂存数")
    private Integer temporaryCount;

    @JSONField(name = "finalApprovedRate")
    @Schema(description = "终审率")
    private String finalApprovedRate;

    @JSONField(name = "returnedRate")
    @Schema(description = "退回率")
    private String returnedRate;

    @JSONField(name = "declareStageCount")
    @Schema(description = "申报阶段数")
    private Integer declareStageCount;

    @JSONField(name = "argumentStageCount")
    @Schema(description = "论证阶段数")
    private Integer argumentStageCount;

    @JSONField(name = "purchaseStageCount")
    @Schema(description = "申购阶段数")
    private Integer purchaseStageCount;

    @JSONField(name = "contractStageCount")
    @Schema(description = "签订阶段数")
    private Integer contractStageCount;

    @JSONField(name = "constructionStageCount")
    @Schema(description = "建设阶段数")
    private Integer constructionStageCount;

    @JSONField(name = "acceptanceStageCount")
    @Schema(description = "验收阶段数")
    private Integer acceptanceStageCount;

    @JSONField(name = "paymentStageCount")
    @Schema(description = "支付阶段数")
    private Integer paymentStageCount;

    @JSONField(name = "paymentStageRate")
    @Schema(description = "支付阶段占比")
    private String paymentStageRate;

    @JSONField(name = "arguedProjectCount")
    @Schema(description = "已论证项目数")
    private Integer arguedProjectCount;

    @JSONField(name = "argumentRate")
    @Schema(description = "论证率")
    private String argumentRate;

    @JSONField(name = "signedProjectCount")
    @Schema(description = "已签约项目数")
    private Integer signedProjectCount;

    @JSONField(name = "signingRate")
    @Schema(description = "签约率")
    private String signingRate;

    @JSONField(name = "constructionStartedCount")
    @Schema(description = "已开工/建设项目数")
    private Integer constructionStartedCount;

    @JSONField(name = "constructionStartedRate")
    @Schema(description = "开工/建设率")
    private String constructionStartedRate;

    @JSONField(name = "completedProjectCount")
    @Schema(description = "已完工项目数")
    private Integer completedProjectCount;

    @JSONField(name = "completionRate")
    @Schema(description = "完工率")
    private String completionRate;

    @JSONField(name = "paidProjectCount")
    @Schema(description = "已付款项目数")
    private Integer paidProjectCount;

    @JSONField(name = "paymentRate")
    @Schema(description = "付款率")
    private String paymentRate;

    @JSONField(name = "firstApplyTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "最早申报时间")
    private LocalDateTime firstApplyTime;

    @JSONField(name = "lastApplyTime")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "最近申报时间")
    private LocalDateTime lastApplyTime;

    @JSONField(name = "overdueProjectCount")
    @Schema(description = "已逾期项目数")
    private Integer overdueProjectCount;

    @JSONField(name = "nearDueProjectCount")
    @Schema(description = "即将到期项目数")
    private Integer nearDueProjectCount;

    @JSONField(name = "overdueRate")
    @Schema(description = "逾期率")
    private String overdueRate;

    @JSONField(name = "nearDueRate")
    @Schema(description = "即将到期率")
    private String nearDueRate;
}
