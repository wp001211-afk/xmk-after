package com.gg.grp.paymentProject.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2026/03/16 10:50
 * @description:
 * @version: v1.0
 */
@Data
public class CheckPayProjectBillVO {

    /**
     * 单据编号
     */
    private String billNo;
    /**
     * 节点名称
     */
    private String nodeName;
    /**
     * 备注
     */
    private String remark;
    /**
     *  申请人ID
     */
    private String proposerId;
    /**
     * 申请人名称
     */
    private String proposer;
    /**
     * 单据申报时间
     */
    private LocalDateTime sbsj;
    /**
     * 流程发起时间
     */
    private LocalDateTime fqsj;
    /**
     * 单据名称
     */
    private String billName;
    /**
     * 单据金额
     */
    private BigDecimal money;
    /**
     * 单据审批人列表
     */
    private String shrList;
    /**
     * 单据流程名称
     */
    private String flowName;
    /**
     * 是否结束
     */
    private String whetherEnd;
    /**
     * 单据状态
     */
    private Integer status;

    /**
     * 项目编号
     */
    private String xmbh;

    /**
     * 项目名称
     */
    private String xmmc;

    /** 采购方编号 */
    private String cgfabh;

    /** 采购方名称 */
    private String cgfamc;

    /** 合同金额 */
    private BigDecimal htje;

    /** 付款方式名称 */
    private String fkfsmc;

    /** 合同预付款金额 */
    private BigDecimal htyfkje;

    /** 需付款总金额 */
    private BigDecimal xfkzje;

    /** 本次支付金额 */
    private BigDecimal bczfje;

    /**
     * 总数(分页)
     */
    private Long total;

    /**
     * 记录序号
     */
    private Long rn;

}
