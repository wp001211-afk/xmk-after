package com.gg.grp.projectLife.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
@Schema(description = "项目合同信息")
@Data
public class ProjectContractVO {
    @Schema(description = "合同编号")
    private String htbh;

    @Schema(description = "付款方式代码")
    private String fkfsdm;

    @Schema(description = "付款方式名称")
    private String fkfsmc;

    @Schema(description = "合同金额")
    private BigDecimal htje;

    @Schema(description = "质保期限")
    private String zbqx;

    @Schema(description = "质保金额")
    private BigDecimal zbje;

    @Schema(description = "签约单位")
    private String qydw;

    @Schema(description = "签约方联系电话")
    private String qyfTel;

    @Schema(description = "采购方案名称")
    private String cgfamc;
}
