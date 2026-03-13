package com.gg.grp.projectTag.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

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
public class UserTagVO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @JSONField(name = "tagId")
    @Schema(description="主键ID")
    private String id;

    /**
     * 标签名称
     */
    @Schema(description="标签名称")
    @JSONField(name = "tagName")
    private String tagName;

    /**
     * 创建用户ID（工号）
     */
    @Schema(description="创建用户ID（工号）")
    @JSONField(name = "userId")
    private String userId;

//    /**
//     * 创建时间
//     */
//    @Schema(description="创建时间")
//    @JSONField(name = "createTime")
//    private LocalDateTime createTime;
//
//    /**
//     * 更新时间
//     */
//    @Schema(description="更新时间")
//    @JSONField(name = "updateTime")
//    private LocalDateTime updateTime;

    /**
     * 备注
     */
    @Schema(description="备注")
    @JSONField(name = "remark")
    private String remark;
}