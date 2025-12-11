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
 * 项目配置表
 * </p>
 *
 * @author cmr
 * @since 2025-12-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("PROJECT_CONFIG")
@Schema(name="ProjectConfig对象", description="项目配置表")
public class ProjectConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "配置ID")
    @TableId(value = "ID", type = IdType.ASSIGN_ID)
    @TableField("ID")
    private Long id;

    @Schema(description = "配置名称")
    @TableField("CONFIG_NAME")
    private String configName;

    @Schema(description = "配置编码")
    @TableField("CONFIG_CODE")
    private String configCode;

    @Schema(description = "配置描述")
    @TableField("CONFIG_DESC")
    private String configDesc;

    @Schema(description = "是否激活(1=激活, 0=禁用)")
    @TableField("IS_ACTIVE")
    private Integer isActive;

    @Schema(description = "创建人")
    @TableField("CREATED_BY")
    private String createdBy;

    @Schema(description = "更新人")
    @TableField("UPDATED_BY")
    private String updatedBy;

    @Schema(description = "版本号-扩展后续功能")
    @TableField("VERSION_NO")
    private Long versionNo;

    @Schema(description = "更新时间")
    @TableField("UPDATE_TIME")
    private LocalDateTime updateTime;

    @Schema(description = "创建时间")
    @TableField("CREATE_TIME")
    private LocalDateTime createTime;
}
