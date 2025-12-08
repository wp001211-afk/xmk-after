package com.gg.grp.project.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 
 * @TableName PMS_XMXX_FILE_CHANGE
 */
@TableName(value ="PMS_XMXX_FILE_CHANGE")
@Data
public class ProjectFileChangeEntity {
    /**
     * 主键ID
     */
    @TableId(value = "ID",type = IdType.AUTO)
    private Integer id;

    /**
     * 公司代码
     */
    @TableField(value = "GSDM")
    private String gsdm;

    /**
     * 会计年度
     */
    @TableField(value = "KJND")
    private String kjnd;

    /**
     * 附件ID
     */
    @TableField(value = "FJID")
    private String fjid;

    /**
     * 附件名称
     */
    @TableField(value = "FJMC")
    private String fjmc;

    /**
     * 附件存储名称
     */
    @TableField(value = "FJCCMC")
    private String fjccmc;

    /**
     * 附件类型
     */
    @TableField(value = "FJLX")
    private String fjlx;

    /**
     * 附件大小
     */
    @TableField(value = "FJDX")
    private BigDecimal fjdx;

    /**
     * 附件路径
     */
    @TableField(value = "FJLJ")
    private String fjlj;

    /**
     * 录入人ID
     */
    @TableField(value = "LRR_ID")
    private String lrrId;

    /**
     * 录入人
     */
    @TableField(value = "LRR")
    private String lrr;

    /**
     * 录入日期
     */
    @TableField(value = "LR_RQ")
    private LocalDateTime lrRq;

    /**
     * 修改人ID
     */
    @TableField(value = "XGR_ID")
    private String xgrId;

    /**
     * 修改人
     */
    @TableField(value = "XGR")
    private String xgr;

    /**
     * 修改日期
     */
    @TableField(value = "XG_RQ")
    private LocalDateTime xgRq;

    /**
     * 单据类型
     */
    @TableField(value = "DJLX")
    private String djlx;

    /**
     * 单据号
     */
    @TableField(value = "DJH")
    private String djh;

    /**
     * 变更属性 0:变更前；1变更后
     */
    @TableField(value = "BGSX")
    private Integer bgsx;

    /**
     * 
     */
    @TableField(value = "SFMX")
    private String sfmx;

    /**
     * 附件一级类型
     */
    @TableField(value = "LEVEL_ONE_TYPE")
    private String levelOneType;

    /**
     * 附件二级类型
     */
    @TableField(value = "LEVEL_TWO_TYPE")
    private String levelTwoType;

    /**
     * 附件下载地址
     */
    @TableField(value = "DOWNLOAD_URL")
    private String downloadUrl;

    /**
     * 附件预览地址
     */
    @TableField(value = "PREVIEW_URL")
    private String previewUrl;

    /**
     * 单据编号(修订单的编号)
     */
    @TableField(value = "DJBH")
    private String djbh;
}