package com.gg.grp.projectLife.model.vo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Schema(name = "ProjectProcessVO对象", description = "项目生命周期中相关流程")
public class ProjectProcessVO {
    @Schema(description = "单据号")
    @JSONField(name = "djh")
    private String djh;


    @Schema(description = "流程名")
    @JSONField(name = "lcm")
    private String lcm;

    @Schema(description = "发起时间")
    @JSONField(name = "startTime")
    private LocalDateTime startTime;

    @Schema(description = "状态")
    @JSONField(name = "zt")
    private String zt;

    @JSONField(name = "zhaiYaoList")
    @Schema(description = "摘要列表")
    private JSONArray zhaiYaoList;
}
