package com.gg.grp.procurement.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 确认书下达表VO
 *
 * @author shan
 * @date 2025-11-12
 */
@Data
@Schema(description = "确认书下达表返回对象")
public class ConfirmationNoticeVO {

    @Schema(description = "主键ID")
    private Long confirmationId;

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

    @Schema(description = "采购方案编号")
    private String cgfabh;

    @Schema(description = "采购内容名称")
    private String cgnrmc;

    @Schema(description = "采购方案金额(元)")
    private BigDecimal cgfaje;

    @Schema(description = "确认书金额(元)")
    private BigDecimal qrsje;

    @Schema(description = "确认书编号")
    private String qrsbh;

    @Schema(description = "关联项目申购信息")
    private String glxmsgxx;

    @Schema(description = "确认书下达时间")
    private String xdsj;
}

