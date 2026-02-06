package com.gg.grp.budget.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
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
 * @createTime: 2026/02/04 17:51
 * @description:
 * @version: v1.0
 */

/**
 * 预算申请信息主表
 */
@Schema(description="预算申请信息主表")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class YssqMlDTO implements Serializable {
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
     * 预算申请单据编号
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
     * 项目申报时间
     */
    private LocalDateTime sbsj;

    /**
     * 专项代码
     */
    private String zxdm;

    /**
     * 专项名称
     */
    private String zxmc;

    /**
     * 专项类型代码
     */
    private String zxlxdm;

    /**
     * 专项类型名称
     */
    private String zxlxmc;

    /**
     * 申报人代码
     */
    private String tbrdm;

    /**
     * 申报人名称
     */
    private String tbrmc;

    /**
     * 申报部门代码
     */
    private String tbbmdm;

    /**
     * 申报部门名称
     */
    private String tbbmmc;

    /**
     * 建设参与部门代码
     */
    private String jscybmdm;

    /**
     * 建设参与部门名称
     */
    private String jscybmmc;

    /**
     * 项目负责人代码
     */
    private String xmfzrdm;

    /**
     * 项目负责人名称
     */
    private String xmfzrmc;

    /**
     * 项目负责人联系电话
     */
    private String xmfzrPhone;

    /**
     * 项目性质代码
     */
    private String xmxzdm;

    /**
     * 项目性质名称
     */
    private String xmxzmc;

    /**
     * 项目申报金额
     */
    private BigDecimal xmsbje;

    /**
     * 项目申报金额大写
     */
    private String xmsbjeJedx;

    /**
     * 预算申请金额
     */
    private BigDecimal yssqje;

    /**
     * 预算申请金额大学
     */
    private String yssqjeJedx;

    /**
     * 预算批复金额
     */
    private BigDecimal yspfje;

    /**
     * 预算批复金额大写
     */
    private String yspfjeJedx;

    /**
     * 项目开始时间
     */
    private LocalDateTime projectBeginTime;

    /**
     * 项目结束时间
     */
    private LocalDateTime projectEndTime;

    /**
     * 项目周期
     */
    private Integer xmzq;

    /**
     * 使用类型代码
     */
    private String sylxdm;

    /**
     * 使用类型名称
     */
    private String sylxmc;

    /**
     * 使用部门代码
     */
    private String sybmdm;

    /**
     * 使用部门名称
     */
    private String sybmmc;

    /**
     * 拟定系统管理员代码
     */
    private String ndxtglydm;

    /**
     * 拟定系统管理员名称
     */
    private String ndxtglymc;

    /**
     * 是否需要服务器
     */
    private String isNeedFwq;

    /**
     * 关联服务器
     */
    private String glfwq;

    /**
     * 预算申请时间
     */
    private LocalDateTime yssqsj;

    /**
     * 备注
     */
    private String remark;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    private Integer shzt;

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

    /**
     * 是否删除（0未删除 1删除）
     */
    private Boolean del;
}