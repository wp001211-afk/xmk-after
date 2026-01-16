package com.gg.grp.base.model.Entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 项目模板文件维护
 * </p>
 *
 * @author cmr
 * @since 2026-01-16
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("PROJECT_TEMPLATE")
@Schema(types = "ProjectTemplate对象", description="项目模板文件维护")
public class ProjectTemplate  implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键id")
    @TableId(value = "ID", type = IdType.ASSIGN_ID)
    private Long id;

    @Schema(description = "项目名称")
    @TableField("PROJECT_NAME")
    private String projectName;

    @TableField("PROJECT_DOMAIN ")
    private String projectDomain ;

    @TableField("CREATE_TIME ")
    private LocalDateTime createTime ;

    @TableField("UPDATE_TIME ")
    private LocalDateTime updateTime ;

    @Schema(description = "是否删除")
    @TableField("DEL")
    private String del;

    @Schema(description = "会计年度")
    @TableField("KJND")
    private String kjnd;
}
