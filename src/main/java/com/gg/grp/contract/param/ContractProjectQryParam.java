package com.gg.grp.contract.param;

import cn.hutool.core.text.replacer.StrReplacer;
import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/15 14:10
 * @description:
 * @version: v1.0
 */
@Data
public class ContractProjectQryParam {


    /**
     * 采购内容编号/名称
     */
    @JSONField(name = "cgfa")
    @Schema(description = "采购内容编号/名称")
    private String cgfa;

    /**
     * 是否备案
     */
    @JSONField(name = "isBeiAn")
    @Schema(description = "是否备案")
    private Boolean isBeiAn;

    /**
     * 付款状态 已支付/未支付
     */
    @JSONField(name = "fkzt")
    @Schema(description = "付款状态")
    private String fkzt;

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
     * 查询条件
     */
    @JSONField(name = "condition")
    private String condition;

}
