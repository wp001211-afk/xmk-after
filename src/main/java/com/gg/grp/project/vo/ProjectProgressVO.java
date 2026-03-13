package com.gg.grp.project.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.deserializer.BillLcztStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import com.gg.grp.base.common.serializer.BillLcztStatusObjectSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/13 8:50
 * @description:
 * @version: v1.0
 */
@Data
public class ProjectProgressVO {

    /**
     * 项目编号
     */
    @JSONField(name = "xmbh")
    @ExcelProperty(value = "项目编号" ,index = 0)
    @ColumnWidth(20)
    private String xmbh;

    /**
     * 项目名称
     */
    @JSONField(name = "xmmc")
    @ExcelProperty(value = "项目名称",index = 2)
    @ColumnWidth(30)
    private String xmmc;

    /**
     * 专项代码
     */
    @JSONField(name = "zxdm")
    @ExcelIgnore
    private String zxdm;

    /**
     * 专项名称
     */
    @JSONField(name = "zxmc")
    @ExcelIgnore
    private String zxmc;

    /**
     * 专项类型代码
     */
    @JSONField(name = "zxlxdm")
    @ExcelIgnore
    private String zxlxdm;

    /**
     * 专项类型名称
     */
    @JSONField(name = "zxlxmc")
    @ExcelIgnore
    private String zxlxmc;

    /**
     * 申报年度
     */
    @JSONField(name = "sbnd")
    @ExcelProperty(value = "所属年度",index = 1)
    @ColumnWidth(8)
    private String sbnd;

//    /**
//     * 申报部门代码
//     */
//    @JSONField(name = "sbbmdm")
//    private String sbbmdm;
//
//    /**
//     * 申报部门名称
//     */
//    @JSONField(name = "sbbmmc")
//    private String sbbmmc;
//
//    /**
//     * 建设参与部门代码
//     */
//    @JSONField(name = "jscybmdm")
//    private String jscybmdm;
//
//    /**
//     * 建设参与部门名称
//     */
//    @JSONField(name = "jscybmmc")
//    private String jscybmmc;

    /**
     * 项目负责人代码
     */
    @JSONField(name = "xmfzrdm")
    @ExcelIgnore
    private String xmfzrdm;

    /**
     * 项目负责人名称
     */
    @JSONField(name = "xmfzrmc")
    @ExcelProperty(value = "负责人",index = 4)
    @ColumnWidth(10)
    private String xmfzrmc;

    /**
     * 项目负责人联系电话
     */
    @JSONField(name = "xmfzrPhone")
    @ExcelIgnore
    private String xmfzrPhone;

    /**
     * 项目性质代码
     */
    @JSONField(name = "xmxzdm")
    @ExcelIgnore
    private String xmxzdm;

    /**
     * 项目性质名称
     */
    @JSONField(name = "xmxzmc")
    @ExcelIgnore
    private List<String> xmxzmc;

    /**
     * 资金计划预算
     */
    @JSONField(name = "zjjhys")
    @ExcelProperty(value = "项目计划预算",index = 5)
    @ColumnWidth(20)
    private BigDecimal zjjhys;

    /**
     * 申报时间
     */
    @JSONField(name = "sbsj")
    @ExcelProperty(value = "申报日期")
    @ColumnWidth(20)
    private LocalDateTime sbsj;

//    /**
//     * 申报金额
//     */
//    @JSONField(name = "sbje")
//    private BigDecimal sbje;
//
//    /**
//     * 金额大写
//     */
//    @JSONField(name = "jedx")
//    private String jedx;

    /**
     * 项目开始时间
     */
    @JSONField(name = "xmkssj")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ExcelProperty(value = "项目开始时间")
    @ColumnWidth(20)
    private LocalDateTime projectBeginTime;

    /**
     * 项目结束时间
     */
    @JSONField(name = "xmjssj")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ExcelProperty(value = "项目结束时间")
    @ColumnWidth(20)
    private LocalDateTime projectEndTime;

//    /**
//     * 项目周期
//     */
//    @JSONField(name = "xmzq")
//    private Integer xmzq;
//
//    /**
//     * 使用类型代码
//     */
//    @JSONField(name = "sylxdm")
//    private String sylxdm;
//
//    /**
//     * 使用类型名称
//     */
//    @JSONField(name = "sylxmc")
//    private String sylxmc;

