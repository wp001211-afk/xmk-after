package com.gg.grp.procurement.model.dto;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.page.PageParams;
import com.gg.grp.procurement.model.pojo.BidWinInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 中标信息录入表DTO
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "中标信息录入表查询对象")
public class BidWinInfoDTO extends PageParams<BidWinInfo> {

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
//    @Schema(description = "送审日期（格式：yyyy-MM-dd）")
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
//    @Schema(description = "审核日期（格式：yyyy-MM-dd）")
//    private LocalDateTime shrq;

    @Schema(description = "审核状态（默认值1）")
    private Integer shzt;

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
    @JSONField(name = "cgMoney")
    private BigDecimal cgMoney;

    @Schema(description = "开标日期（格式：yyyy-MM-dd）")
    @JSONField(name = "kbsj")
    private String kbsj;

    @Schema(description = "开标地点")
    private String kbdd;

    @Schema(description = "中标单位")
    private String zbdw;

    @Schema(description = "中标金额（元）")
    private BigDecimal zbje;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "关键字")
    private String keyword;
}


