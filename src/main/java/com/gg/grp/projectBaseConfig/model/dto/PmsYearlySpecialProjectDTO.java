package com.gg.grp.projectBaseConfig.model.dto;

import com.gg.grp.base.page.PageParams;
import com.gg.grp.projectBaseConfig.model.pojo.PmsYearlySpecialProject;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;

/**
 * 年度专项信息DTO
 * 
 * @author shan
 * @date 2025-11-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "年度专项信息查询对象")
public class PmsYearlySpecialProjectDTO extends PageParams<PmsYearlySpecialProject> {

    @Schema(description = "主键ID")
    private Long yearlySpecialProjectId;

    @Schema(description = "公司/机构代码")
    private String gsdm;

    @Schema(description = "会计年度")
    private String kjnd;

    @Schema(description = "专项代码")
//    @NotBlank(message = "专项代码不能为空")
    private String specialProjectCode;

    @Schema(description = "专项名称", required = true)
    @NotBlank(message = "专项名称不能为空")
    private String specialProjectName;

    @Schema(description = "类型代码")
//    @NotBlank(message = "类型代码不能为空")
    private String typeCode;

    @Schema(description = "类型名称", required = true)
    @NotBlank(message = "类型名称不能为空")
    private String typeName;

    @Schema(description = "项目编号")
    private String projectNumber;

    @Schema(description = "项目名称")
    private String projectName;

    @Schema(description = "预算总资金(元)")
    private BigDecimal budgetTotal;

    @Schema(description = "预算内资金(元)")
    private BigDecimal budgetInside;

    @Schema(description = "预算外资金(元)")
    private BigDecimal budgetOutside;

    @Schema(description = "开始日期（格式：YYYY-MM-DD）")
    private String startDate;

    @Schema(description = "截至日期（格式：YYYY-MM-DD）")
    private String endDate;

    @Schema(description = "操作状态（开启/关闭）")
    private String operation;

    @Schema(description = "计划外项目申报（开启/关闭）")
    private String planOutsideApply;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "关键字")
    private String keyword;
}