    /**
     * 使用部门代码
     */
    @JSONField(name = "sybmdm")
    @ExcelIgnore
    private String sybmdm;

    /**
     * 使用部门名称
     */
    @JSONField(name = "sybmmc")
    @ExcelProperty(value = "责任部门",index = 3)
    @ColumnWidth(10)
    private String sybmmc;

//    /**
//     * 拟定系统管理员代码
//     */
//    @JSONField(name = "ndxtglydm")
//    private String ndxtglydm;
//
//    /**
//     * 拟定系统管理员名称
//     */
//    @JSONField(name = "ndxtglymc")
//    private String ndxtglymc;
//
//    /**
//     * 是否需要服务器
//     */
//    @JSONField(name = "isNeedFwq")
//    private String isNeedFwq;
//
//    /**
//     * 关联服务器
//     */
//    @JSONField(name = "glfwq")
//    private String glfwq;

    /**
     * 备注
     */
    @JSONField(name = "remark")
    @ExcelIgnore
    private String remark;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    @JSONField(name = "shzt")
    @ExcelIgnore
    private Integer shzt;

    @JSONField(name = "state",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    @ExcelIgnore
    private String state;

    /**
     * 流程状态(1申报，2论证，3申购，4签订，5建设，6验收，7支付）
     */
    @JSONField(name = "lczt")
    @ExcelIgnore
    private Integer lczt;

    @JSONField(name = "lcState",serializeUsing = BillLcztStatusObjectSerializer.class,deserializeUsing = BillLcztStatusJsonDeserializer.class)
    @ExcelIgnore
    private String lcState;

//    /**
//     * 是否上传申报项目
//     */
//    @JSONField(name = "sfscsbs")
//    private Boolean sfscsbs;
//
//    /**
//     * 是否上传建设方案
//     */
//    @JSONField(name = "sfscjsfa")
//    private Boolean sfscjsfa;
//
//    /**
//     *
//     * 如果一次上传两个附件 该字段初始值为0，在终审后修改为2
//     * 如果一次上传一个附件 该字段初始值为0，在终审后修改为1-->第二次上传之后再次提交审核 终审之后修改为2
//     * 附件审核状态（0初始值,1上传了一个附件终审,2两个附件都上传了）
//     */
//    @JSONField(name = "fjshzt")
//    @Schema(description = "附件审核状态")
//    private Integer fjshzt;
//
//    /**
//     * 是否通过技术论证（0未通过 1已通过）
//     */
//    @JSONField(name = "sfjslz")
//    @Schema(description = "是否通过技术论证")
//    private Boolean sfjslz;
//
//    /**
//     * 是否通过可行性论证（0未通过 1已通过）
//     */
//    @JSONField(name = "sfkxxlz")
//    @Schema(description = "是否通过可行性论证")
//    private Boolean sfkxxlz;

    /**
     * 项目执行预算
     */
    @JSONField(name = "xmzxys")
    @Schema(name = "项目执行预算")
    @ExcelProperty(value = "项目执行预算",index = 6)
    @ColumnWidth(20)
    private BigDecimal xmzxys;

    /**
     * 当前预算结余
     */
    @JSONField(name = "dqysjy")
    @Schema(name = "当前预算结余")
    @ExcelProperty(value = "当前预算结余",index = 7)
    @ColumnWidth(20)
    private BigDecimal dqysjy;

    /**
     * 预算执行率
     */
    @JSONField(name = "yszxl")
    @Schema(name = "预算执行率")
    @ExcelProperty(value = "预算执行率",index = 8)
    @ColumnWidth(20)
    private String yszxl;

    /**
     * 已签订合同额
     */
    @JSONField(name = "yqdhte")
    @Schema(name = "已签订合同额")
    @ExcelProperty(value = "已签订合同额",index = 9)
    @ColumnWidth(20)
    private BigDecimal yqdhte;

    /**
     * 已付款合同额
     */
    @JSONField(name = "yfkhte")
    @Schema(name = "已付款合同额")
    @ExcelProperty(value = "已付款合同额",index = 10)
    @ColumnWidth(20)
    private BigDecimal yfkhte;

    /**
     * 付款状态
     */
    @JSONField(name = "fkzt")
    @Schema(name = "付款状态")
    @ExcelProperty(value = "付款状态",index = 11)
    @ColumnWidth(20)
    private String fkzt;


}
