package com.gg.grp.project.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * 项目预立项VO
 * @author: shan
 * @createTime: 2025/11/14
 * @description: 项目预立项视图对象
 * @version: v1.0
 */
@Data
public class PmsXmylxVO {
    /**
     * 主键ID
     */
    @Schema(description = "主键ID")
    @JSONField(name = "xh")
    private Long id;

    /**
     * 项目流水号
     */
    @Schema(description = "项目流水号")
    @JSONField(name = "xmlsh")
    private Integer xmlsh;

    /**
     * 项目编号
     */
    @Schema(description = "项目编号")
    @JSONField(name = "xmbh")
    private String xmbh;

    /**
     * 项目名称
     */
    @Schema(description = "项目名称")
    @JSONField(name = "xmmc")
    private String xmmc;

    /**
     * 专项代码
     */
    @Schema(description = "专项代码")
    @JSONField(name = "zxdm")
    private String zxdm;

    /**
     * 专项名称
     */
    @Schema(description = "专项名称")
    @JSONField(name = "zxmc")
    private String zxmc;

    /**
     * 专项类型代码
     */
    @Schema(description = "专项类型代码")
    @JSONField(name = "zxlxdm")
    private String zxlxdm;

    /**
     * 专项类型名称
     */
    @Schema(description = "专项类型名称")
    @JSONField(name = "zxlxmc")
    private String zxlxmc;

    /**
     * 申报年度
     */
    @Schema(description = "申报年度")
    @JSONField(name = "sbnd")
    private String sbnd;

    /**
     * 申报编号
     */
    @Schema(description = "申报编号")
    @JSONField(name = "sbbh")
    private String sbbh;

    /**
     * 申报状态
     */
    @Schema(description = "申报状态")
    @JSONField(name = "sbzt")
    private String sbzt;

    /**
     * 申报时间
     */
    @Schema(description = "申报时间")
    @JSONField(name = "sbsj")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private LocalDate sbsj;

    /**
     * 申报部门代码
     */
    @Schema(description = "申报部门代码")
    @JSONField(name = "sbbmdm")
    private String sbbmdm;

    /**
     * 申报部门名称
     */
    @Schema(description = "申报部门名称")
    @JSONField(name = "sbbmmc")
    private String sbbmmc;

    /**
     * 建设参与部门代码
     */
    @Schema(description = "建设参与部门代码")
    @JSONField(name = "jscybmdm")
    private String jscybmdm;

    /**
     * 建设参与部门名称
     */
    @Schema(description = "建设参与部门名称")
    @JSONField(name = "jscybmmc")
    private String jscybmmc;

    /**
     * 项目负责人代码
     */
    @Schema(description = "项目负责人代码")
    @JSONField(name = "xmfzrdm")
    private List<String> xmfzrdm;

    /**
     * 项目负责人名称
     */
    @Schema(description = "项目负责人名称")
    @JSONField(name = "xmfzrmc")
    private List<String> xmfzrmc;

    /**
     * 项目负责人联系电话
     */
    @Schema(description = "项目负责人联系电话")
    @JSONField(name = "xmfzrPhone")
    private String xmfzrPhone;

    /**
     * 项目性质代码
     */
    @Schema(description = "项目性质代码")
    @JSONField(name = "xmxzdm")
    private List<String> xmxzdm;

    /**
     * 项目性质名称
     */
    @Schema(description = "项目性质名称")
    @JSONField(name = "xmxzmc")
    private List<String> xmxzmc;

    /**
     * 资金计划预算
     */
    @Schema(description = "资金计划预算")
    @JSONField(name = "zjjhys")
    private BigDecimal zjjhys;

    /**
     * 使用部门代码
     */
    @Schema(description = "使用部门代码")
    @JSONField(name = "sybmdm")
    private String sybmdm;

    /**
     * 使用部门名称
     */
    @Schema(description = "使用部门名称")
    @JSONField(name = "sybmmc")
    private String sybmmc;

    /**
     * 使用周期
     */
    @Schema(description = "使用周期")
    @JSONField(name = "syzq")
    private String syzq;

    /**
     * 使用类型代码
     */
    @JSONField(name = "sylxdm")
    @Schema(description = "使用类型代码")
    private String sylxdm;

    /**
     * 使用类型名称
     */
    @JSONField(name = "sylxmc")
    @Schema(description = "使用类型名称")
    private String sylxmc;

    /**
     * 拟定系统管理员代码
     */
    @Schema(description = "拟定系统管理员代码")
    @JSONField(name = "ndxtglydm")
    private String ndxtglydm;

    /**
     * 拟定系统管理员名称
     */
    @Schema(description = "拟定系统管理员名称")
    @JSONField(name = "ndxtglymc")
    private String ndxtglymc;

    /**
     * 是否需要服务器
     */
    @JSONField(name = "isNeedFwq")
    private String isNeedFwq;

    /**
     * 项目申报书文件ID
     */
    @Schema(description = "项目申报书文件ID")
    @JSONField(name = "xmsbsFileId")
    private String xmsbsFileId;

    /**
     * 项目申报书文件名称
     */
    @Schema(description = "项目申报书文件名称")
    @JSONField(name = "xmsbsFileName")
    private String xmsbsFileName;

    /**
     * 项目建议方案文件ID
     */
    @Schema(description = "项目建议方案文件ID")
    @JSONField(name = "xmjyfaFileId")
    private String xmjyfaFileId;

    /**
     * 项目建议方案文件名称
     */
    @Schema(description = "项目建议方案文件名称")
    @JSONField(name = "xmjyfaFileName")
    private String xmjyfaFileName;

    /**
     * 备注
     */
    @Schema(description = "备注")
    @JSONField(name = "remark")
    private String remark;

    /**
     * 备选项目（0否 1是）
     */
    @Schema(description = "备选项目（0否 1是）")
    @JSONField(name = "bxxm")
    private Boolean bxxm;

    /**
     * 送审人ID
     */
    @Schema(description = "送审人ID")
    @JSONField(name = "ssrid")
    private String ssrid;

    /**
     * 送审人名称
     */
    @Schema(description = "送审人名称")
    @JSONField(name = "ssrmc")
    private String ssrmc;

    /**
     * 送审日期
     */
    @Schema(description = "送审日期")
    @JSONField(name = "ssrq")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private java.time.LocalDateTime ssrq;

    /**
     * 审核流程代码
     */
    @Schema(description = "审核流程代码")
    @JSONField(name = "flowCode")
    private String flowCode;

    /**
     * 当前审核节点
     */
    @Schema(description = "当前审核节点")
    @JSONField(name = "currentShjd")
    private Integer currentShjd;

    /**
     * 下一审核节点
     */
    @Schema(description = "下一审核节点")
    @JSONField(name = "nextShjd")
    private Integer nextShjd;

    /**
     * 审核人ID
     */
    @Schema(description = "审核人ID")
    @JSONField(name = "shrid")
    private String shrid;

    /**
     * 审核人名称
     */
    @Schema(description = "审核人名称")
    @JSONField(name = "shrmc")
    private String shrmc;

    /**
     * 审核日期
     */
    @Schema(description = "审核日期")
    @JSONField(name = "shrq")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private java.time.LocalDateTime shrq;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    @Schema(description = "审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）")
    @JSONField(name = "shzt")
    private Integer shzt;

    /**
     * 状态
     */
    @JSONField(name = "state",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    private String state;

}


