package com.gg.grp.projectLife.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "项目招标信息")
@Data
public class ProjectTendersVO {
    @Schema(description = "单据编号")
    private String djbh;

    @Schema(description = "采购方案名称")
    private String cgfamc;

    @Schema(description = "开标时间")
    private LocalDateTime kbsj;

    @Schema(description = "开标地点")
    private String kbdd;

    @Schema(description = "中标单位")
    private String zbdw;

    @Schema(description = "采购金额（元）")
    private BigDecimal cgMoney;

    @Schema(description = "中标金额（元）")
    private BigDecimal zbje;

    @Schema(description = "开标结果")
    private String kbjg;
}