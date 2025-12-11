package com.gg.grp.subscribe.vo;

/**
 * @author: WangPeng
 * @createTime: 2025/12/09 20:01
 * @description:
 * @version: v1.0
 */

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.model.vo.AttachmentVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Schema(description = "采购方案信息")
public class SgProcurementInformationVO {
    /**
     * 主键id
     */
    @JSONField(name = "uid")
    @Schema(description = "主键id")
    private Integer id;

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
     * 采购方案编号
     */
    @JSONField(name = "cgfabh")
    @Schema(description = "采购方案编号")
    private String cgfabh;

    /**
     * 采购方案名称
     */
    @JSONField(name = "cgfamc")
    @Schema(description = "采购方案名称")
    private String cgfamc;

    /**
     * 采购金额
     */
    @JSONField(name = "cgMoney")
    @Schema(description = "采购金额")
    private BigDecimal cgMoney;

    /**
     * 序号
     */
    @JSONField(name = "xh")
    @Schema(description = "序号")
    private Integer xh;

    /**
     * 金额大写
     */
    @JSONField(name = "jedx")
    @Schema(description = "金额大写")
    private String jedx;

    /**
     * 采购类型代码
     */
    @JSONField(name = "cglxdm")
    @Schema(description = "采购类型代码")
    private String cglxdm;

    /**
     * 采购类型名称
     */
    @JSONField(name = "cglxmc")
    @Schema(description = "采购类型名称")
    private String cglxmc;

    /**
     * 该采购方案是否需要下达确认书
     */
    @JSONField(name = "isNeedXdqrs")
    @Schema(description = "该采购方案是否需要下达确认书")
    private Boolean isNeedXdqrs;

    /**
     * 是否适宜面向中小企业
     */
    @JSONField(name = "isSymxzxqy")
    @Schema(description = "是否适宜面向中小企业")
    private Boolean isSymxzxqy;

    /**
     * 采购方案备注
     */
    @JSONField(name = "cgfaRemark")
    @Schema(description = "采购方案备注")
    private String cgfaRemark;

    /**
     * 采购意向公开连接
     */
    @JSONField(name = "cgyxgklj")
    @Schema(description = "采购意向公开连接")
    private String cgyxgklj;

    /**
     * 附件
     */
    @JSONField(name = "bmzsmjFileList")
    @Schema(description = "附件")
    private List<AttachmentVO> bmzsmjFiles;

    /**
     * 采购方案附件
     */
    @JSONField(name = "cgfaFileList")
    private List<AttachmentVO> cgfaFiles;

}
