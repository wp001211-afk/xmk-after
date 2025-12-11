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
 * 项目节点配置表
 * </p>
 *
 * @author cmr
 * @since 2025-12-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("PROJECT_NODE_CONFIG")
@Schema(name="ProjectNodeConfig对象", description="项目节点配置表")
public class ProjectNodeConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "节点配置ID")
    @TableId(value = "ID", type = IdType.ASSIGN_ID)
    @TableField("ID")
    private Long id;

    @Schema(description = "配置ID")
    @TableField("CONFIG_ID")
    private Long configId;

    @Schema(description = "节点名称")
    @TableField("NODE_NAME")
    private String nodeName;

    @Schema(description = "节点编码")
    @TableField("NODE_CODE")
    private String nodeCode;

    @Schema(description = "节点描述")
    @TableField("NODE_DESC")
    private String nodeDesc;

    @Schema(description = "节点顺序")
    @TableField("NODE_ORDER")
    private Integer nodeOrder;

    @Schema(description = "阶段编码")
    @TableField("PHASE_CODE")
    private String phaseCode;

    @Schema(description = "是否必需(1=必需, 0=非必需)")
    @TableField("IS_REQUIRED")
    private Integer isRequired;

    @Schema(description = "是否激活(1=激活, 0=禁用)")
    @TableField("IS_ACTIVE")
    private Integer isActive;

    @Schema(description = "创建人")
    @TableField("CREATED_BY")
    private String createdBy;

    @Schema(description = "更新人")
    @TableField("UPDATED_BY")
    private String updatedBy;

    @Schema(description = "版本号")
    @TableField("VERSION_NO")
    private Long versionNo;

    @Schema(description = "更新时间")
    @TableField("UPDATE_TIME")
    private LocalDateTime updateTime;

    @Schema(description = "创建时间")
    @TableField("CREATE_TIME")
    private LocalDateTime createTime;
}
