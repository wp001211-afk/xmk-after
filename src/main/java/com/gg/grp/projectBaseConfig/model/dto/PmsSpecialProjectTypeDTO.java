package com.gg.grp.projectBaseConfig.model.dto;

import com.gg.grp.base.page.PageParams;
import com.gg.grp.projectBaseConfig.model.pojo.PmsSpecialProjectType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;

/**
 * 专项类型配置DTO
 * 
 * @author shan
 * @date 2025-11-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "专项类型配置查询对象")
public class PmsSpecialProjectTypeDTO extends PageParams<PmsSpecialProjectType> {

    @Schema(description = "主键ID")
    private String specialProjectTypeId;
    
    @Schema(description = "公司/机构代码")
    private String gsdm;

    @Schema(description = "会计年度")
    private String kjnd;

    @Schema(description = "关联专项维护主表ID")
    private String specialProjectId;

    @Schema(description = "类型编码", required = true)
    @NotBlank(message = "类型编码不能为空")
    private String code;

    @Schema(description = "类型名称", required = true)
    @NotBlank(message = "类型名称不能为空")
    private String name;
}

