package com.gg.grp.contract.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/15 11:19
 * @description:
 * @version: v1.0
 */
@Data
public class CheckContractProjectBillVO {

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

    /** 采购金额 */
    private BigDecimal cgMoney;

    /** 采购类型代码 */
    private String cglxdm;

    /** 采购类型名称 */
    private String cglxmc;

    /** 中标金额（元） */
    private BigDecimal zbje;

    private List<ContractProjectGlmxVO> glmxVOList;

    /**
     * 总数(分页)
     */
    private Long total;

    /**
     * 记录序号
     */
    private Long rn;
}
