package com.gg.grp.check.vo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONPObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.security.access.prepost.PreInvocationAttribute;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/11/25 20:19
 * @description:
 * @version: v1.0
 */
@Data
@Schema(description = "查询我的审核返回对象信息")
public class CheckBillVO {

    /**
     * 单据编号
     */
    @JSONField(name = "billNO")
    @Schema(description = "单据编号")
    private String billNo;

    /**
     * 项目编号
     */
    @JSONField(name = "xmbh")
    @Schema(description = "项目编号")
    private String xmbh;

    /**
     * 节点名称
     */
    @JSONField(name = "nodeName")
    @Schema(description = "节点名称")
    private String nodeName;

    /**
     * 摘要列表
     */
    @JSONField(name = "zhaiYaoList")
    @Schema(description = "摘要列表")
    private JSONArray zhaiYaoList;

    /**
     * 备注
     */
    @JSONField(name = "remark")
    @Schema(description = "备注")
    private String remark;

    /**
     *  申请人ID
     */
    @JSONField(name = "proposerId")
    @Schema(description = "申请人ID")
    private String proposerId;

    /**
     * 申请人名称
     */
    @JSONField(name = "proposer")
    @Schema(description = "申请人名称")
    private String proposer;

    /**
     * 单据申报时间
     */
    @JSONField(name = "sbsj")
    @Schema(description = "单据申报时间")
    private LocalDateTime sbsj;

    /**
     * 流程发起时间
     */
    @JSONField(name = "fqsj")
    @Schema(description = "流程发起时间")
    private LocalDateTime fqsj;

    /**
     * 单据名称
     */
    @JSONField(name = "billName")
    @Schema(description = "单据名称")
    private String billName;

//    /**
//     * 单据年份
//     */
//    @JSONField(name = "year")
//    @Schema(description = "单据年份")
//    private String year;
//
//    /**
//     * 单据申报部门代码
//     */
//    @JSONField(name = "sbbmdm")
//    @Schema(description = "单据申报部门代码")
//    private String sbbmdm;
//
//    /**
//     * 单据申报部门名称
//     */
//    @JSONField(name = "sbbmmc")
//    @Schema(description = "单据申报部门名称")
//    private String sbbmmc;

    /**
     * 单据金额
     */
    @JSONField(name = "money")
    @Schema(description = "单据金额")
    private BigDecimal money;

//    /**
//     * 单据负责人代码
//     */
//    @JSONField(name = "xmfzrdm")
//    @Schema(description = "单据负责人代码")
//    private String xmfzrdm;
//
//    /**
//     * 单据负责人名称
//     */
//    @JSONField(name = "xmfzrmc")
//    @Schema(description = "单据负责人名称")
//    private String xmfzrmc;

    /**
     * 单据审批人列表
     */
    @JSONField(name = "shrList")
    @Schema(description = "单据审批人列表")
    private String shrList;

    /**
     * 单据流程名称
     */
    @JSONField(name = "flowName")
    @Schema(description = "单据流程名称")
    private String flowName;

    /**
     * 是否结束
     */
    @JSONField(name = "whetherEnd")
    @Schema(description = "是否结束")
    private String whetherEnd;
    /**
     * 单据类型
     */
    @JSONField(name = "billType")
    @Schema(description = "单据类型")
    private String billType;

    /**
     * 单据状态
     */
    @JSONField(name = "status",serializeUsing  = BillCheckStatusObjectSerializer.class,deserializeUsing = BillCheckStatusJsonDeserializer.class)
    @Schema(description = "单据状态")
    private Integer status;

    /**
     * 单据类型ID
     */
    @JSONField(name = "billTypeId")
    @Schema(description = "单据类型ID")
    private String billTypeId;

    /**
     * 总数(分页)
     */
    @JSONField(name = "total")
    @Schema(description = "总数(分页)")
    private Long total;

    /**
     * 记录序号
     */
    private Long rn;

    /**
     * 单据链接地址
     */
    private String url;
}
