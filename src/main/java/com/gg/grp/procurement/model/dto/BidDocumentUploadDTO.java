package com.gg.grp.procurement.model.dto;

import com.gg.grp.base.page.PageParams;
import com.gg.grp.procurement.model.pojo.BidDocumentUpload;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 招标文件上传表DTO
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "招标文件上传表查询对象")
public class BidDocumentUploadDTO extends PageParams<BidDocumentUpload> {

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
//
//    @Schema(description = "送审人ID")
//    private String ssrid;
//
//    @Schema(description = "送审人名称")
//    private String ssrmc;
//
//    @Schema(description = "送审日期（格式：yyyy-MM-dd）")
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
//    @Schema(description = "审核日期（格式：yyyy-MM-dd）")
//    private String shrq;

    @Schema(description = "审核状态（默认值1）")
    private Integer shzt;

    @Schema(description = "项目编号")
    private String xmbh;

    @Schema(description = "项目名称")
    private String xmmc;

    @Schema(description = "项目负责人")
    private String xmfzrmc;

    @Schema(description = "申报部门")
    private String sbbm;

    @Schema(description = "负责人联系方式")
    private String fzrlxfs;

    @Schema(description = "标书编号")
    private String bsbh;

    @Schema(description = "开标时间（格式：yyyy-MM-dd）")
    private String kbsj;

    @Schema(description = "开标地点")
    private String kbdd;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "关键字")
    private String keyword;

    @Schema(description = "采购方案编号")
    private String cgfabh;
}


