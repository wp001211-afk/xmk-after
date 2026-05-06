package com.gg.grp.procurement.model.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.gg.grp.base.model.Entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 招标文件上传表对象 BID_DOCUMENT_UPLOAD
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("BID_DOCUMENT_UPLOAD")
public class BidDocumentUpload extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 主键ID（序列自动生成） */
    @TableId(value = "BID_ID", type = IdType.AUTO)
    private Long bidId;

    /** 单据编号 */
    @TableField("DJBH")
    private String djbh;

    /** 项目编号 */
    @TableField("XMBH")
    private String xmbh;

    /** 会计年度 */
    @TableField("KJND")
    private String kjnd;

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

    /** 项目名称 */
    @TableField("XMMC")
    private String xmmc;

    /** 项目负责人 */
    @TableField("XMFZRMC")
    private String xmfzrmc;

    /** 申报部门 */
    @TableField("SBBM")
    private String sbbm;

    /** 负责人联系方式 */
    @TableField("FZRLXFS")
    private String fzrlxfs;

    /** 标书编号 */
    @TableField("BSBH")
    private String bsbh;

    /** 开标时间 */
    @TableField("KBSJ")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime kbsj;

    /** 开标地点 */
    @TableField("KBDD")
    private String kbdd;

    /** 删除标志（0-未删除，1-已删除） */
    @TableField("DEL")
    @TableLogic(value = "0", delval = "1")
    private Integer del;

    /** 采购方案编号 */
    @TableField("CGFABH")
    private String cgfabh;

    @TableField("CREATE_TIME")
    private Date createTime;
}


