package com.gg.grp.projectBaseConfig.model.dto;

import com.gg.grp.base.page.PageParams;
import com.gg.grp.projectBaseConfig.model.pojo.PmsMilestone;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;

/**
 * 里程碑信息DTO
 *
 * @author shan
 * @date 2025-11-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "里程碑信息查询对象")
public class PmsMilestoneDTO extends PageParams<PmsMilestone> {

    @Schema(description = "里程碑ID")
    private Long milestoneId;

    @Schema(description = "会计年度")
    private String kjnd;

    @Schema(description = "公司/机构代码")
    private String gsdm;

    @Schema(description = "里程碑编号", required = true)
    @NotBlank(message = "里程碑编号不能为空")
    private String milestoneCode;

    @Schema(description = "状态名称", required = true)
    @NotBlank(message = "状态名称不能为空")
    private String statusName;

    @Schema(description = "里程碑描述")
    private String milestoneDesc;
}




