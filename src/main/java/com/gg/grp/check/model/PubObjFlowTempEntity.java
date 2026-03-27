package com.gg.grp.check.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 对象流程模板实体类
 * @author rmx
 */
@Data
@TableName("PUB_OBJ_FLOW_TEMP")
public class PubObjFlowTempEntity {

    @TableField("GSDM")
    private String gsdm;

    @TableField("DJLXID")
    private Integer djlxid;

    @TableField("JDDM")
    private Integer jddm;

    @TableField("JDMC")
    private String jdmc;

    @TableField("JDSHTJ")
    private String jdshtj;

    @TableField("SHRXM")
    private String shrxm;

    @TableField("SHRDM")
    private String shrdm;

    @TableField("SHTJ")
    private String shtj;

    @TableField("XH")
    private String xh;

    @TableField("DYNAMICACQUISITION")
    private String dynamicAcquisition;

    /**
     * 会签标识
     */
    @TableField(value = "COUNTERSIGN_FLAG")
    private Boolean countersignFlag;

    /**
     * 同一审核人不同节点是否跳过标识 0跳过 1不跳过
     */
    @TableField(value = "SKIP_FLAG")
    private Integer skipFlag;
} 