package com.gg.grp.contract.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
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
//@TableName("VIEW_CONTRACT_BASIC")
@TableName("W_HTXYYXDQPB")
public class ContractBasicEntity {

    /**
     * 主键
     */
    @TableId( value = "ID_")
    private String id;

    /**
     * 外键
     */
    @TableField( value = "REF_ID_")
    private String refId;

    /**
     * 经办人
     */
    @TableField( value = "F_JBR")
    private String handler;

    /**
     * 经办人手机
     */
    @TableField( value = "F_JBRSJ")
    private String handlerPhone;

    /**
     * 申请日期
     */
    @TableField( value = "F_SQRQ")
    private LocalDateTime applyDate;

    /**
     * 所在部门(二级学院)
     */
    @TableField( value = "F_SZBMEJXY")
    private String departmentCollege;

    /**
     * 合同编号
     */
    @TableField( value = "F_HTBH")
    private String contractNo;

    /**
     * 合同名称
     */
    @TableField( value = "F_HTMC")
    private String contractName;

    /**
     * 合同签订方(甲方)
     */
    @TableField( value = "F_HTQDFJF")
    private String firstParty;

    /**
     * 合同签订方(乙方)
     */
    @TableField( value = "F_HTQDFYF")
    private String secondParty;

    /**
     * 合同签订方(丙方)
     */
    @TableField( value = "F_HTQDFBF")
    private String thirdParty;

    /**
     * 是否横向
     */
    @TableField( value = "F_SFHX")
    private String isHorizontal;

    /**
     * 收支类型
     */
    @TableField( value = "F_SZLX")
    private String incomeExpenseType;

    /**
     * 是否年度预算
     */
    @TableField( value = "F_SFNDYS")
    private String isAnnualBudget;

    /**
     * 是否单价合同
     */
    @TableField( value = "F_SFDJHT")
    private String isUnitPriceContract;

    /**
     * 合同类型
     */
    @TableField( value = "F_HTLX")
    private String contractType;

    /**
     * 合同份数
     */
    @TableField( value = "F_HTFS")
    private String contractCopies;

    /**
     * 计划完成时间
     */
    @TableField( value = "F_JHWCSJ")
    private LocalDateTime plannedCompletionDate;

    /**
     * 是否有履约保证金
     */
    @TableField( value = "F_SFYLYBZJ")
    private String hasPerformanceBond;

    /**
     * 主办部门
     */
    @TableField( value = "F_ZBBM")
    private String primaryDept;

    /**
     * 协办部门
     */
    @TableField( value = "F_XBBM")
    private String secondaryDept;

//    /**
//     * 合同电子稿
//     */
//    @TableField( value = "F_HTDZG")
//    private String contractDigitalVersion;
//
//    /**
//     * 备注说明
//     */
//    @TableField( value = "F_BZSM")
//    private String remark;
//
//    /**
//     * 主办部门意见
//     */
//    @TableField( value = "F_ZBBMYJ")
//    private String primaryDeptOpinion;
//
//    /**
//     * 主办部门签名
//     */
//    @TableField( value = "F_ZBBMQM")
//    private String primaryDeptSignature;

//    /**
//     * 合同管理中心文本格式核对意见
//     */
//    @TableField( value = "F_HTGLZXWBGSHDYJ")
//    private String contractCenterFormatCheckOpinion;
//
//    /**
//     * 合同管理中心文本格式核对签名
//     */
//    @TableField( value = "F_HTGLZXWBGSHDQM")
//    private String contractCenterFormatCheckSignature;
//
//    /**
//     * 合同管理中心文本格式确认意见
//     */
//    @TableField( value = "F_HTGLZXWBGSQRYJ")
//    private String contractCenterFormatConfirmOpinion;
//
//    /**
//     * 合同管理中心文本格式确认签名
//     */
//    @TableField( value = "F_HTGLZXWBGSQRHQM")
//    private String contractCenterFormatConfirmSignature;
//
//    /**
//     * 分管校领导意见
//     */
//    @TableField( value = "F_FGXLDYJ")
//    private String vicePresidentOpinion;
//
//    /**
//     * 分管校领导签名
//     */
//    @TableField( value = "F_FGXLDQM")
//    private String vicePresidentSignature;
//
    /**
     * 表单数据版本
     */
    @TableField( value = "F_FORM_DATA_REV_")
    private Integer formDataRevision;

    /**
     * 主办部门ID
     */
    @TableField( value = "F_ZBBMID")
    private String primaryDeptId;

    /**
     * 协办部门ID
     */
    @TableField( value = "F_XBBMID")
    private String secondaryDeptId;

    /**
     * 合同金额(元)
     */
    @TableField( value = "F_HTJEY")
    private BigDecimal contractAmount;

    /**
     * 履约保证金(元)
     */
    @TableField( value = "F_LYBZJY")
    private BigDecimal performanceBondAmount;

    /**
     * 履约保证金计划收取时间
     */
    @TableField( value = "F_LYBZJJHSQSJ")
    private LocalDateTime bondPlannedCollectionDate;

    /**
     * 履约保证金计划清退时间
     */
    @TableField( value = "F_LYBZJJHQTSJ")
    private LocalDateTime bondPlannedRefundDate;

    /**
     * 经办人ID
     */
    @TableField( value = "F_JBRID")
    private String handlerId;

    /**
     * 归口部门
     */
    @TableField( value = "F_GKBM")
    private String responsibleDept;

    /**
     * 归口部门ID
     */
    @TableField( value = "F_GKBMID")
    private String responsibleDeptId;

    /**
     * 业务分管校领导
     */
    @TableField( value = "F_YWFGXLD")
    private String businessVicePresident;

    /**
     * 是否需主要校领导审核
     */
    @TableField( value = "F_SFXZYXLDSH")
    private String needsMajorLeaderReview;

//    /**
//     * 已用印合同扫描件
//     */
//    @TableField( value = "F_YYYHTSMJ")
//    private String stampedContractScan;

//    /**
//     * 作废是由
//     */
//    @TableField( value = "F_ZFSY")
//    private String cancellationReason;
//
//    /**
//     * 作废相关附件
//     */
//    @TableField( value = "F_ZFXGFJ")
//    private String cancellationAttachments;

    /**
     * 是否提交纸质合同
     */
    @TableField( value = "F_SFTJZZHT")
    private String submitPaperContract;


}
