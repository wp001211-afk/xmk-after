package com.gg.grp.projectLife.model.vo;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(name="ProjectConfigVO对象", description="项目配置视图对象")
public class ProjectConfigVO {

    @Schema(description = "配置ID")
    @JSONField(name = "id")
    private Long id;

    @Schema(description = "配置名称")
    @JSONField(name = "configName")
    private String configName;

    @Schema(description = "配置编码")
    @JSONField(name = "configCode")
    private String configCode;

    @Schema(description = "配置描述")
    @JSONField(name = "configDesc")
    private String configDesc;

    @Schema(description = "是否激活(1=激活, 0=禁用)")
    @JSONField(name = "isActive")
    private Integer isActive;

    @JSONField(name = "projectNodeConfigVOList")
    private List<ProjectNodeConfigVO> projectNodeConfigVOList;
}
