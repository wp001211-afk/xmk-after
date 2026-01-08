package com.gg.grp.budget.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 预算申报-绩效目标表（对应预算申报时的年度绩效表）
 * @TableName HBG_JXMB
 */
@TableName(value ="HBG_JXMB")
@Data
public class HbgJxmbVO {
    /**
     * 主键ID
     */
    @JSONField(name = "uid")
    @Schema(description = "主键ID")
    private Long id;

//    /**
//     * 公司代码
//     */
//    private String gsdm;
//
//    /**
//     * 会计年度
//     */
//    private String kjnd;

    /**
     * 预算单据编号
     */
    @JSONField(name = "djbh")
    @Schema(description = "预算单据编号")
    private String djbh;

    /**
     * 项目编号
     */
    @JSONField(name = "xmbh")
    @Schema(description = "项目编号")
    private String xmbh;

    /**
     * 项目内容
     */
    @JSONField(name = "xmnr")
    @Schema(description = "项目内容")
    private String xmnr;

    /**
     * 项目金额
     */
    @JSONField(name = "xmje")
    @Schema(description = "项目金额")
    private BigDecimal xmje;

    /**
     * 年度绩效目标
     */
    @JSONField(name = "ndjxmb")
    @Schema(description = "年度绩效目标")
    private String ndjxmb;

    /**
     * 备注
     */
    @JSONField(name = "remark")
    @Schema(description = "备注")
    private String remark;

//    /**
//     * 创建人ID
//     */
//    private String createPeopleId;
//
//    /**
//     * 创建人名称
//     */
//    private String createPeopleName;
//
//    /**
//     * 创建时间
//     */
//    private LocalDateTime createTime;
//
//    /**
//     * 修改人ID
//     */
//    private String updatePeopleId;
//
//    /**
//     * 修改人名称
//     */
//    private String updatePeopleName;
//
//    /**
//     * 修改时间
//     */
//    private LocalDateTime updateTime;
//
//    /**
//     * 删除人ID
//     */
//    private String delPeopleId;
//
//    /**
//     * 删除人名称
//     */
//    private String delPeopleName;
//
//    /**
//     * 删除时间
//     */
//    private LocalDateTime delTime;
}