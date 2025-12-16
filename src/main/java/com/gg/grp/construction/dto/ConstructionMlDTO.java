package com.gg.grp.construction.dto;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 9:49
 * @description:
 * @version: v1.0
 */
@Data
public class ConstructionMlDTO {

    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 公司代码
     */
    private String gsdm;

    /**
     * 会计年度
     */
    private String kjnd;

    /**
     * 单据编号
     */
    private String djbh;

    /**
     * 项目编号
     */
    private String xmbh;

    /**
     * 项目名称
     */
    private String xmmc;

    /**
     * 相关执行预算
     */
    private BigDecimal xmzxys;

    /**
     * 相关执行预算金额大写
     */
    private String xmzxysJedx;

    /**
     * 项目采购总金额
     */
    private BigDecimal xmcgzje;

    /**
     * 项目采购总金额金额大写
     */
    private String xmcgzjeJedx;

    /**
     * 填报人代码
     */
    private String tbrdm;

    /**
     * 填报人名称
     */
    private String tbrmc;

    /**
     * 填报年度
     */
    private String tbnd;

    /**
     * 填报部门代码
     */
    private String tbbmdm;

    /**
     * 填报部门名称
     */
    private String tbbmmc;

    /**
     * 备注
     */
    private String remark;

    /**
     * 送审人ID
     */
    private String ssrid;

    /**
     * 送审人名称
     */
    private String ssrmc;

    /**
     * 送审日期
     */
    private LocalDateTime ssrq;

    /**
     * 审核流程码
     */
    private String flowCode;

    /**
     * 当前审核节点
     */
    private Integer currentShjd;

    /**
     * 下一审核节点
     */
    private Integer nextShjd;

    /**
     * 审核人ID
     */
    private String shrid;

    /**
     * 审核人名称
     */
    private String shrmc;

    /**
     * 审核日期
     */
    private LocalDateTime shrq;

    /**
     * 审核状态
     */
    private Integer shzt;

    /**
     * 创建人ID
     */
    private String createPeopleId;

    /**
     * 创建人名称
     */
    private String createPeopleName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人ID
     */
    private String updatePeopleId;

    /**
     * 修改人名称
     */
    private String updatePeopleName;

    /**
     *  修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 是否删除
     */
    private Boolean del;

    /**
     * 删除人ID
     */
    private String delPeopleId;

    /**
     * 删除人名称
     */
    private String delPeopleName;

    /**
     * 删除时间
     */
    private LocalDateTime delPeopleTime;

    /**
     * 资金计划预算
     */
    private BigDecimal zjjhys;

}
