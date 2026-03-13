package com.gg.grp.projectTag.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author: WangPeng
 * @createTime: 2026/02/25 9:29
 * @description:
 * @version: v1.0
 */
/**
 * 标签项目表
 */
@Schema(description="标签项目表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "JSXMK.T_TAG_PROJECT")
public class TagProjectEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
    @Schema(description="主键ID")
    private String id;

    /**
     * 所属标签ID，外键到T_USER_TAG(ID)
     */
    @TableField(value = "TAG_ID")
    @Schema(description="所属标签ID，外键到T_USER_TAG(ID)")
    private String tagId;

    /**
     * 项目编号
     */
    @TableField(value = "PROJECT_ID")
    @Schema(description="项目编号")
    private String projectId;

    /**
     * 项目名称
     */
    @TableField(value = "PROJECT_NAME")
    @Schema(description="项目名称")
    private String projectName;

    /**
     * 排序序号
     */
    @TableField(value = "SORT_ORDER")
    @Schema(description="排序序号")
    private Integer sortOrder;

    /**
     * 创建时间
     */
    @TableField(value = "CREATE_TIME")
    @Schema(description="创建时间")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "UPDATE_TIME")
    @Schema(description="更新时间")
    private LocalDateTime updateTime;

    /**
     * 备注
     */
    @TableField(value = "REMARK")
    @Schema(description="备注")
    private String remark;
}