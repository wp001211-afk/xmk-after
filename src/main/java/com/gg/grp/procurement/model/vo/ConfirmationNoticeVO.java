package com.gg.grp.procurement.model.vo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import com.gg.grp.base.model.vo.AttachmentVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 确认书下达表VO
 *
 * @author shan
 * @date 2025-11-12
 */
@Data
@Schema(description = "确认书下达表返回对象")
public class ConfirmationNoticeVO {

    @Schema(description = "主键ID")
    private Long confirmationId;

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

    @Schema(description = "项目编号")
    private String xmbh;

    @Schema(description = "项目名称")
    private String xmmc;

    @Schema(description = "采购方案编号")
    private String cgfabh;

    @Schema(description = "采购方案名称")
    @JSONField(name = "cgfamc")
    private String cgfamc;

    @Schema(description = "采购内容名称")
    @JSONField(name = "cgnrmc")
    private String cgnrmc;

    @Schema(description = "采购方案金额(元)")
    @JSONField(name = "cgMoney")
    private BigDecimal cgfaje;

    @Schema(description = "确认书金额(元)")
    private BigDecimal qrsje;

    @Schema(description = "确认书编号")
    private String qrsbh;

    @Schema(description = "关联项目申购信息")
    private String glxmsgxx;

    @Schema(description = "确认书下达时间")
    private String xdsj;

    @Schema(description = "责任部门代码")
    private String sybmdm;

    @Schema(description = "责任部门名称")
    private String sybmmc;

    @Schema(description = "项目负责人代码")
    private String xmfzrdm;

    @Schema(description = "项目负责人名称")
    private String xmfzrmc;

    @Schema(description = "资金计划预算")
    private String zjjhys;

    @Schema(description = "审核状态")
    private Integer shzt;

    @Schema(description = "申报日期")
    private LocalDateTime sbsj;

    @Schema(description = "采购类型名称")
    private String cglxmc;

    @Schema(description = "采购类型代码")
    private String cglxdm;

    @Schema(description = "下达状态")
    private String xdzt;

    @JSONField(name = "state",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    @Schema(description = "审核状态（已保存，已提交，审核中，已终审，已退回，已暂存）")
    private String state;

    @JSONField(name = "cgfaFileList")
    @Schema(description = "采购方案附件")
    private List<AttachmentVO> cgfaFileList;

    /**
     * 文件列表
     */
    @JSONField(name = "fileDownloadList")
    @Schema(description = "文件列表")
    private JSONArray fileDownloadList;

}

