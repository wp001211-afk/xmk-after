package com.gg.grp.projectLife.model.pojo;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

/**
 * <p>
 * 项目阶段表
 * </p>
 *
 * @author cmr
 * @since 2025-12-08
 */
@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@TableName("PROJECT_LIFECYCLE_MAPPING")
@Schema($schema = "ProjectLifecycleMapping对象")
@Builder
public class ProjectLifecycleMapping implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema($schema = "主键")
    @TableId(value = "ID", type = IdType.ASSIGN_ID)
    private Long id;

    @Schema($schema = "项目id")
    @TableField("PROJECT_ID")
    private Long projectId;

    @Schema($schema = "父阶段节点")
    @TableField("PARENT_STAGE_ID")
    private Long parentStageId;

    @Schema($schema = "阶段编码-可以存放阶段的service名称")
    @TableField("STAGE_CODE")
    private String stageCode;

    @Schema($schema = "阶段名称")
    @TableField("STAGE_NAME")
    private String stageName;

    @Schema($schema = "阶段表名-可以存放阶段的service名称")
    @TableField("MODULE_TABLE")
    private String moduleTable;

    @Schema($schema = "阶段主键")
    @TableField("MODULE_PK")
    private String modulePk;

    @Schema($schema = "阶段主键id")
    @TableField("MODULE_ID")
    private Long moduleId;

    @Schema($schema = "阶段状态")
    @TableField("STATUS")
    private String status;

    @Schema($schema = "开始时间")
    @TableField("START_TIME")
    private LocalDateTime startTime;

    @Schema($schema = "结束时间")
    @TableField("END_TIME")
    private LocalDateTime endTime;

    @Schema($schema = "排序顺序")
    @TableField("SORT_ORDER")
    private Double sortOrder;

    @Schema($schema = "创建时间")
    @TableField("CREATE_TIME")
    private LocalDateTime createTime;

    @Schema($schema = "阶段编号")
    @TableField("MODULE_BH")
    private String moduleBh;

    @Schema($schema = "GSDM")
    @TableField("GSDM")
    private String gsdm;

    @Schema($schema = "KJND")
    @TableField("KJND")
    private String kjnd;

    @Schema($schema = "项目编号")
    @TableField("PROJECT_BH")
    private String projectBh;

    @Schema($schema = "当前阶段所在的lcat")
    @TableField("LCZT")
    private String lczt;

    @Schema($schema = "预计时间")
    @TableField("YJSJ")
    private LocalDateTime yjsj;

    @Schema($schema = "实际完成时间")
    @TableField("SJWCSJ")
    private LocalDateTime sjwcsj;

}
