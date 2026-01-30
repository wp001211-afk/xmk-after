// IndicatorResponseDTO.java
package com.gg.grp.performance.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.util.List;

@Data
@Schema(description = "指标响应数据传输对象")
public class IndicatorResponseDTO {
    @Schema(description = "查询的二级指标名称")
    private String secondIndicator;        // 查询的二级指标名称
    
    @Schema(description = "三级指标数量")
    private Integer count;                 // 三级指标数量
    
    @Schema(description = "三级指标列表")
    private List<ThirdIndicatorDTO> thirdIndicators; // 三级指标列表
}