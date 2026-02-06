package com.gg.grp.contract.dto;

import com.baomidou.mybatisplus.annotation.TableName;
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
public class ContractBasicDTO {

    /**
     * 主键
     */
    private String id;

    /**
     * 外键
     */
    private String refId;

    /**
     * 经办人
     */
    private String handler;

    /**
     * 经办人手机
     */
    private String handlerPhone;

    /**
     * 申请日期
     */
    private LocalDateTime applyDate;

    /**
     * 所在部门(二级学院)
     */
    private String departmentCollege;

    /**
     * 合同编号
     */
    private String contractNo;

    /**
     * 合同名称
     */
    private String contractName;

    /**
     * 合同签订方(甲方)
     */
    private String firstParty;

    /**
     * 合同签订方(乙方)
     */
    private String secondParty;

    /**
     * 合同签订方(丙方)
     */
    private String thirdParty;

    /**
     * 是否横向
     */
    private String isHorizontal;

    /**
     * 收支类型
     */
    private String incomeExpenseType;

    /**
     * 是否年度预算
     */
    private String isAnnualBudget;

    /**
     * 是否单价合同
     */
    private String isUnitPriceContract;

    /**
     * 合同类型
     */
    private String contractType;

    /**
     * 合同份数
     */
    private String contractCopies;

    /**
     * 计划完成时间
     */
    private LocalDateTime plannedCompletionDate;

    /**
     * 是否有履约保证金
     */
    private String hasPerformanceBond;

    /**
     * 主办部门
     */
    private String primaryDept;

    /**
     * 协办部门
     */
    private String secondaryDept;

//    /**
//     * 合同电子稿
//     */
//    private String contractDigitalVersion;
//
//    /**
//     * 备注说明
//     */
//    private String remark;
//
//    /**
//     * 主办部门意见
//     */
//    private String primaryDeptOpinion;
//
//    /**
//     * 主办部门签名
//     */
//    private String primaryDeptSignature;
//
//    /**
//     * 合同管理中心文本格式核对意见
//     */
//    private String contractCenterFormatCheckOpinion;
//
//    /**
//     * 合同管理中心文本格式核对签名
//     */
//    private String contractCenterFormatCheckSignature;
//
//    /**
//     * 合同管理中心文本格式确认意见
//     */
//    private String contractCenterFormatConfirmOpinion;
//
//    /**
//     * 合同管理中心文本格式确认签名
//     */
//    private String contractCenterFormatConfirmSignature;
//
//    /**
//     * 分管校领导意见
//     */
//    private String vicePresidentOpinion;
//
//    /**
//     * 分管校领导签名
//     */
//    private String vicePresidentSignature;

    /**
     * 表单数据版本
     */
    private Integer formDataRevision;

    /**
     * 主办部门ID
     */
    private String primaryDeptId;

    /**
     * 协办部门ID
     */
    private String secondaryDeptId;

    /**
     * 合同金额(元)
     */
    private BigDecimal contractAmount;

    /**
     * 履约保证金(元)
     */
    private BigDecimal performanceBondAmount;

    /**
     * 履约保证金计划收取时间
     */
    private LocalDateTime bondPlannedCollectionDate;

    /**
     * 履约保证金计划清退时间
     */
    private LocalDateTime bondPlannedRefundDate;

    /**
     * 经办人ID
     */
    private String handlerId;

    /**
     * 归口部门
     */
    private String responsibleDept;

    /**
     * 归口部门ID
     */
    private String responsibleDeptId;

    /**
     * 业务分管校领导
     */
    private String businessVicePresident;

    /**
     * 是否需主要校领导审核
     */
    private String needsMajorLeaderReview;

//    /**
//     * 已用印合同扫描件
//     */
//    private String stampedContractScan;
//
//    /**
//     * 作废是由
//     */
//    private String cancellationReason;
//
//    /**
//     * 作废相关附件
//     */
//    private String cancellationAttachments;

    /**
     * 是否提交纸质合同
     */
    private String submitPaperContract;


}
