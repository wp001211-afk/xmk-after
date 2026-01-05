package com.gg.grp.construction.vo;

import com.gg.grp.contract.vo.ContractProjectGlmxVO;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/05 11:06
 * @description:
 * @version: v1.0
 */
@Data
public class CheckConstructionMlBillVO {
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

    /**
     * 项目执行预算
     */
    private BigDecimal xmzxys;

    /**
     * 项目采购总金额
     */
    private BigDecimal xmcgzje;
    /**
     * 总数(分页)
     */
    private Long total;

    /**
     * 记录序号
     */
    private Long rn;
}
