package com.gg.grp.check.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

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
public class CirculationRecipientsVO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @Schema(description="主键ID")
    private Long id;

    /**
     * 公司代码
     */
    @Schema(description="公司代码")
    private String gsdm;

    /**
     * 会计年度
     */
    @Schema(description="会计年度")
    private String kjnd;

    /**
     * 关联知会记录表ID
     */
    @Schema(description="关联知会记录表ID")
    private Long circulationId;

    /**
     * 知会信息接收人ID
     */
    @Schema(description="知会信息接收人ID")
    private String cyjsrid;

    /**
     * 知会信息查看阅读时间
     */
    @Schema(description="知会信息查看阅读时间")
    private LocalDateTime readTime;

    /**
     * 知会反馈意见
     */
    @Schema(description="知会反馈意见")
    private String cyyj;

    /**
     * 是否已读
     */
    @Schema(description="是否已读")
    private String isRead;

    /**
     * 是否关注后续审核流程
     */
    @Schema(description="是否关注后续审核流程")
    private String isFollow;

    /**
     * 创建时间
     */
    @Schema(description="创建时间")
    private LocalDateTime createTime;
}