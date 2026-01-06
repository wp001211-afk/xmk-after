package com.gg.grp.project.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * 项目变更申请单查询参数类
 * @author: shan
 * @createTime: 2025/12/17
 * @description: 项目变更申请单分页查询参数
 * @version: v1.0
 */
@Data
public class XmbgsqdQueryParams {

    /**
     * 单据编号
     */
    @JSONField(name = "djbh")
    private String djbh;

    /**
     * 项目编号
     */
    @JSONField(name = "xmbh")
    private String xmbh;

    /**
     * 项目名称
     */
    @JSONField(name = "xmmc")
    private String xmmc;

    /**
     * 申请人名称
     */
    @JSONField(name = "sqrmc")
    private String sqrmc;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回）
     */
    @JSONField(name = "shzt")
    private Integer shzt;

    /**
     * 申请开始时间
     */
    @JSONField(name = "startTime")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime startTime;

    /**
     * 申请结束时间
     */
    @JSONField(name = "endTime")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime;

    /**
     * 关键字（模糊查询单据编号、项目编号、项目名称）
     */
    @JSONField(name = "keyword")
    private String keyword;

    /**
     * 当前页码
     */
    @JSONField(name = "pageNum")
    private Integer pageNum = 1;

    /**
     * 每页数量
     */
    @JSONField(name = "pageSize")
    private Integer pageSize = 20;

    /**
     * 查询条件
     */
    private String condition;

    /**
     * 会计年度
     */
    private String kjnd;
}

