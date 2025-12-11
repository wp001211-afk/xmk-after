package com.gg.grp.projectLife.model.dto;

import java.math.BigDecimal;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.projectLife.model.vo.ProjectNodeConfigVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(name="ProjectConfigDTO对象", description="项目配置传输对象")
public class ProjectConfigDTO {

    @Schema(description = "配置ID")
    private Long id;

    @Schema(description = "配置名称")
    private String configName;

    @Schema(description = "配置编码")
    private String configCode;

    @Schema(description = "配置描述")
    private String configDesc;

    @Schema(description = "是否激活(1=激活, 0=禁用)")
    private Integer isActive;

    @JSONField(name = "projectNodeConfigDTOS")
    private List<ProjectNodeConfigDTO> projectNodeConfigDTOS;
}
