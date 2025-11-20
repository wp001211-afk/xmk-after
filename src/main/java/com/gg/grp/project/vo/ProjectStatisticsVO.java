package com.gg.grp.project.vo;

import lombok.Data;

/**
 * @author: shan
 * @createTime: 2025/11/19 15:20
 * @description:
 * @version: v1.0
 */
@Data
public class ProjectStatisticsVO {

    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 预立项项目数
     */
    private Integer preApprovedCount;
    /**
     * 申报中项目数
     */
    private Integer applyingCount;
    /**
     * 剩余时间（天）
     */
    private String remainingDays;
    /**
     * 进度百分比
     */
    private String progressPercent;
    /**
     * 项目状态
     */
    private String status;
    /**
     * 申报开始日期
     */
    private String applyStartDate;
    /**
     * 申报截止日期
     */
    private String applyEndDate;
}
