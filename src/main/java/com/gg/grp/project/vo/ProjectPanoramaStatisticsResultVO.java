package com.gg.grp.project.vo;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 全景统计项目接口返回结果
 */
@Data
public class ProjectPanoramaStatisticsResultVO {

    @JSONField(name = "total")
    @Schema(description = "总条数")
    private Long total;

    @JSONField(name = "list")
    @Schema(description = "分页列表")
    private List<ProjectPanoramaStatisticsVO> list;

    @JSONField(name = "summary")
    @Schema(description = "汇总合计")
    private ProjectPanoramaStatisticsVO summary;

    @JSONField(name = "charts")
    @Schema(description = "图表数据")
    private Map<String, List<ProjectStatisticsChartItemVO>> charts;
}
