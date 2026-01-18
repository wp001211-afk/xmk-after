package com.gg.grp.acceptance.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author: WangPeng
 * @createTime: 2026/01/17 16:34
 * @description:
 * @version: v1.0
 */
/**
 * 预验收申请单目录表
 */
@Schema(description="预验收申请单目录表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "JSXMK.ACCEPTANCE_ADVANCE_APPLY_ML")
public class AcceptanceAdvanceApplyMlEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
    private Long id;

    /**
     * 公司代码
     */
    @TableField(value = "GSDM")
    private String gsdm;

    /**
     * 会计年度
     */
    @TableField(value = "KJND")
    private String kjnd;

    /**
     * 单据编号
     */
    @TableField(value = "DJBH")
    private String djbh;

    /**
     * 项目编号
     */
    @TableField(value = "XMBH")
    private String xmbh;

    /**
     * 项目名称
     */
    @TableField(value = "XMMC")
    private String xmmc;

    /**
     * 采购方案编号
     */
    @TableField(value = "CGFABH")
    private String cgfabh;

    /**
     * 采购方案名称
     */
    @TableField(value = "CGFAMC")
    private String cgfamc;

    /**
     * 合同金额
     */
    @TableField(value = "HTJE")
    private BigDecimal htje;

    /**
     * 合同金额大写
     */
    @TableField(value = "HTJE_JEDX")
    private String htjeJedx;

    /**
     * 是否有加密狗
     */
    @TableField(value = "IS_ENCRYPTION_DOG")
    private Boolean isEncryptionDog;

    /**
     * 审核状态
     */
    @TableField(value = "SHZT")
    private Integer shzt;

    /**
     * 填报人代码
     */
    @TableField(value = "TBRDM")
    private String tbrdm;

    /**
     * 填报人名称
     */
    @TableField(value = "TBRMC")
    private String tbrmc;

    /**
     * 填报名称
     */
    @TableField(value = "TBND")
    private String tbnd;

    /**
     * 填报部门代码
     */
    @TableField(value = "TBBMDM")
    private String tbbmdm;

    /**
     * 填报部门名称
     */
    @TableField(value = "TBBMMC")
    private String tbbmmc;

    /**
     * 送审人ID
     */
    @TableField(value = "SSRID")
    private String ssrid;

    /**
     * 送审人名称
     */
    @TableField(value = "SSRMC")
    private String ssrmc;

    /**
     * 送审日期
     */
    @TableField(value = "SSRQ")
    private LocalDateTime ssrq;

    /**
     * 审核流程代码
     */
    @TableField(value = "FLOW_CODE")
    private String flowCode;

    /**
     * 当前审核节点
     */
    @TableField(value = "CURRENT_SHJD")
    private Integer currentShjd;

    /**
     * 下一审核节点
     */
    @TableField(value = "NEXT_SHJD")
    private Integer nextShjd;

    /**
     * 审核人ID
     */
    @TableField(value = "SHRID")
    private String shrid;

    /**
     * 审核人名称
     */
    @TableField(value = "SHRMC")
    private String shrmc;

    /**
     * 审核日期
     */
    @TableField(value = "SHRQ")
    private LocalDateTime shrq;

    /**
     * 创建人ID
     */
    @TableField(value = "CREATE_PEOPLE_ID")
    private String createPeopleId;

    /**
     * 创建人名称
     */
    @TableField(value = "CREATE_PEOPLE_NAME")
    private String createPeopleName;

    /**
     * 创建时间
     */
    @TableField(value = "CREATE_TIME")
    private LocalDateTime createTime;

    /**
     * 修改人ID
     */
    @TableField(value = "UPDATE_PEOPLE_ID")
    private String updatePeopleId;

    /**
     * 修改人名称
     */
    @TableField(value = "UPDATE_PEOPLE_NAME")
    private String updatePeopleName;

    /**
     * 修改时间
     */
    @TableField(value = "UPDATE_TIME")
    private LocalDateTime updateTime;

    /**
     * 是否删除（0未删除 1已删除）
     */
    @TableField(value = "DEL")
    private Boolean del;

    /**
     * 删除人ID
     */
    @TableField(value = "DEL_PEOPLE_ID")
    private String delPeopleId;

    /**
     * 删除人名称
     */
    @TableField(value = "DEL_PEOPLE_NAME")
    private String delPeopleName;

    /**
     * 删除时间
     */
    @TableField(value = "DEL_TIME")
    private LocalDateTime delTime;

    /**
     * 备注
     */
    @TableField(value = "REMARK")
    private String remark;

    /**
     * 合同编号
     */
    @TableField(value = "HTBH")
    private String htbh;
}