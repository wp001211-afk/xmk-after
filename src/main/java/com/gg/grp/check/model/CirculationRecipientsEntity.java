package com.gg.grp.check.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author: WangPeng
 * @createTime: 2026/03/06 11:07
 * @description:
 * @version: v1.0
 */
/**
 * 知会信息接收人表
 */
@Schema(description="知会信息接收人表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "JSXMK.CIRCULATION_RECIPIENTS")
public class CirculationRecipientsEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
    @Schema(description="主键ID")
    private Long id;

    /**
     * 公司代码
     */
    @TableField(value = "GSDM")
    @Schema(description="公司代码")
    private String gsdm;

    /**
     * 会计年度
     */
    @TableField(value = "KJND")
    @Schema(description="会计年度")
    private String kjnd;

    /**
     * 关联知会记录表ID
     */
    @TableField(value = "CIRCULATION_ID")
    @Schema(description="关联知会记录表ID")
    private Long circulationId;

    /**
     * 知会信息接收人ID
     */
    @TableField(value = "CYJSRID")
    @Schema(description="知会信息接收人ID")
    private String cyjsrid;

    /**
     * 知会信息查看阅读时间
     */
    @TableField(value = "READ_TIME")
    @Schema(description="知会信息查看阅读时间")
    private LocalDateTime readTime;

    /**
     * 知会反馈意见
     */
    @TableField(value = "CYYJ")
    @Schema(description="知会反馈意见")
    private String cyyj;

    /**
     * 是否已读
     */
    @TableField(value = "IS_READ")
    @Schema(description="是否已读")
    private String isRead;

    /**
     * 是否关注后续审核流程
     */
    @TableField(value = "IS_FOLLOW")
    @Schema(description="是否关注后续审核流程")
    private String isFollow;

    /**
     * 创建时间
     */
    @TableField(value = "CREATE_TIME")
    @Schema(description="创建时间")
    private LocalDateTime createTime;
}