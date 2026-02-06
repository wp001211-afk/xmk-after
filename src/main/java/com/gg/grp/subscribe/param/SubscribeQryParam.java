package com.gg.grp.subscribe.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/10 18:59
 * @description:
 * @version: v1.0
 */
@Data
public class SubscribeQryParam {

    /**
     * 单据编号
     */
    @JSONField(name = "djbh")
    @Schema(description = "单据编号")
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
     * 年度
     */
    @JSONField(name = "kjnd")
    private String kjnd;

    /**
     * 项目状态
     */
    @JSONField(name = "zt")
    private String zt;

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
     * 单据审核状态
     */
    @JSONField(name = "status", serialize = false,deserializeUsing = BillCheckStatusJsonDeserializer.class)
    private Integer status;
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
     * 查询条件
     */
    private String condition;

    /**
     * 待验收论证标识 有值标识只查询待验收 无值表示查询所有
     */
    private String dyslz;

}
