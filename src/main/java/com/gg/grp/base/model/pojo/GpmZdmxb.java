package com.gg.grp.base.model.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 字典明细表实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("GPM_ZDMXB")
public class GpmZdmxb {

    /**
     * 主键ID
     */
    @TableId(value = "ZDMXID", type = IdType.INPUT)
    private String zdmxid;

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
     * 字典明细代码
     */
    @TableField("ZDMXDM")
    private String zdmxdm;

    /**
     * 字典明细名称
     */
    @TableField("ZDMXMC")
    private String zdmxmc;

    /**
     * 字典类型
     */
    @TableField("ZDLX")
    private String zdlx;

    /**
     * 字典类型
     */
    @TableField("ZDDM")
    private String zddm;

    /**
     * 使用状态
     */
    @TableField("SYZT")
    private String syzt;

    /**
     * 助记码
     */
    @TableField("ZJM")
    private String zjm;

    /**
     * 备注
     */
    @TableField("BZ")
    private String bz;

    /**
     * 排序号
     */
    @TableField("PXH")
    private BigDecimal pxh;

    /**
     * 级次
     */
    @TableField("JC")
    private String jc;
} 