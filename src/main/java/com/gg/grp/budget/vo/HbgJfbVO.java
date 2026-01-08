package com.gg.grp.budget.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 预算经费明细表——（与项目明细对应）
 * @TableName HBG_JFB
 */
@TableName(value ="HBG_JFB")
@Data
public class HbgJfbVO {
    /**
     * 主键ID
     */
    @JSONField(name = "uid")
    @Schema(description = "主键ID")
    private Long id;

//    /**
//     * 公司代码
//     */
//    private String gsdm;
//
//    /**
//     * 会计年度
//     */
//    private String kjnd;

    /**
     * 项目编号
     */
    @JSONField(name = "xmbh")
    @Schema(description = "项目编号")
    private String xmbh;

    /**
     * 预算编号
     */
    @JSONField(name = "ysbh")
    @Schema(description = "预算编号")
    private String djbh;

    /**
     * 序号
     */
    @JSONField(name = "xh")
    @Schema(description = "序号")
    private Long xh;

    /**
     * 业务内容
     */
    @JSONField(name = "ywnr")
    @Schema(description = "业务内容")
    private String ywnr;

    /**
     * 经济科目代码
     */
    @JSONField(name = "jjkmdm")
    @Schema(description = "经济科目代码")
    private String jjkmdm;

    /**
     * 经济科目名称
     */
    @JSONField(name = "jjkmmc")
    @Schema(description = "经济科目名称")
    private String jjkmmc;

    /**
     * 标准（元）
     */
    @JSONField(name = "standard")
    @Schema(description = "标准（元）")
    private BigDecimal standard;

    /**
     * 计量单位1
     */
    @JSONField(name = "jldw1")
    @Schema(description = "计量单位1")
    private String jldw1;

    /**
     * 数量1
     */
    @JSONField(name = "number1")
    @Schema(description = "数量1")
    private BigDecimal number1;

    /**
     * 计量单位2
     */
    @JSONField(name = "jldw2")
    @Schema(description = "计量单位2")
    private String jldw2;

    /**
     * 数量2
     */
    @JSONField(name = "number2")
    @Schema(description = "数量2")
    private BigDecimal number2;

    /**
     * 预算数（=标准*数量1*数量2）
     */
    @JSONField(name = "yss")
    @Schema(description = "预算数（=标准*数量1*数量2）")
    private BigDecimal yss;

    /**
     * 子项目代码
     */
    @JSONField(name = "zxmdm")
    @Schema(description = "子项目代码")
    private String zxmdm;

    /**
     * 子项目名称
     */
    @JSONField(name = "zxmmc")
    @Schema(description = "子项目名称")
    private String zxmmc;

    /**
     * 申报金额
     */
    @JSONField(name = "sbje")
    @Schema(description = "申报金额")
    private BigDecimal sbje;

    /**
     * 批复金额
     */
    @JSONField(name = "pfje")
    @Schema(description = "批复金额")
    private BigDecimal pfje;

    /**
     * 财政项目代码
     */
    @JSONField(name = "czxmdm")
    @Schema(description = "财政项目代码")
    private String czxmdm;

    /**
     * 财政项目名称
     */
    @JSONField(name = "czxmmc")
    @Schema(description = "财政项目名称")
    private String czxmmc;

    /**
     * 资金来源代码
     */
    @JSONField(name = "zjlydm")
    @Schema(description = "资金来源代码")
    private String zjlydm;

    /**
     * 资金来源名称
     */
    @JSONField(name = "zjlymc")
    @Schema(description = "资金来源名称")
    private String zjlymc;

    /**
     * 会计科目代码
     */
    @JSONField(name = "kjkmdm")
    @Schema(description = "会计科目代码")
    private String kjkmdm;

    /**
     * 会计科目名称
     */
    @JSONField(name = "kjkmmc")
    @Schema(description = "会计科目名称")
    private String kjkmmc;

    /**
     * 备注
     */
    @JSONField(name = "备注")
    @Schema(description = "备注")
    private String remark;

//    /**
//     * 创建人ID
//     */
//    private String createPeopleId;
//
//    /**
//     * 创建人名称
//     */
//    private String createPeopleName;
//
//    /**
//     * 创建时间
//     */
//    private LocalDateTime createTime;
//
//    /**
//     * 修改人ID
//     */
//    private String updatePeopleId;
//
//    /**
//     * 修改人名称
//     */
//    private String updatePeopleName;
//
//    /**
//     * 修改时间
//     */
//    private LocalDateTime updateTime;
//
//    /**
//     * 删除人ID
//     */
//    private String delPeopleId;
//
//    /**
//     * 删除人名称
//     */
//    private String delPeopleName;
//
//    /**
//     * 删除时间
//     */
//    private LocalDateTime delTime;
}