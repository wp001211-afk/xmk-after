package com.gg.grp.projectLife.model.vo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(name = "ProjectLifePlanVO对象", description = "项目生命周期计划视图对象")
public class ProjectLifePlanVO {

    @Schema(description = "主键")
    @JSONField(name = "id")
    private Long id;

    @Schema(description = "阶段主键")
    @JSONField(name = "projectLifeId")
    private Long projectLifeId;

    @Schema(description = "开始日期")
    @JSONField(name = "beginDate")
    private LocalDateTime beginDate;

    @Schema(description = "结束日期")
    @JSONField(name = "endDate")
    private LocalDateTime endDate;

    @Schema(description = "内容")
    @JSONField(name = "nr")
    private String nr;

    @Schema(description = "填表人代码")
    @JSONField(name = "tbrdm")
    private String tbrdm;

    @Schema(description = "填表人id")
    @JSONField(name = "tbrmc")
    private String tbrmc;

    @Schema(description = "模块id")
    @JSONField(name = "moduleId")
    private BigDecimal moduleId;

    @Schema(description = "模块编号")
    @JSONField(name = "moduleBh")
    private String moduleBh;
}
