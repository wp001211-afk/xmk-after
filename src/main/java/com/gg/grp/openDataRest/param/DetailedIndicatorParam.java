package com.gg.grp.openDataRest.param;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 明细指标查询参数
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DetailedIndicatorParam  {

    /**
     * 是否包含在途数
     */
    private Boolean route;

    /**
     * 指标id
     */
    @JSONField(name = "zbid")
    private Integer zbid;

    /**
     * 条件
     */
    private String con;

    private String bmdl;

    /**
     * 多个部门查询
     */
    private String bmlist;
    /**
     * 多个职员查询
     */
    private String zylist;
    /**
     * 被授权人
     */
    private String bsqRen;

    /**
     * 部门公用账号
     */
    private String fzrbmdm;

    /**
     * 预算方案
     */
    private String ysfa;

    /**
     * 经费类型
     */
    private String jflx;

    /**
     * 文号
     */
    private String wh;

    /**
     * 指标来源
     */
    private String zbly;

    /**
     * 部门
     */
    private String bm;

    /**
     * 部门负责人
     */
    private String bmfzr;

    /**
     * 项目
     */
    private String xm;

    /**
     * 项目负责人
     */
    private String xmfzr;

    /**
     * 部门经济科目
     */
    private String bmjjkm;

    /**
     * 资金性质
     */
    private String zjxz;

    /**
     * 国库项目
     */
    private String gk;

    /**
     * 授权级别
     */
    private String sqjb;

}
