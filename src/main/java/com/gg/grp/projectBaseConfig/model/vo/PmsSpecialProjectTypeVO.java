package com.gg.grp.projectBaseConfig.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 专项类型配置VO
 *
 * @author shan
 * @date 2025-11-12
 */
@Data
@Schema(description = "专项类型配置返回对象")
public class PmsSpecialProjectTypeVO {

    @Schema(description = "主键ID")
    private String specialProjectTypeId;

    @Schema(description = "公司/机构代码")
    private String gsdm;

    @Schema(description = "会计年度")
    private String kjnd;

    @Schema(description = "关联专项维护主表ID")
    private String specialProjectId;
    
    @Schema(description = "专项名称")
    private String specialProjectName;

    @Schema(description = "类型编码")
    private String code;

    @Schema(description = "类型名称")
    private String name;

}

