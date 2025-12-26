package com.gg.grp.projectLife.model.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.TableField;
import com.gg.grp.projectLife.model.pojo.ProjectLifePlan;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@Schema($schema = "项目周期节点展示对象")
@Builder
public class ProjectLifeNode {

    @Schema($schema = "主键")
    @JSONField(name = "id")
    private Long id;

    @Schema($schema = "项目id")
    @JSONField(name = "projectId")
    private Long projectId;

    @Schema($schema = "父阶段节点")
    @JSONField(name = "parentStageId")
    private Long parentStageId;

    @Schema($schema = "阶段编码-可以存放阶段的service名称")
    @JSONField(name = "stageCode")
    private String stageCode;

    @Schema($schema = "阶段名称")
    @JSONField(name = "stageName")
    private String stageName;

    @Schema($schema = "阶段表名-可以存放阶段的service名称")
    @JSONField(name = "moduleTable")
    private String moduleTable;

    @Schema($schema = "阶段主键")
    @JSONField(name = "modulePk")
    private String modulePk;

    @Schema($schema = "阶段主键id")
    @JSONField(name = "moduleId")
    private Long moduleId;

    @Schema($schema = "阶段状态")
    @JSONField(name = "status")
    private String status;

    @Schema($schema = "开始时间")
    @JSONField(name = "startTime")
    private LocalDateTime startTime;

    @Schema($schema = "结束时间")
    @JSONField(name = "endTime")
    private LocalDateTime endTime;

    @Schema($schema = "排序顺序")
    @JSONField(name = "sortOrder")
    private Double sortOrder;

//    @Schema($schema = "创建时间")
//    @JSONField(name = "createTime")
//    private LocalDateTime createTime;

    @Schema($schema = "阶段编号")
    @JSONField(name = "moduleBh")
    private String moduleBh;

    @Schema($schema = "项目编号")
    @TableField("PROJECT_BH")
    @JSONField(name = "projectBh")
    private String projectBh;

    @Schema($schema = "子节点")
    @JSONField(name = "children")
    private List<ProjectLifeNode> children;

    @Schema($schema = "计划")
    @JSONField(name = "plans")
    private List<ProjectLifePlanVO> plans;
}

