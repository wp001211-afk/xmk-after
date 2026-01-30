package com.gg.grp.projectLife.model.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
@Schema(description = "项目附件文档")
@Data
public class ProjectFildVO {

    /**
     * 附件名称(原始文件名)
     */
    @JsonProperty("fjmc")
    @Schema(description = "附件名称(原始文件名)")
    private String fjmc;


    /**
     * 下载地址
     */
    @JsonProperty("downloadUrl")
    @Schema(description = "下载地址")
    private String downloadUrl;

    /**
     * 预览地址
     */
    @JsonProperty("previewUrl")
    @Schema(description = "预览地址")
    private String previewUrl;

    /**
     * 录入人
     */
    @JsonProperty("lrr")
    @Schema(description = "录入人")
    private String lrr;

    /**
     * 录入日期
     */
    @JsonProperty("lrRq")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "录入日期")
    private Date lrRq;

    /**
     * 单据类型
     */
    @JsonProperty("djlx")
    @Schema(description = "单据类型")
    private String djlx;

    /**
     * 单据号
     */
    @JsonProperty("djh")
    @Schema(description = "单据号")
    private String djh;

    /**
     * 一级附件类型
     */
    @JSONField(name = "levelOneType")
    @Schema(description = "一级附件类型")
    private String levelOneType;

    /**
     * 二级附件分类
     */
    @JSONField(name = "levelTwoType")
    @Schema(description = "二级附件分类")
    private String levelTwoType;

    @JSONField(deserialize = false,serialize = false)
    private String fjlj;
}
