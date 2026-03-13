package com.gg.grp.procurement.model.vo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import com.gg.grp.check.service.impl.PaoShFlowEntityServiceImpl;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 中标信息录入表VO
 */
@Data
@Schema(description = "中标信息录入表返回对象")
public class BidWinInfoVO {

    @Schema(description = "主键ID")
    private Long winId;

    @Schema(description = "单据编号")
    private String djbh;

    @Schema(description = "会计年度")
    private String kjnd;

    @Schema(description = "公司/机构代码")
    private String gsdm;

//    @Schema(description = "填报部门代码")
//    private String tbbmdm;
//
//    @Schema(description = "填报部门名称")
//    private String tbbmmc;
//
//    @Schema(description = "送审人ID")
//    private String ssrid;
//
//    @Schema(description = "送审人名称")
//    private String ssrmc;
//
//    @Schema(description = "送审日期")
//    private String ssrq;
//
//    @Schema(description = "审核流程代码")
//    private String flowCode;
//
//    @Schema(description = "当前审核节点")
//    private Integer currentShjd;
//
//    @Schema(description = "下一审核节点")
//    private Integer nextShjd;
//
//    @Schema(description = "审核人ID")
//    private String shrid;
//
//    @Schema(description = "审核人名称")
//    private String shrmc;
//
//    @Schema(description = "审核日期")
//    private String shrq;

    @Schema(description = "审核状态（默认值1）")
    private Integer shzt;

    @JSONField(name = "state",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    @Schema(description = "审核状态（已保存，已提交，审核中，已终审，已退回，已暂存）")
    private String state;

    @Schema(description = "项目编号")
    private String xmbh;

    @Schema(description = "项目名称")
    private String xmmc;

    @Schema(description = "标书编号")
    private String bsbh;

    @Schema(description = "采购方案编号")
    private String cgfabh;

    @Schema(description = "采购方案名称")
    private String cgfamc;

    @Schema(description = "采购金额（元）")
    @JSONField(name="cgMoney")
    private BigDecimal cgMoney;

    @Schema(description = "开标日期")
    @JSONField(name = "kbsj")
    private LocalDateTime kbsj;

    @Schema(description = "开标地点")
    private String kbdd;

    @Schema(description = "中标单位")
    private String zbdw;

    @Schema(description = "中标金额（元）")
    private BigDecimal zbje;

    private String sbnd;

    private String sybmdm;

    private String sybmmc;

    private String xmfzrdm;

    private BigDecimal zjjhys;

    private LocalDateTime sbsj;

    private String cglxdm;

    private String cglxmc;

    /**
     * 开标结果
     */
    private String kbjg;

    /**
     * 文件列表
     */
    @JSONField(name = "fileDownloadList")
    @Schema(description = "文件列表")
    private JSONArray fileDownloadList;
}


