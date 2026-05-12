package com.gg.grp.project.vo;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 项目统计图表项
 */
@Data
public class ProjectStatisticsChartItemVO {

    @JSONField(name = "name")
    @Schema(description = "名称")
    private String name;

    @JSONField(name = "value")
    @Schema(description = "数值")
    private BigDecimal value;

    @JSONField(name = "rate")
    @Schema(description = "比例")
    private String rate;

    public ProjectStatisticsChartItemVO() {
    }

    public ProjectStatisticsChartItemVO(String name, BigDecimal value, String rate) {
        this.name = name;
        this.value = value;
        this.rate = rate;
    }
}
