package com.gg.grp.project.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * 全景统计项目查询参数
 */
@Data
public class ProjectPanoramaStatisticsQueryParams {

    /**
     * 年度
     */
    @JSONField(name = "year")
    private String year;

    /**
     * 年度口径：KJND 会计年度，SBND 申报年度
     */
    @JSONField(name = "yearType")
    private String yearType;

    /**
     * 专项代码
     */
    @JSONField(name = "specialProjectCode")
    private String specialProjectCode;

    /**
     * 专项名称
     */
    @JSONField(name = "specialProjectName")
    private String specialProjectName;

    /**
     * 专项类型代码
     */
    @JSONField(name = "projectTypeCode")
    private String projectTypeCode;

    /**
     * 专项类型名称
     */
    @JSONField(name = "projectTypeName")
    private String projectTypeName;

    /**
     * 申报部门代码
     */
    @JSONField(name = "applyDeptCode")
    private String applyDeptCode;

    /**
     * 使用/责任部门代码
     */
    @JSONField(name = "useDeptCode")
    private String useDeptCode;

    /**
     * 审核状态
     */
    @JSONField(name = "auditStatus")
    private Integer auditStatus;

    /**
     * 流程状态
     */
    @JSONField(name = "flowStatus")
    private Integer flowStatus;

    /**
     * 申报开始时间
     */
    @JSONField(name = "applyStartTime")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime applyStartTime;

    /**
     * 申报结束时间
     */
    @JSONField(name = "applyEndTime")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime applyEndTime;

    /**
     * 模糊查询项目编号/项目名称/专项名称
     */
    @JSONField(name = "keyword")
    private String keyword;

    /**
     * 是否统计资金数据
     */
    @JSONField(name = "includeFund")
    private Boolean includeFund;

    /**
     * 是否返回图表数据
     */
    @JSONField(name = "includeChart")
    private Boolean includeChart;

    /**
     * 即将到期天数
     */
    @JSONField(name = "nearDueDays")
    private Integer nearDueDays;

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
}
