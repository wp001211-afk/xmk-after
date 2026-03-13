package com.gg.grp.check.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2026/03/13 16:03
 * @description:
 * @version: v1.0
 */
@Data
public class CirculationMsgVO {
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
     * 单据编号
     */
    @Schema(description="单据编号")
    private String djbh;

    private String billNO;

    /**
     * 流程名称
     */
    private String flowName;

    /**
     * 单据类型
     */
    @Schema(description="单据类型")
    private String djlx;

    /**
     * 发起人ID
     */
    @Schema(description="发起人ID")
    private String fqrid;

    /**
     * 发起时间
     */
    @Schema(description="发起时间")
    private LocalDateTime fqsj;

    /**
     * 发起附言
     */
    @Schema(description="发起附言")
    private String fqfy;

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
