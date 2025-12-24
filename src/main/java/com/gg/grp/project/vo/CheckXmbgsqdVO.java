package com.gg.grp.project.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 项目变更申请单
 * @author 123
 */
@Data
public class CheckXmbgsqdVO {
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
     * 变更事由
     */
    private String bgsy;
    
    /**
     * 原项目负责人代码
     */
    private String yXmfzrdm;
    
    /**
     * 原项目负责人名称
     */
    private String yXmfzrmc;
    
    /**
     * 现项目负责人代码
     */
    private String xXmfzrdm;
    
    /**
     * 现项目负责人名称
     */
    private String xXmfzrmc;
    
    /**
     * 原项目预算
     */
    private BigDecimal yXmys;
    
    /**
     * 现项目预算
     */
    private BigDecimal xXmys;

    /**
     * 总数(分页)
     */
    private Long total;

    /**
     * 记录序号
     */
    private Long rn;
}
