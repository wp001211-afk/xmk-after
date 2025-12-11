package com.gg.grp.procurement.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 中标信息录入表VO
 */
@Data
@Schema(description = "中标信息录入表返回对象")
public class BidWinInfoVO {

    @Schema(description = "主键ID")
    private Long winId;

    @Schema(description = "单据编号")
    private String djbh;

    @Schema(description = "项目编号")
    private String xmbh;

    @Schema(description = "项目名称")
    private String xmmc;

    @Schema(description = "标书编号")
    private String bsbh;

    @Schema(description = "采购方案编号")
    private String cgfabh;

    @Schema(description = "采购方案名称")
    private String cgfamc;

    @Schema(description = "采购金额（元）")
    private BigDecimal cgje;

    @Schema(description = "开标日期")
    private String kbrq;

    @Schema(description = "开标地点")
    private String kbdd;

    @Schema(description = "中标单位")
    private String zbdw;

    @Schema(description = "中标金额（元）")
    private BigDecimal zbje;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建人")
    private String createBy;

    @Schema(description = "创建时间")
    private String createTime;

    @Schema(description = "更新人")
    private String updateBy;

    @Schema(description = "更新时间")
    private String updateTime;
}


