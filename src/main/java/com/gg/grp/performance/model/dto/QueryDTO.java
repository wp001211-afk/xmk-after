// QueryDTO.java
package com.gg.grp.performance.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "查询条件数据传输对象")
public class QueryDTO {
    @Schema(description = "二级指标名称")
    private String secondIndicator;        // 二级指标名称
    
    @Schema(description = "是否只查询标星指标")
    private Boolean onlyStar = false;      // 是否只查询标星指标
}