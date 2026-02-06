package com.gg.grp.contract.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2026/01/26 9:33
 * @description:
 * 合同（协议、意向等）签批表实体类
 * 对应数据库表: 对应正方的合同系统的W_HTXYYXDQPB表
 * 对应视图: VIEW_CONTRACT_BASIC
 * @version: v1.0
 */
@Data
@TableName("VIEW_CONTRACT_BASIC")
public class ContractBasicVO {

    /**
     * 主键
     */
    @JSONField(name = "id")
    @Schema(description = "主键")
    private String id;

    /**
     * 外键
     */
    @JSONField(name = "ref_id")
    @Schema(description = "外键")
    private String refId;

    /**
     * 经办人
     */
    @JSONField(name = "handler")
    @Schema(description = "经办人")
    private String handler;

    /**
     * 经办人手机
     */
    @JSONField(name = "handlerPhone")
    @Schema(description = "经办人手机")
    private String handlerPhone;

    /**
     * 申请日期
     */
    @JSONField(name = "applyDate")
    @Schema(description = "申请日期")
    private LocalDateTime applyDate;

    /**
     * 所在部门(二级学院)
     */
    @JSONField(name = "departmentCollege")
    @Schema(description = "所在部门(二级学院)")
    private String departmentCollege;

    /**
     * 合同编号
     */
    @JSONField(name = "contractNo")
    @Schema(description = "合同编号")
    private String contractNo;

    /**
     * 合同名称
     */
    @JSONField(name = "contractName")
    @Schema(description = "合同名称")
    private String contractName;

    /**
     * 合同签订方(甲方)
     */
    @JSONField(name = "firstParty")
    @Schema(description = "合同签订方(甲方)")
    private String firstParty;

    /**
     * 合同签订方(乙方)
     */
    @JSONField(name = "secondParty")
    @Schema(description = "合同签订方(乙方)")
    private String secondParty;

    /**
     * 合同签订方(丙方)
     */
    @JSONField(name = "thirdParty")
    @Schema(description = "合同签订方(丙方)")
    private String thirdParty;

    /**
     * 是否横向
     */
    @JSONField(name = "isHorizontal")
    @Schema(description = "是否横向")
    private String isHorizontal;

    /**
     * 收支类型
     */
    @JSONField(name = "incomeExpenseType")
    @Schema(description = "收支类型")
    private String incomeExpenseType;

    /**
     * 是否年度预算
     */
    @JSONField(name = "isAnnualBudget")
    @Schema(description = "是否年度预算")
    private String isAnnualBudget;

    /**
     * 是否单价合同
     */
    @JSONField(name = "isUnitPriceContract")
    @Schema(description = "是否单价合同")
    private String isUnitPriceContract;

    /**
     * 合同类型
     */
    @JSONField(name = "contractType")
    @Schema(description = "合同类型")
    private String contractType;

    /**
     * 合同份数
     */
    @JSONField(name = "contractCopies")
    @Schema(description = "合同份数")
    private String contractCopies;

    /**
     * 计划完成时间
     */
    @JSONField(name = "plannedCompletionDate")
    @Schema(description = "计划完成时间")
    private LocalDateTime plannedCompletionDate;

    /**
     * 是否有履约保证金
     */
    @JSONField(name = "hasPerformanceBond")
    @Schema(description = "是否有performanceBond")
    private String hasPerformanceBond;

    /**
     * 主办部门
     */
    @JSONField(name = "primaryDept")
    @Schema(description = "主办部门")
    private String primaryDept;

