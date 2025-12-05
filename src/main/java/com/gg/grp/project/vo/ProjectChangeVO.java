package com.gg.grp.project.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/05 10:27
 * @description:
 * @version: v1.0
 */
@Data
public class ProjectChangeVO {
    /**
     * 主键ID
     */
    @JSONField(name = "uid")
    @Schema(description = "主键ID")
    private Integer id;

//    /**
//     * 公司代码
//     */
//    @JSONField(name = "gsdm")
//    @Schema(description = "公司代码")
//    private String gsdm;
//
//    /**
//     * 会计年度
//     */
//    @JSONField(name = "kjnd")
//    @Schema(description = "会计年度")
//    private String kjnd;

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
    @Schema(description = "项目编号")
    private String xmbh;

    /**
     * 变更属性 0：变更前，1：变更前
     */
    @JSONField(name = "bgsx")
    @Schema(description = "变更属性 0：变更前，1：变更前")
    private Integer bgsx;

    /**
     * 资金计划预算
     */
    @JSONField(name = "zjjhys")
    @Schema(description = "资金计划预算")
    private BigDecimal zjjhys;

//    /**
//     * 填报人代码
//     */
//    @JSONField(name = "tbrdm")
//    @Schema(description = "填报人代码")
//    private String tbrdm;
//
//    /**
//     * 填报人名称
//     */
//    @JSONField(name = "tbrmc")
//    @Schema(description = "填报人名称")
//    private String tbrmc;
//
//    /**
//     * 填报年度
//     */
//    @JSONField(name = "tbnd")
//    @Schema(description = "填报年度")
//    private String tbnd;
//
//    /**
//     * 填报部门代码
//     */
//    @JSONField(name = "tbbmdm")
//    @Schema(description = "填报部门代码")
//    private String tbbmdm;
//
//    /**
//     * 填报部门名称
//     */
//    @JSONField(name = "tbbmmc")
//    @Schema(description = "填报部门名称")
//    private String tbbmmc;

    /**
     * 金额
     */
    @JSONField(name = "money")
    @Schema(description = "金额")
    private BigDecimal money;

    /**
     * 备注
     */
    @JSONField(name = "remark")
    @Schema(description = "备注")
    private String remark;

//    /**
//     * 送审人ID
//     */
//    @JSONField(name = "ssrid")
//    @Schema(description = "送审人ID")
//    private String ssrid;
//
//    /**
//     * 送审人名称
//     */
//    @JSONField(name = "ssrmc")
//    @Schema(description = "送审人名称")
//    private String ssrmc;
//
//    /**
//     * 送审日期
//     */
//    @JSONField(name = "ssrq")
//    @Schema(description = "送审日期")
//    private LocalDateTime ssrq;
//
//    /**
//     * 流程代码
//     */
//    @JSONField(name = "flowCode")
//    @Schema(description = "流程代码")
//    private String flowCode;
//
//    /**
//     * 当前审核节点
//     */
//    @JSONField(name = "currentShjd")
//    @Schema(description = "当前审核节点")
//    private Integer currentShjd;
//
//    /**
//     * 下一审核节点
//     */
//    @JSONField(name = "nextShjd")
//    @Schema(description = "下一审核节点")
//    private Integer nextShjd;
//
//    /**
//     * 审核人ID
//     */
//    @JSONField(name = "shrid")
//    @Schema(description = "审核人ID")
//    private String shrid;
//
//    /**
//     * 审核人名称
//     */
//    @JSONField(name = "shrmc")
//    @Schema(description = "审核人名称")
//    private String shrmc;
//
//    /**
//     * 审核日期
//     */
//    @JSONField(name = "shrq")
//    @Schema(description = "审核日期")
//    private LocalDateTime shrq;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    @JSONField(name = "shzt")
    @Schema(description = "审核状态")
    private Integer shzt;

    /**
     * 状态
     */
    @JSONField(name = "state",deserializeUsing = BillCheckStatusJsonDeserializer.class)
    @Schema(description = "状态")
    private String state;

//    /**
//     * 创建人ID
//     */
//    @JSONField(name = "createPeopleId")
//    @Schema(description = "创建人ID")
//    private String createPeopleId;
//
//    /**
//     * 创建人名称
//     */
//    @JSONField(name = "createPeopleName")
//    @Schema(description = "创建人名称")
//    private String createPeopleName;
//
//    /**
//     * 创建时间
//     */
//    @JSONField(name = "createTime")
//    @Schema(description = "创建时间")
//    private LocalDateTime createTime;
//
//    /**
//     * 修改人ID
//     */
//    @JSONField(name = "updatePeopleId")
//    @Schema(description = "修改人ID")
//    private String updatePeopleId;
//
//    /**
//     * 修改人名称
//     */
//    @JSONField(name = "updatePeopleName")
//    @Schema(description = "修改人名称")
//    private String updatePeopleName;
//
//    /**
//     * 修改时间
//     */
//    @JSONField(name = "updateTime")
//    @Schema(description = "修改时间")
//    private LocalDateTime updateTime;
//
//    /**
//     * 删除人ID
//     */
//    @JSONField(name = "delPeopleId")
//    @Schema(description = "删除人ID")
//    private String delPeopleId;
//
//    /**
//     * 删除人名称
//     */
//    @JSONField(name = "delPeopleName")
//    @Schema(description = "删除人名称")
//    private String delPeopleName;
//
//    /**
//     * 删除时间
//     */
//    @JSONField(name = "delTime")
//    @Schema(description = "删除时间")
//    private LocalDateTime delTime;
//
//    /**
//     * 是否删除 0：未删除；1：已删除
//     */
//    @JSONField(name = "del")
//    @Schema(description = "是否删除 0：未删除；1：已删除")
//    private String del;
}
