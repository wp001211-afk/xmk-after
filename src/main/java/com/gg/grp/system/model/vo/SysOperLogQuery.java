package com.gg.grp.system.model.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
@Data
public class SysOperLogQuery {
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
     * 用户账号
     */
    @Schema(description = "用户账号")
    private String userName;

    /**
     * 登录状态 0成功 1失败
     */
    @Schema(description = "登录状态")
    private String status;

    /**
     * 申报开始时间
     */
    @Schema(description = "申报开始时间")
    @JSONField(name = "startTime")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime startTime;

    /**
     * 申报结束时间
     */
    @Schema(description = "申报结束时间")
    @JSONField(name = "endTime")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime;

    /**
     * 排序列
     */
    @Schema(description = "排序列")
    private String orderByColumn;

    /**
     * 业务类型（0其它 1新增 2修改 3删除）
     */
    @Schema(description = "业务类型")
    private Integer businessType;

    /**
     * 操作模块
     */
    @Schema(description = "操作模块")
    private String title;

    /**
     * 操作人员
     */
    @Schema(description = "操作人员")
    private String operName;

}
