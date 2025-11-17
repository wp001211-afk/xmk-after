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

    @Schema(description = "专项名称", required = true)
    @NotBlank(message = "专项名称不能为空")
    private String specialProjectName;

    @Schema(description = "类型名称", required = true)
    @NotBlank(message = "类型名称不能为空")
    private String typeName;

    @Schema(description = "预算总资金额")
    private BigDecimal budgetTotalAmount;

    @Schema(description = "预算内资金")
    private BigDecimal budgetInnerAmount;

    @Schema(description = "预算外资金")
    private BigDecimal budgetOuterAmount;

    @Schema(description = "项目编号")
    private String projectNumber;

    @Schema(description = "项目名称")
    private String projectName;
}

