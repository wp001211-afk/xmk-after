package com.gg.grp.check.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 
 * @TableName PAO_SHFLOW
 */
@TableName(value ="PAO_SHFLOW")
@Data
public class PaoShFlowEntity {
    /**
     * 
     */
    @TableField(value = "SORTID")
    private Integer sortid;

    /**
     * 
     */
    @TableField(value = "GSDM")
    private String gsdm;

    /**
     * 
     */
    @TableField(value = "MXDH")
    private String mxdh;

    /**
     * 
     */
    @TableField(value = "CZYID")
    private String czyid;

    /**
     * 
     */
    @TableField(value = "CZYIDCS")
    private String czyidcs;

    /**
     * 
     */
    @TableField(value = "CZYNAME")
    private String czyname;

    /**
     * 
     */
    @TableField(value = "BIZCODE")
    private String bizcode;

    /**
     * 
     */
    @TableField(value = "FLOWCODE")
    private String flowcode;

    /**
     * 
     */
    @TableField(value = "LNODEID")
    private Integer lnodeid;

    /**
     * 
     */
    @TableField(value = "LNODENAME")
    private String lnodename;

    /**
     * 
     */
    @TableField(value = "LNODECONDITION")
    private String lnodecondition;

    /**
     * 
     */
    @TableField(value = "LSHRID")
    private String lshrid;

    /**
     * 
     */
    @TableField(value = "LSHRNAME")
    private String lshrname;

    /**
     * 
     */
    @TableField(value = "LZT")
    private String lzt;

    /**
     * 
     */
    @TableField(value = "RNODEID")
    private Integer rnodeid;

    /**
     * 
     */
    @TableField(value = "RNODENAME")
    private String rnodename;

    /**
     * 
     */
    @TableField(value = "RNODECONDITION")
    private String rnodecondition;

    /**
     * 
     */
    @TableField(value = "RSHRID")
    private String rshrid;

    /**
     * 
     */
    @TableField(value = "RSHRNAME")
    private String rshrname;

    /**
     * 
     */
    @TableField(value = "RZT")
    private String rzt;

    /**
     * 
     */
    @TableField(value = "OPERTYPE")
    private String opertype;

    /**
     * 
     */
    @TableField(value = "FZRSIGN")
    private Integer fzrsign;
}