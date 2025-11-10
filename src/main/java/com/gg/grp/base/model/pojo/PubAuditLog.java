package com.gg.grp.base.model.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 审核日志实体类
 * @author rmx
 */
@Data
@TableName("PUBAUDITLOG")
public class PubAuditLog {

    @TableId("LOGID")
    private Integer logid;

    @TableField("GSDM")
    private String gsdm;

    @TableField("KJND")
    private String kjnd;

    @TableField("BILLID")
    private String billid;

    @TableField("BILLNAME")
    private String billname;

    @TableField("FLOWCODE")
    private String flowcode;

    @TableField("FLOWNAME")
    private String flowname;

    @TableField("MODNAME")
    private String modname;

    @TableField("BIZNAME")
    private String bizname;

    @TableField("NODESEQ")
    private Integer nodeseq;

    @TableField("NODENAME")
    private String nodename;

    @TableField("AUDITORID")
    private String auditorid;

    @TableField("AUDITOR")
    private String auditor;

    @TableField("CERTIGIERID")
    private Integer certigierid;

    @TableField("CERTIGIER")
    private String certigier;

    @TableField("ADATETIME")
    private String adatetime;

    @TableField("AMT")
    private BigDecimal amt;

    @TableField("REMARK")
    private String remark;

    @TableField("ATYPE")
    private String atype;

    @TableField("LOGSEQ")
    private Integer logseq;

    @TableField("SERVDATETIME")
    private String servDateTime;

    @TableField("COMPUTERNAME")
    private String computerName;
} 