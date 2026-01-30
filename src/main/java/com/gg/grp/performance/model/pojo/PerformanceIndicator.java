// PerformanceIndicator.java
package com.gg.grp.performance.model.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.data.annotation.Id;

@TableName(value = "performance_indicator")
@Data
@Schema(description = "绩效指标实体")
public class PerformanceIndicator {
    @TableId(value = "ID")
    @Schema(description = "指标ID")
    private Long id;
    
    @TableField(value = "first_category")
    @Schema(description = "一级分类")
    private String firstCategory;          // 一级分类
    
    @TableField(value = "second_category")
    @Schema(description = "二级分类")
    private String secondCategory;         // 二级分类
    
    @TableField(value = "first_indicator")
    @Schema(description = "一级指标")
    private String firstIndicator;         // 一级指标
    
    @TableField(value = "second_indicator")
    @Schema(description = "二级指标")
    private String secondIndicator;        // 二级指标
    
    @TableField(value = "third_indicator")
    @Schema(description = "三级指标")
    private String thirdIndicator;         // 三级指标
    
    @TableField(value = "indicator_symbol")
    @Schema(description = "指标符号")
    private String indicatorSymbol;        // 指标符号
    
    @TableField(value = "indicator_value")
    @Schema(description = "指标值")
    private String indicatorValue;         // 指标值
    
    @TableField(value = "indicator_unit")
    @Schema(description = "指标单位")
    private String indicatorUnit;          // 指标单位
    
    @TableField(value = "indicator_desc")
    @Schema(description = "指标描述")
    private String indicatorDesc;          // 指标描述
    
    @TableField(value = "is_star")
    @Schema(description = "是否标星（★）")
    private Boolean isStar;                // 是否标星（★）
}