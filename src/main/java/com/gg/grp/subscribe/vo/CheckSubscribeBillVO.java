package com.gg.grp.subscribe.vo;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/11 10:41
 * @description:
 * @version: v1.0
 */
@Data
public class CheckSubscribeBillVO {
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
     * 校办公会备注
     */
    private String xbghbz;

    /**
     * 党委会备注
     */
    private String dwhbz;

    private String sbnd;

    private String xmmc;

    private BigDecimal zjzxys;

    /**
     * 总数(分页)
     */
    private Long total;

    /**
     * 记录序号
     */
    private Long rn;
}
