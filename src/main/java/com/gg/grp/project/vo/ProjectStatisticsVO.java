package com.gg.grp.project.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author: shan
 * @createTime: 2025/11/19 15:20
 * @description:
 * @version: v1.0
 */
@Data
public class ProjectStatisticsVO {

    @Schema(description = "项目名称")
    private String projectName;
    @Schema(description = "专项名称代码")
    private String specialProjectCode;

    @Schema(description = "专项名称")
    private String specialProjectName;
    
    @Schema(description = "年度")
    private String kjnd;

    @Schema(description = "项目类型代码")
    private String projectTypeCode;

    @Schema(description = "项目类型")
    private String projectType;
    
    @Schema(description = "预立项项目数")
    private Integer preApprovedCount;
    
    @Schema(description = "未申报项目数")
    private Integer notAppliedCount;
    
    @Schema(description = "剩余时间（天）")
    private String remainingDays;
    
    @Schema(description = "进度百分比")
    private String progressPercent;

    @Schema(description = "操作状态（开启/关闭）")
    private String operation;

    @Schema(description = "计划外项目申报（开启/关闭）")
    private String planOutsideApply;
    
    @Schema(description = "申报开始日期")
    private String applyStartDate;
    
    @Schema(description = "申报截止日期")
    private String applyEndDate;
}
