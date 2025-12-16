package com.gg.grp.construction.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.PriorityQueue;
import java.util.stream.Stream;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 9:54
 * @description:
 * @version: v1.0
 */
@Data
public class ConstructionMlVO {

    /**
     * 主键ID
     */
    @JSONField(name = "id")
    @Schema(description = "id")
    private Integer id;

//    /**
//     * 公司代码
//     */
//    private String gsdm;
//
//    /**
//     * 会计年度
//     */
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
     * 项目名称
     */
    @JSONField(name = "xmmc")
    @Schema(description = "项目名称")
    private String xmmc;

    /**
     * 相关执行预算
     */
    @JSONField(name = "xmzxys")
    @Schema(description = "相关执行预算")
    private BigDecimal xmzxys;

    /**
     * 相关执行预算金额大写
     */
    @JSONField(name = "xmzxysJedx")
    @Schema(description = "相关执行预算金额大写")
    private String xmzxysJedx;

    /**
     * 项目采购总金额
     */
    @JSONField(name = "xmcgzje")
    @Schema(description = "项目采购总金额")
    private BigDecimal xmcgzje;

    /**
     * 项目采购总金额金额大写
     */
    @JSONField(name = "xmcgzjeJedx")
    @Schema(description = "项目采购总金额金额大写")
    private String xmcgzjeJedx;

    /**
     * 备注
     */
    @JSONField(name = "remark")
    @Schema(description = "备注")
    private String remark;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    @JSONField(name = "shzt")
    @Schema(description = "审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）")
    private Integer shzt;

    @Schema(description = "审核状态 （已保存，已提交，审核中，已终审，已退回，已暂存）")
    @JSONField(name = "state",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    private String state;

    /**
     * 申报年度
     */
    @JSONField(name = "sbnd")
    @Schema(description = "申报年度")
    private String sbnd;

    /**
     * 责任部门代码
     */
    @JSONField(name = "sybmdm")
    @Schema(description = "责任部门代码")
    private String sybmdm;

    /**
     * 责任部门名称
     */
    @JSONField(name = "sybmmc")
    @Schema(description = "责任部门名称")
    private String sybmmc;

    /**
     * 项目负责人代码
     */
    @JSONField(name = "xmfzrdm")
    @Schema(description = "项目负责人代码")
    private String xmfzrdm;

    /**
     * 项目负责人名称
     */
    @JSONField(name = "xmfzrmc")
    @Schema(description = "项目负责人名称")
    private String xmfzrmc;

    /**
     * 项目负责人电话
     */
    @JSONField(name = "xmfzrPhone")
    @Schema(description = "项目负责人电话")
    private String xmfzrPhone;

    /**
     * 资金计划预算
     */
    @JSONField(name = "zjjhys")
    @Schema(description = "资金计划预算")
    private BigDecimal zjjhys;

    /**
     * 申报日期
     */
    @JSONField(name = "sbsj")
    @Schema(description = "申报日期")
    private LocalDateTime sbsj;

    /**
     * 建设状态
     */
    @JSONField(name = "jszt")
    @Schema(description = "建设状态")
    private String jszt;

//    /**
//     * 填报人代码
//     */
//    private String tbrdm;
//
//    /**
//     * 填报人名称
//     */
//    private String tbrmc;
//
//    /**
//     * 填报年度
//     */
//    private String tbnd;
//
//    /**
//     * 填报部门代码
//     */
//    private String tbbmdm;
//
//    /**
//     * 填报部门名称
//     */
//    private String tbbmmc;

//    /**
//     * 送审人ID
//     */
//    private String ssrid;
//
//    /**
//     * 送审人名称
//     */
//    private String ssrmc;
//
//    /**
//     * 送审日期
//     */
//    private LocalDateTime ssrq;
//
//    /**
//     * 审核流程码
//     */
//    private String flowCode;
//
//    /**
//     * 当前审核节点
//     */
//    private Integer currentShjd;
//
//    /**
//     * 下一审核节点
//     */
//    private Integer nextShjd;
//
//    /**
//     * 审核人ID
//     */
//    private String shrid;
//
//    /**
//     * 审核人名称
//     */
//    private String shrmc;
//
//    /**
//     * 审核日期
//     */
//    private LocalDateTime shrq;

//    /**
//     * 创建人ID
//     */
//    private String createPeopleId;
//
//    /**
//     * 创建人名称
//     */
//    private String createPeopleName;
//
//    /**
//     * 创建时间
//     */
//    private LocalDateTime createTime;
//
//    /**
//     * 修改人ID
//     */
//    private String updatePeopleId;
//
//    /**
//     * 修改人名称
//     */
//    private String updatePeopleName;
//
//    /**
//     *  修改时间
//     */
//    private LocalDateTime updateTime;
//
//    /**
//     * 是否删除
//     */
//    private Boolean del;
//
//    /**
//     * 删除人ID
//     */
//    private String delPeopleId;
//
//    /**
//     * 删除人名称
//     */
//    private String delPeopleName;
//
//    /**
//     * 删除时间
//     */
//    private LocalDateTime delPeopleTime;

}
