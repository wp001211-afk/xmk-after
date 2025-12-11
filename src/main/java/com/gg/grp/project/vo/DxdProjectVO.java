package com.gg.grp.project.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/09 9:42
 * @description: 待修订项目信息
 * @version: v1.0
 */
@Data
@Schema(description = "待修订项目信息")
public class DxdProjectVO {

    /**
     * 单据编号
     */
    @JSONField(name = "djbh")
    @Schema(description = "单据编号")
    private String djbh;
    /**
     * 项目编号
     */
    @JSONField(name = "xmbh")
    @Schema(description = "项目编号")
    private String xmbh;

    /**
     * 所属年份
     */
    @JSONField(name = "sbnd")
    @Schema(description = "所属年份")
    private String sbnd;

    /**
     * 项目名称
     */
    @JSONField(name = "xmmc")
    @Schema(description = "项目名称")
    private String xmmc;

    /**
     * 责任部门名称
     */
    @JSONField(name = "sybmmc")
    @Schema(description = "部门名称")
    private String sybmmc;

    /**
     * 项目负责人名称
     */
    @JSONField(name = "xmfzrmc")
    @Schema(description = "负责人名称")
    private String xmfzrmc;

    /**
     * 项目计划预算
     */
    @JSONField(name = "zjjhys")
    @Schema(description = "计划预算")
    private BigDecimal zjjhys;

    /**
     * 项目状态
     */
    @JSONField(name = "state",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    @Schema(description = "项目状态")
    private String state;

    /**
     * 申报时间就开始到付哈岁的
     */
    @JSONField(name ="sbsj")
    @Schema(description = "申报时间")
    private LocalDateTime sbsj;

    /**
     * 待定状态
     */
    @JSONField(name = "xdzt")
    @Schema(description = "修订状态")
    private String xdzt;
}
