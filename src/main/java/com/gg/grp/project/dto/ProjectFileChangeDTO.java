package com.gg.grp.project.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/06 9:50
 * @description:
 * @version: v1.0
 */
@Data
public class ProjectFileChangeDTO {
    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 公司代码
     */
    private String gsdm;

    /**
     * 会计年度
     */
    private String kjnd;

    /**
     * 附件ID
     */
    private String fjid;

    /**
     * 附件名称
     */
    private String fjmc;

    /**
     * 附件存储名称
     */
    private String fjccmc;

    /**
     * 附件类型
     */
    private String fjlx;

    /**
     * 附件大小
     */
    private BigDecimal fjdx;

    /**
     * 附件路径
     */
    private String fjlj;

    /**
     * 录入人ID
     */
    private String lrrId;

    /**
     * 录入人
     */
    private String lrr;

    /**
     * 录入日期
     */
    private LocalDateTime lrRq;

    /**
     * 修改人ID
     */
    private String xgrId;

    /**
     * 修改人
     */
    private String xgr;

    /**
     * 修改日期
     */
    private LocalDateTime xgRq;

    /**
     * 单据类型
     */
    private String djlx;

    /**
     * 单据号
     */
    private String djh;

    /**
     * 变更属性 0:变更前；1变更后
     */
    private Integer bgsx;

    /**
     *
     */
    private String sfmx;

    /**
     * 附件一级类型
     */
    private String levelOneType;

    /**
     * 附件二级类型
     */
    private String levelTwoType;

    /**
     * 附件下载地址
     */
    private String downloadUrl;

    /**
     * 附件预览地址
     */
    private String previewUrl;

    /**
     * 单据编号(修订单的编号)
     */
    private String djbh;
}
