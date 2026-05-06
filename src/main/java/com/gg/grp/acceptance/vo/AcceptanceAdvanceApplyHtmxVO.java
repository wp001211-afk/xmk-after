package com.gg.grp.acceptance.vo;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2026/04/17 18:30
 * @description:
 * @version: v1.0
 */
@Schema(description = "预验收申请合同明细VO")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AcceptanceAdvanceApplyHtmxVO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @JSONField(name = "id")
    @Schema(description = "主键ID")
    private Long id;

    /**
     * 公司代码
     */
    @JSONField(name = "gsdm")
    @Schema(description = "公司代码")
    private String gsdm;

    /**
     * 会计年度
     */
    @JSONField(name = "kjnd")
    @Schema(description = "会计年度")
    private String kjnd;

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
     * 合同编号
     */
    @JSONField(name = "htbh")
    @Schema(description = "合同编号")
    private String htbh;

    /**
     * 合同名称
     */
    @JSONField(name = "htmc")
    @Schema(description = "合同名称")
    private String htmc;

    /**
     * 合同金额
     */
    @JSONField(name = "htje")
    @Schema(description = "合同金额")
    private BigDecimal htje;

    /**
     * 合同金额大写
     */
    @JSONField(name = "htjeJedx")
    @Schema(description = "合同金额大写")
    private String htjeJedx;

    /**
     * 合同说明
     */
    @JSONField(name = "htsm")
    @Schema(description = "合同说明")
    private String htsm;

    /**
     * 序号
     */
    @JSONField(name = "xh")
    @Schema(description = "序号")
    private Long xh;

    /**
     * 创建人ID
     */
    @JSONField(name = "createPeopleId")
    @Schema(description = "创建人ID")
    private String createPeopleId;

    /**
     * 创建人名称
     */
    @JSONField(name = "createPeopleName")
    @Schema(description = "创建人名称")
    private String createPeopleName;

    /**
     * 创建时间
     */
    @JSONField(name = "createTime", format = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    /**
     * 修改人ID
     */
    @JSONField(name = "updatePeopleId")
    @Schema(description = "修改人ID")
    private String updatePeopleId;

    /**
     * 修改人名称
     */
    @JSONField(name = "updatePeopleName")
    @Schema(description = "修改人名称")
    private String updatePeopleName;

    /**
     * 修改时间
     */
    @JSONField(name = "updateTime", format = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    /**
     * 是否删除
     */
    @JSONField(name = "del")
    @Schema(description = "是否删除")
    private String del;

    /**
     * 删除人ID
     */
    @JSONField(name = "delPeopleId")
    @Schema(description = "删除人ID")
    private String delPeopleId;

    /**
     * 删除人名称
     */
    @JSONField(name = "delPeopleName")
    @Schema(description = "删除人名称")
    private String delPeopleName;

    /**
     * 删除时间
     */
    @JSONField(name = "delTime", format = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "删除时间")
    private LocalDateTime delTime;
}
