package com.gg.grp.procurement.model.vo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.print.attribute.standard.PrinterURI;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.PriorityQueue;

/**
 * 招标文件上传表VO
 * @author 123
 */
@Data
@Schema(description = "招标文件上传表返回对象")
public class BidDocumentUploadVO {

    @Schema(description = "主键ID")
    private Long bidId;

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

//    @Schema(description = "送审人ID")
//    private String ssrid;
//
//    @Schema(description = "送审人名称")
//    private String ssrmc;

//    @Schema(description = "送审日期")
//    private LocalDateTime ssrq;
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
//    private LocalDateTime shrq;

    @Schema(description = "审核状态（默认值1）")
    private Integer shzt;

    @JSONField(name = "state",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    @Schema(description = "审核状态（已保存，已提交，审核中，已终审，已退回，已暂存）")
    private String state;

    @Schema(description = "项目编号")
    private String xmbh;

    @Schema(description = "项目名称")
    private String xmmc;

    @Schema(description = "项目负责人")
    @JSONField(name = "xmfszr")
    private String xmfzrmc;

    @Schema(description = "申报部门")
    private String sbbm;

    @Schema(description = "负责人联系方式")
    @JSONField(name = "fszrlxfs")
    private String fzrlxfs;

    @Schema(description = "标书编号")
    private String bsbh;

    @Schema(description = "开标时间")
    private LocalDateTime kbsj;

    @Schema(description = "开标地点")
    private String kbdd;

    private String sbnd;

    private String sybmdm;

    private String sybmmc;

    private String xmfzrdm;

    private BigDecimal zjjhys;

    private LocalDateTime sbsj;

    private String cgfabh;

    private String cgfamc;

    private BigDecimal cgMoney;

    private String cglxdm;

    private String cglxmc;

    private BigDecimal cgfaje;

    private BigDecimal qrsje;


    /**
     * 文件列表
     */
    @JSONField(name = "fileDownloadList")
    @Schema(description = "文件列表")
    private JSONArray fileDownloadList;
}


