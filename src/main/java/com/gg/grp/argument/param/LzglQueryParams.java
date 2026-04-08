package com.gg.grp.argument.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.gg.grp.base.common.enums.BillnoType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/11/29 11:12
 * @description:
 * @version: v1.0
 */
@Data
public class LzglQueryParams {
    /**
     * 会议开始时间
     */
    @JSONField(name = "startTime")
    @Schema(description = "会议开始时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    /**
     * 会议结束时间
     */
    @JSONField(name = "endTime")
    @Schema(description = "会议结束时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    /**
     * 当前页码
     */
    @JSONField(name = "pageNum")
    @Schema(description = "当前页码")
    private Integer pageNum;

    /**
     * 每页数量
     */
    @JSONField(name = "pageSize")
    @Schema(description = "每页数量")
    private Integer pageSize;

    /**
     * 会议标题
     */
    @JSONField(name = "hybt")
    @Schema(description = "会议标题")
    private String hybt;

    /**
     * 单据编号
     */
    @JSONField(name = "djbh")
    @Schema(description = "单据编号")
    private String djbh;

    /**
     * 论证方式
     */
    @JSONField(name = "lzfs")
    @Schema(description = "论证方式")
    private String lzfs;

    /**
     * 模糊查询条件
     */
    @JSONField(name = "condition")
    @Schema(description = "模糊查询条件")
    private String condition;

    /**
     * 年度
     */
    @JSONField(name = "kjnd")
    @Schema(description = "年度")
    private String kjnd;

    private BillnoType billnoType;

}
