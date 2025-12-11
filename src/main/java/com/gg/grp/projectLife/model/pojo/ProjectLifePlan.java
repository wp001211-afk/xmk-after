package com.gg.grp.projectLife.model.pojo;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 项目生命周期计划表
 * </p>
 *
 * @author cmr
 * @since 2025-12-08
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("PROJECT_LIFE_PLAN")
@Schema(name = "ProjectLifePlan对象", description = "项目生命周期计划表")
public class ProjectLifePlan implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @TableId(value = "ID", type = IdType.ASSIGN_ID)
    @TableField("ID")
    private Long id;

    @Schema(description = "阶段主键")
    @TableField("PROJECTLIFEID")
    private Long projectLifeId;

    @Schema(description = "开始日期")
    @TableField("BEGINDATE")
    private LocalDateTime beginDate;

    @Schema(description = "结束日期")
    @TableField("ENDDATE")
    private LocalDateTime endDate;

    @Schema(description = "内容")
    @TableField("NR")
    private String nr;

    @Schema(description = "填表人代码")
    @TableField("TBRDM")
    private String tbrdm;

    @Schema(description = "填表人id")
    @TableField("TBRMC")
    private String tbrmc;

    @Schema(description = "创建时间")
    @TableField("CREATE_TIME")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @TableField("UPDATE_TIME")
    private LocalDateTime updateTime;

    @Schema(description = "模块id")
    @TableField("MOULEID")
    private BigDecimal moduleId;

    @Schema(description = "模块编号")
    @TableField("MOULEBH")
    private String moduleBh;

}
