package com.gg.grp.budget.vo;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 预算绩效指标表
 * @TableName HBG_YSJXZB
 */
@Data
public class HbgYsjxzbVO {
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
     * 一级指标代码
     */
    @JSONField(name = "firstIndexCode")
    @Schema(description = "一级指标代码")
    private String firstIndexCode;

    /**
     * 一级指标名称
     */
    @JSONField(name = "firstIndexName")
    @Schema(description = "一级指标名称")
    private String firstIndexName;

    /**
     * 二级指标代码
     */
    @JSONField(name = "secondIndexCode")
    @Schema(description = "二级指标代码")
    private String secondIndexCode;

    /**
     * 二级指标名称
     */
    @JSONField(name = "secondIndexName")
    @Schema(description = "二级指标名称")
    private String secondIndexName;

    /**
     * 指标名称
     */
    @JSONField(name = "zbmc")
    @Schema(description = "指标名称")
    private String zbmc;

    /**
     * 计算符号
     */
    @JSONField(name = "computeSign")
    @Schema(description = "计算符号")
    private String computeSign;

    /**
     * 指标值
     */
    @JSONField(name = "zbz")
    @Schema(description = "指标值")
    private String zbz;

    /**
     * 单位
     */
    @JSONField(name = "unit")
    @Schema(description = "单位")
    private String unit;

    /**
     * 权重
     */
    @JSONField(name = "quanZhong")
    @Schema(description = "权重")
    private String quanZhong;

    /**
     * 备注
     */
    @JSONField(name = "remark")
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