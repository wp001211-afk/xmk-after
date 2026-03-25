package com.gg.grp.construction.model;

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
 * @createTime: 2026/03/24 8:45
 * @description:
 * @version: v1.0
 */
/**
 * 建设——合同明细表
 */
@Schema(description="建设——合同明细表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "CONSTRUCTION_HTMX")
public class ConstructionHtmxEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
    @Schema(description="主键ID")
    private Long id;

    /**
     * 公司代码
     */
    @TableField(value = "GSDM")
    @Schema(description="公司代码")
    private String gsdm;

    /**
     * 会计年度
     */
    @TableField(value = "KJND")
    @Schema(description="会计年度")
    private String kjnd;

    /**
     * 单据编号
     */
    @TableField(value = "DJBH")
    @Schema(description="单据编号")
    private String djbh;

    /**
     * 合同编号
     */
    @TableField(value = "HTBH")
    @Schema(description="合同编号")
    private String htbh;

    /**
     * 合同金额
     */
    @TableField(value = "HTJE")
    @Schema(description="合同金额")
    private BigDecimal htje;

    /**
     * 合同金额大写
     */
    @TableField(value = "HTJE_DX")
    @Schema(description="合同金额大写")
    private String htjeDx;

    /**
     * 创建人ID
     */
    @TableField(value = "CREATE_PEOPLE_ID")
    @Schema(description="创建人ID")
    private String createPeopleId;

    /**
     * 创建人名称
     */
    @TableField(value = "CREATE_PEOPLE_NAME")
    @Schema(description="创建人名称")
    private String createPeopleName;

    /**
     * 创建时间
     */
    @TableField(value = "CREATE_TIME")
    @Schema(description="创建时间")
    private LocalDateTime createTime;

    /**
     * 修改人ID
     */
    @TableField(value = "UPDATE_PEOPLE_ID")
    @Schema(description="修改人ID")
    private String updatePeopleId;

    /**
     * 修改人名称
     */
    @TableField(value = "UPDATE_PEOPLE_NAME")
    @Schema(description="修改人名称")
    private String updatePeopleName;

    /**
     * 修改时间
     */
    @TableField(value = "UPDATE_TIME")
    @Schema(description="修改时间")
    private LocalDateTime updateTime;

    /**
     * 删除人ID
     */
    @TableField(value = "DEL_PEOPLE_ID")
    @Schema(description="删除人ID")
    private String delPeopleId;

    /**
     * 删除人名称
     */
    @TableField(value = "DEL_PEOPLE_NAME")
    @Schema(description="删除人名称")
    private String delPeopleName;

    /**
     * 删除时间
     */
    @TableField(value = "DEL_TIME")
    @Schema(description="删除时间")
    private LocalDateTime delTime;

    /**
     * 是否删除
     */
    @TableField(value = "DEL")
    @Schema(description="是否删除")
    private Boolean del;

    /**
     * 行号
     */
    @TableField(value = "XH")
    @Schema(description="序号")
    private Integer xh;
}