package com.gg.grp.project.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * 项目预立项查询参数类
 * @author: shan
 * @createTime: 2025/11/14
 * @description: 项目预立项分页查询参数
 * @version: v1.0
 */
@Data
public class ProjectPreQueryParams {

    /**
     * 年份
     */
    @JSONField(name = "kjnd")
    private String kjnd;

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
     * 负责部门（建设参与部门）
     */
    @JSONField(name = "jscybmmc")
    private String jscybmmc;

    /**
     * 负责人（项目负责人）
     */
    @JSONField(name = "xmfzrmc")
    private String xmfzrmc;

    /**
     * 项目状态（申报状态）
     */
    @JSONField(name = "sbzt")
    private String sbzt;

    /**
     * 专项代码
     */
    @JSONField(name = "zxdm")
    private String zxdm;

    /**
     * 专项名称
     */
    @JSONField(name = "zxmc")
    private String zxmc;

    /**
     * 专项类型代码
     */
    @JSONField(name = "zxlxdm")
    private String zxlxdm;

    /**
     * 专项类型名称
     */
    @JSONField(name = "zxlxmc")
    private String zxlxmc;

    /**
     * 备选项目 1是 0否
     */
    @JSONField(name = "bxxm")
    private String bxxm;
    /**
     * 申报开始时间
     */
    @JSONField(name = "startTime")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime startTime;

    /**
     * 申报结束时间
     */
    @JSONField(name = "endTime")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime;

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
     * 模糊查询条件
     */
    private String condition;
}

