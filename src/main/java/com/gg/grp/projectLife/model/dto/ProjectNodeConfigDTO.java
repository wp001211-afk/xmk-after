package com.gg.grp.projectLife.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(name="ProjectNodeConfigDTO对象", description="项目节点配置传输对象")
public class ProjectNodeConfigDTO {

    @Schema(description = "节点配置ID")
    private Long id;

    @Schema(description = "配置ID")
    private Long configId;

    @Schema(description = "节点名称")
    private String nodeName;

    @Schema(description = "节点编码")
    private String nodeCode;

    @Schema(description = "节点描述")
    private String nodeDesc;

    @Schema(description = "节点顺序")
    private Integer nodeOrder;

    @Schema(description = "阶段编码")
    private String phaseCode;

    @Schema(description = "是否必需(1=必需, 0=非必需)")
    private Integer isRequired;

    @Schema(description = "是否激活(1=激活, 0=禁用)")
    private Integer isActive;

    @Schema(description = "创建人")
    private String createdBy;

    @Schema(description = "更新人")
    private String updatedBy;

    @Schema(description = "版本号")
    private Long versionNo;
}
