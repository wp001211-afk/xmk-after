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
 * @createTime: 2026/02/25 9:30
 * @description:
 * @version: v1.0
 */
/**
 * 用户自定义标签表
 */
@Schema(description="用户自定义标签表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "JSXMK.T_USER_TAG")
public class UserTagEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
    @Schema(description="主键ID")
    private String id;

    /**
     * 标签名称
     */
    @TableField(value = "TAG_NAME")
    @Schema(description="标签名称")
    private String tagName;

    /**
     * 创建用户ID（工号）
     */
    @TableField(value = "USER_ID")
    @Schema(description="创建用户ID（工号）")
    private String userId;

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