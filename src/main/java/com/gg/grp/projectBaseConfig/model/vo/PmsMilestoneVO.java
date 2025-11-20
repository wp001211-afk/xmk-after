package com.gg.grp.projectBaseConfig.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 里程碑信息VO
 *
 * @author shan
 * @date 2025-11-18
 */
@Data
@Schema(description = "里程碑信息返回对象")
public class PmsMilestoneVO {

    @Schema(description = "里程碑ID")
    private Long milestoneId;

    @Schema(description = "会计年度")
    private String kjnd;

    @Schema(description = "公司/机构代码")
    private String gsdm;

    @Schema(description = "里程碑编号")
    private String milestoneCode;

    @Schema(description = "状态名称")
    private String statusName;

    @Schema(description = "里程碑描述")
    private String milestoneDesc;
}




