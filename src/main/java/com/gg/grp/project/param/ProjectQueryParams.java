package com.gg.grp.project.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.apache.ibatis.javassist.compiler.ast.ASTree;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 17:36
 * @description:
 * @version: v1.0
 */
@Data
public class ProjectQueryParams {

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
     * 专项名称
     */
    @JSONField(name = "zxmc")
    private String zxmc;

    /**
     * 专项类型
     */
    @JSONField(name = "zxlx")
    private String zxlx;

    /**
     * 年度
     */
    @JSONField(name = "kjnd")
    private String kjnd;

    /**
     * 项目性质
     */
    @JSONField(name = "xmxz")
    private String xmxz;

    /**
     * 项目状态
     */
    @JSONField(name = "zt")
    private String zt;

    /**
     * 流程状态
     */
    @JSONField(name = "lczt")
    private String lczt;

    /**
     * 申报人
     */
    @JSONField(name = "sbr")
    private String sbr;

    /**
     * 项目负责人
     */
    @JSONField(name = "xmfzr")
    private String xmfzr;

    /**
     * 责任部门
     */
    @JSONField(name = "zrbm")
    private String zrbm;

    /**
     * 申报部门
     */
    @JSONField(name = "sbbm")
    private String sbbm;



    /**
     * 申报时间
     */
    @JSONField(name = "startTime")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime startTime;

    /**
     * 申报时间
     */
    @JSONField(name = "endTime")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime;

    /**
     * 当前页码
     */
    @JSONField(name = "pageNum")
    private Integer pageNum;

    /**
     * 每页数量
     */
    @JSONField(name = "pageSize")
    private Integer pageSize;

    /**
     * 模糊查询条件
     */
    private String condition;

    private String exportBs;



}
