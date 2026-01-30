// ThirdIndicatorDTO.java
package com.gg.grp.performance.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "三级指标数据传输对象")
public class ThirdIndicatorDTO {
    @Schema(description = "三级指标")
    private String thirdIndicator;         // 三级指标
    
    @Schema(description = "指标符号")
    private String indicatorSymbol;        // 指标符号
    
    @Schema(description = "指标值")
    private String indicatorValue;         // 指标值
    
    @Schema(description = "指标单位")
    private String indicatorUnit;          // 指标单位
    
    @Schema(description = "指标描述")
    private String indicatorDesc;          // 指标描述
    
    @Schema(description = "是否标星")
    private Boolean isStar;                // 是否标星
}



