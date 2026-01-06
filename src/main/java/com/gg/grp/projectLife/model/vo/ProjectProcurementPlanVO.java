package com.gg.grp.projectLife.model.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Schema(description = "项目采购方案")
public class ProjectProcurementPlanVO {

    @Schema(description = "采购方案编号")
    private String cgfabh;

    @Schema(description = "采购方案名称")
    private String cgfamc;

    @Schema(description = "采购金额")
    private BigDecimal cgMoney;

    @Schema(description = "采购类型名称")
    private String cglxdm;

    @Schema(description = "采购方案备注")
    private String cgfaRemark;

    @Schema(description = "采购类型名称")
    private String cglxmc;

    //附件相关

    @Schema(description = "下载地址")
    private String downloadUrl;

    @Schema(description = "预览地址")
    private String previewUrl;

    @Schema(description = "附件名称")
    private String fileName;


    @Schema(description = "采购意向公开连接")
    private String cgyxgklj;
}
