package com.gg.grp.budget.dto;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2026/03/27 14:29
 * @description:
 * @version: v1.0
 */
/**
 * 资金匹配项目目录表
 */
@Schema(description="资金匹配项目目录表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "JSXMK.FUND_MATCH_PROJECT_ML")
public class FundMatchProjectMlDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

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
     * 项目申报年度
     */
    private String sbnd;

    /**
     * 项目专项类型代码
     */
    private String zxlxdm;

    /**
     * 项目专项类型名称
     */
    private String zxlxmc;

    /**
     * 项目申报部门代码
     */
    private String sbbmdm;

    /**
     * 项目申报部门名称
     */
    private String sbbmmc;

    /**
     * 项目负责人代码
     */
    private String xmfzrdm;

    /**
     * 项目负责人名称
     */
    private String xmfzrmc;

    /**
     * 项目性质
     */
    private String xmxz;

    /**
     * 项目资金计划预算
     */
    private BigDecimal zjjhys;

    /**
     * 项目资金计划预算金额大写
     */
    private String zjjhysJedx;

    /**
     * 资金匹配金额
     */
    private BigDecimal zjppje;

    /**
     * 资金匹配金额大写
     */
    private String zjppjeJedx;

    /**
     * 备注
     */
    private String remark;

    /**
     * 审核状态
     */
    private Integer shzt;

    /**
     * 填报人代码
     */
    private String tbrdm;

    /**
     * 填报人名称
     */
    private String tbrmc;

    /**
     * 填报部门代码
     */
    private String tbbmdm;

    /**
     * 填报部门名称
     */
    private String tbbmmc;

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
     * 审核流程代码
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
     * 修改时间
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
    private LocalDateTime delTime;
}