package com.gg.grp.base.model.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 部门实体类
 */
@Data
@TableName("PUBBMXX")
public class PubBmxx {

    @TableField("BMID")
    private String bmid;

    /**
     * 公司代码
     */
    @TableField("GSDM")
    private String gsdm;

    /**
     * 会计年度
     */
    @TableField("KJND")
    private String kjnd;

    /**
     * 部门代码
     */
    @TableField("BMDM")
    private String bmdm;
    
    /**
     * 部门名称
     */
    @TableField("BMMC")
    private String bmmc;

    /**
     *
     */
    @TableField("BMlb")
    private String bmlb;

    /**
     * 负责人代码
     */
    @TableField("FZRDM")
    private String fzrdm;

    @TableField("TEL")
    private String tel;

    @TableField("XJBMS")
    private String xjbms;

    @TableField("ZGRS")
    private String zgrs;

    /**
     * 使用状态
     */
    @TableField("SYZT")
    private String syzt;

    @TableField("JLR_ID")
    private String jlrId;

    @TableField("JL_RQ")
    private String jlRq;

    @TableField("XGR_ID")
    private String xgrId;

    @TableField("XG_RQ")
    private String xgRq;

    @TableField("SJLY")
    private String sjly;

    @TableField("SFMX")
    private String sfmx;

    @TableField("ZJM")
    private String zjm;

    @TableField("FZRDM2")
    private String fzrdm2;

    @TableField("FZRDM3")
    private String fzrdm3;

    @TableField("SFTCK")
    private String sftck;

} 