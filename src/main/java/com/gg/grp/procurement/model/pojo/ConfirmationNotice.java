package com.gg.grp.procurement.model.pojo;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.gg.grp.base.model.Entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * 确认书下达表对象 CONFIRMATION_NOTICE
 * 
 * @author shan
 * @date 2025-11-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("CONFIRMATION_NOTICE")
public class ConfirmationNotice extends BaseEntity {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID（序列自动生成） */
    @TableId(value = "CONFIRMATION_ID", type = IdType.AUTO)
    private Long confirmationId;

    /** 单据编号 */
    @TableField("DJBH")
    private String djbh;

    /** 会计年度 */
    @TableField("KJND")
    private String kjnd;

    /** 送审人ID */
    @TableField("SSRID")
    private String ssrid;

    /** 送审人名称 */
    @TableField("SSRMC")
    private String ssrmc;

    /** 送审日期 */
    @TableField("SSRQ")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime ssrq;

    /** 审核流程代码 */
    @TableField("FLOW_CODE")
    private String flowCode;

    /** 当前审核节点 */
    @TableField("CURRENT_SHJD")
    private Integer currentShjd;

    /** 下一审核节点 */
    @TableField("NEXT_SHJD")
    private Integer nextShjd;

    /** 审核人ID */
    @TableField("SHRID")
    private String shrid;

    /** 审核人名称 */
    @TableField("SHRMC")
    private String shrmc;

    /** 审核日期 */
    @TableField("SHRQ")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime shrq;

    /** 审核状态（默认值1） */
    @TableField("SHZT")
    private Integer shzt;

    /** 公司/机构代码 */
    @TableField("GSDM")
    private String gsdm;

    /** 填报部门代码 */
    @TableField("TBBMDM")
    private String tbbmdm;

    /** 填报部门名称 */
    @TableField("TBBMMC")
    private String tbbmmc;
    /** 填报人ID */
    @TableField("TBRDM")
    private String tbrdm;

    /** 填报人名称 */
    @TableField("TBRMC")
    private String tbrmc;

    /** 项目编号 */
    @TableField("XMBH")
    private String xmbh;

    /** 项目名称 */
    @TableField("XMMC")
    private String xmmc;

    /** 采购方案编号 */
    @TableField("CGFABH")
    private String cgfabh;

    /** 采购内容名称 */
    @TableField("CGNRMC")
    private String cgnrmc;

    /** 采购方案金额(元) */
    @TableField("CGFAJE")
    private BigDecimal cgfaje;

    /** 确认书金额(元) */
    @TableField("QRSJE")
    private BigDecimal qrsje;

    /** 确认书编号 */
    @TableField("QRSBH")
    private String qrsbh;

    /** 关联项目申购信息 */
    @TableField("GLXMSGXX")
    private String glxmsgxx;

    /** 确认书下达时间 */
    @TableField("XDSJ")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date xdsj;

    /** 删除标志（0-未删除，1-已删除） */
    @TableField("DEL")
    @TableLogic(value = "0", delval = "1")
    private Integer del;

    @TableField("CREATE_TIME")
    private Date createTime;
}

