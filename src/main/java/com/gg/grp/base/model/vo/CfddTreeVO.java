package com.gg.grp.base.model.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(name = "CfddTreeVO", description = "存放地点树形结构VO")
public class CfddTreeVO {

    @Schema(description = "节点ID（字典明细代码）")
    private String id;

    @Schema(description = "节点标签（字典明细名称）")
    private String label;

    @Schema(description = "子节点列表")
    private List<CfddTreeVO> children;
} 