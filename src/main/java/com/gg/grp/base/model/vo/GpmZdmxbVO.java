package com.gg.grp.base.model.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 字典明细表实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GpmZdmxbVO {

    /**
     * 公司代码
     */
    private String gsdm;

    /**
     * 会计年度
     */
    private String kjnd;

    /**
     * 字典明细代码
     */
    private String zdmxdm;

    /**
     * 字典明细名称
     */
    private String zdmxmc;

    /**
     * 字典类型
     */
    private String zdlx;

    /**
     * 字典类型
     */
    private String zddm;

    /**
     * 使用状态
     */
    private String syzt;

    /**
     * 助记码
     */
    private String zjm;

    /**
     * 备注
     */
    private String bz;

    /**
     * 排序号
     */
    private BigDecimal pxh;

    /**
     * 级次
     */
    private String jc;

    private List<GpmZdmxbVO> children = new ArrayList<>();
} 