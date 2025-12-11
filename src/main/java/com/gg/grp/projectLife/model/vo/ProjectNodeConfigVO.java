package com.gg.grp.projectLife.model.vo;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(name="ProjectNodeConfigVO对象", description="项目节点配置视图对象")
public class ProjectNodeConfigVO {

    @Schema(description = "节点配置ID")
    @JSONField(name = "id")
    private Long id;

    @Schema(description = "配置ID")
    @JSONField(name = "configId")
    private Long configId;

    @Schema(description = "节点名称")
    @JSONField(name = "nodeName")
    private String nodeName;

    @Schema(description = "节点编码")
    @JSONField(name = "nodeCode")
    private String nodeCode;

    @Schema(description = "节点描述")
    @JSONField(name = "nodeDesc")
    private String nodeDesc;

    @Schema(description = "节点顺序")
    @JSONField(name = "nodeOrder")
    private Integer nodeOrder;

    @Schema(description = "阶段编码")
    @JSONField(name = "phaseCode")
    private String phaseCode;

    @Schema(description = "是否必需(1=必需, 0=非必需)")
    @JSONField(name = "isRequired")
    private Integer isRequired;

    @Schema(description = "是否激活(1=激活, 0=禁用)")
    @JSONField(name = "isActive")
    private Integer isActive;

    @Schema(description = "创建人")
    @JSONField(name = "createdBy")
    private String createdBy;

    @Schema(description = "更新人")
    @JSONField(name = "updatedBy")
    private String updatedBy;

    @Schema(description = "版本号")
    @JSONField(name = "versionNo")
    private Long versionNo;
}
