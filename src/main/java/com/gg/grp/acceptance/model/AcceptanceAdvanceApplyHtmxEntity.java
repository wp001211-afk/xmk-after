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
 * @createTime: 2026/04/17 17:50
 * @description:
 * @version: v1.0
 */
/**
 * 预验收申请合同明细表
 */
@Schema(description="预验收申请合同明细表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "JSXMK.ACCEPTANCE_ADVANCE_APPLY_HTMX")
public class AcceptanceAdvanceApplyHtmxEntity implements Serializable {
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
     * 采购类型代码
     */
    @TableField(value = "CGLXDM")
    private String cglxdm;

    /**
     * 采购类型名称
     */
    @TableField(value = "CGLXMC")
    private String cglxmc;

    /**
     * 合同编号
     */
    @TableField(value = "HTBH")
    private String htbh;

    /**
     * 合同名称
     */
    @TableField(value = "HTMC")
    private String htmc;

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
     * 合同说明
     */
    @TableField(value = "HTSM")
    private String htsm;

    /**
     * 序号
     */
    @TableField(value = "XH")
    private Long xh;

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
     * 是否删除
     */
    @TableField(value = "DEL")
    private String del;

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
}