    /**
     * 协办部门
     */
    @JSONField(name = "secondaryDept")
    @Schema(description = "协办部门")
    private String secondaryDept;

//    /**
//     * 合同电子稿
//     */
//    @JSONField(name = "contractDigitalVersion")
//    @Schema(description = "合同电子稿")
//    private String contractDigitalVersion;
//
//    /**
//     * 备注说明
//     */
//    @JSONField(name = "remark")
//    @Schema(description = "备注说明")
//    private String remark;
//
//    /**
//     * 主办部门意见
//     */
//    @JSONField(name = "primaryDeptOpinion")
//    @Schema(description = "主办部门意见")
//    private String primaryDeptOpinion;
//
//    /**
//     * 主办部门签名
//     */
//    @JSONField(name = "primaryDeptSignature")
//    @Schema(description = "主办部门签名")
//    private String primaryDeptSignature;
//
//    /**
//     * 合同管理中心文本格式核对意见
//     */
//    @JSONField(name = "contractCenterFormatCheckOpinion")
//    @Schema(description = "合同管理中心文本格式核对意见")
//    private String contractCenterFormatCheckOpinion;
//
//    /**
//     * 合同管理中心文本格式核对签名
//     */
//    @JSONField(name = "contractCenterFormatCheckSignature")
//    @Schema(description = "合同管理中心文本格式核对签名")
//    private String contractCenterFormatCheckSignature;
//
//    /**
//     * 合同管理中心文本格式确认意见
//     */
//    @JSONField(name = "contractCenterFormatConfirmOpinion")
//    @Schema(description = "合同管理中心文本格式确认意见")
//    private String contractCenterFormatConfirmOpinion;
//
//    /**
//     * 合同管理中心文本格式确认签名
//     */
//    @JSONField(name = "contractCenterFormatConfirmSignature")
//    @Schema(description = "合同管理中心文本格式确认签名")
//    private String contractCenterFormatConfirmSignature;
//
//    /**
//     * 分管校领导意见
//     */
//    @JSONField(name = "vicePresidentOpinion")
//    @Schema(description = "分管校领导意见")
//    private String vicePresidentOpinion;
//
//    /**
//     * 分管校领导签名
//     */
//    @JSONField(name = "vicePresidentSignature")
//    @Schema(description = "分管校领导签名")
//    private String vicePresidentSignature;

    /**
     * 表单数据版本
     */
    @JSONField(name = "formDataRevision")
    @Schema(description = "表单数据版本")
    private Integer formDataRevision;

    /**
     * 主办部门ID
     */
    @JSONField(name = "primaryDeptId")
    @Schema(description = "主办部门ID")
    private String primaryDeptId;

    /**
     * 协办部门ID
     */
    @JSONField(name = "secondaryDeptId")
    @Schema(description = "协办部门ID")
    private String secondaryDeptId;

    /**
     * 合同金额(元)
     */
    @JSONField(name = "contractAmount")
    @Schema(description = "合同金额(元)")
    private BigDecimal contractAmount;

    /**
     * 履约保证金(元)
     */
    @JSONField(name = "performanceBondAmount")
    @Schema(description = "performanceBondAmount")
    private BigDecimal performanceBondAmount;

    /**
     * 履约保证金计划收取时间
     */
    @JSONField(name = "bondPlannedCollectionDate")
    @Schema(description = "performanceBondAmount")
    private LocalDateTime bondPlannedCollectionDate;

    /**
     * 履约保证金计划清退时间
     */
    @JSONField(name = "bondPlannedRefundDate")
    @Schema(description = "performanceBondAmount")
    private LocalDateTime bondPlannedRefundDate;

    /**
     * 经办人ID
     */
    @JSONField(name = "handlerId")
    @Schema(description = "经办人ID")
    private String handlerId;

    /**
     * 归口部门
     */
    @JSONField(name = "responsibleDept")
    @Schema(description = "归口部门")
    private String responsibleDept;

    /**
     * 归口部门ID
     */
    @JSONField(name = "responsibleDeptId")
    @Schema(description = "归口部门ID")
    private String responsibleDeptId;

    /**
     * 业务分管校领导
     */
    @JSONField(name = "businessVicePresident")
    @Schema(description = "业务分管校领导")
    private String businessVicePresident;

    /**
     * 是否需主要校领导审核
     */
    @JSONField(name = "needsMajorLeaderReview")
    @Schema(description = "是否需主要校领导审核")
    private String needsMajorLeaderReview;

//    /**
//     * 已用印合同扫描件
//     */
//    @JSONField(name = "stampedContractScan")
//    @Schema(description = "已用印合同扫描件")
//    private String stampedContractScan;
//
//    /**
//     * 作废是由
//     */
//    @JSONField(name = "cancellationReason")
//    @Schema(description = "作废是由")
//    private String cancellationReason;
//
//    /**
//     * 作废相关附件
//     */
//    @JSONField(name = "cancellationAttachments")
//    @Schema(description = "作废相关附件")
//    private String cancellationAttachments;

    /**
     * 是否提交纸质合同
     */
    @JSONField(name = "submitPaperContract")
    @Schema(description = "是否提交纸质合同")
    private String submitPaperContract;


}
