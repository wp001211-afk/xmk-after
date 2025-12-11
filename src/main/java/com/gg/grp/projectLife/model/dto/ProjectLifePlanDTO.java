package com.gg.grp.projectLife.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(name = "ProjectLifePlanDTO对象", description = "项目生命周期计划传输对象")
public class ProjectLifePlanDTO {

    @Schema(description = "主键")
    private Long id;

    @Schema(description = "阶段主键")
    private Long projectLifeId;

    @Schema(description = "开始日期")
    private LocalDateTime beginDate;

    @Schema(description = "结束日期")
    private LocalDateTime endDate;

    @Schema(description = "内容")
    private String nr;

    @Schema(description = "填表人代码")
    private String tbrdm;

    @Schema(description = "填表人id")
    private String tbrmc;

    @Schema(description = "模块id")
    private BigDecimal moduleId;

    @Schema(description = "模块编号")
    private String moduleBh;
}
