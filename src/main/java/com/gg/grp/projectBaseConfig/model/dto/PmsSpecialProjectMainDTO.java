package com.gg.grp.projectBaseConfig.model.dto;

import com.gg.grp.base.page.PageParams;
import com.gg.grp.projectBaseConfig.model.pojo.PmsSpecialProjectMain;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * 专项维护DTO
 * 
 * @author shan
 * @date 2025-11-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "专项维护查询对象")
public class PmsSpecialProjectMainDTO extends PageParams<PmsSpecialProjectMain> {

    @Schema(description = "主键ID")
    private String specialProjectMainId;

    @Schema(description = "公司/机构代码")
    private String gsdm;

    @Schema(description = "会计年度")
    private String kjnd;

    @Schema(description = "专项编号")
    @NotBlank(message = "专项编号不能为空")
    private String code;

    @Schema(description = "专项名称")
    @NotBlank(message = "专项名称不能为空")
    private String name;

    @Schema(description = "专项类型配置列表")
    private List<PmsSpecialProjectTypeDTO> pmsSpecialProjectTypeDTOList;

}

