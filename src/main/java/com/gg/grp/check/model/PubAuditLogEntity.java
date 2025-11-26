package com.gg.grp.check.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

/**
 * 审核日志表
 * @TableName PUBAUDITLOG
 */
@TableName(value ="PUBAUDITLOG")
@Data
public class PubAuditLogEntity {
    /**
     *
     */
    @TableField(value = "GSDM")
    private String gsdm;

    /**
     *
     */
    @TableField(value = "KJND")
    private String kjnd;

    /**
     * 日志ID
     */
    @TableId(value = "LOGID")
    private Integer logid;

    /**
     * 单据ID
     */
    @TableField(value = "BILLID")
    private String billid;

    /**
     *
     */
    @TableField(value = "BILLNAME")
    private String billname;

    /**
     *
     */
    @TableField(value = "FLOWCODE")
    private String flowcode;

    /**
     *
     */
    @TableField(value = "FLOWNAME")
    private String flowname;

    /**
     *
     */
    @TableField(value = "MODNAME")
    private String modname;

    /**
     *
     */
    @TableField(value = "BIZNAME")
    private String bizname;

    /**
     *
     */
    @TableField(value = "NODESEQ")
    private Integer nodeseq;

    /**
     *
     */
    @TableField(value = "NODENAME")
    private String nodename;

    /**
     *
     */
    @TableField(value = "AUDITORID")
    private String auditorid;

    /**
     * 审核人
     */
    @TableField(value = "AUDITOR")
    private String auditor;

    /**
     *
     */
    @TableField(value = "CERTIGIERID")
    private Integer certigierid;

    /**
     *
     */
    @TableField(value = "CERTIGIER")
    private String certigier;

    /**
     *
     */
    @TableField(value = "ADATETIME")
    private String adatetime;

    /**
     *
     */
    @TableField(value = "AMT")
    private BigDecimal amt;

    /**
     *
     */
    @TableField(value = "REMARK")
    private String remark;

    /**
     *
     */
    @TableField(value = "ATYPE")
    private String atype;

    /**
     *
     */
    @TableField(value = "LOGSEQ")
    private Integer logseq;

    /**
     *
     */
    @TableField(value = "SERVDATETIME")
    private LocalDateTime servDateTime;

    /**
     *
     */
    @TableField(value = "COMPUTERNAME")
    private String computerName;

    /**
     *
     */
    @TableField(value = "POF_ID")
    private String pofId;

    /**
     * 可审核人
     */
    @TableField(exist = false)
    private String shrmc;
}