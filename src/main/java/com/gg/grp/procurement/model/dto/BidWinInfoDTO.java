package com.gg.grp.procurement.model.dto;

import com.gg.grp.base.page.PageParams;
import com.gg.grp.procurement.model.pojo.BidWinInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 中标信息录入表DTO
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "中标信息录入表查询对象")
public class BidWinInfoDTO extends PageParams<BidWinInfo> {

    @Schema(description = "主键ID")
    private Long winId;

    @Schema(description = "单据编号")
    private String djbh;

    @Schema(description = "会计年度")
    private String kjnd;

    @Schema(description = "公司/机构代码")
    private String gsdm;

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

    @Schema(description = "开标日期（格式：yyyy-MM-dd）")
    private String kbrq;

    @Schema(description = "开标地点")
    private String kbdd;

    @Schema(description = "中标单位")
    private String zbdw;

    @Schema(description = "中标金额（元）")
    private BigDecimal zbje;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "关键字")
    private String keyword;
}


