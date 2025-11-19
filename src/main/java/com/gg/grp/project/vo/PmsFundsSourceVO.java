package com.gg.grp.project.vo;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 11:43
 * @description:
 * @version: v1.0
 */
@Data
@Schema(description = "资金来源信息")
public class PmsFundsSourceVO {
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
     * 项目流水号
     */
    @JSONField(name = "xmlsh")
    @Schema(description = "项目流水号")
    private Integer xmlsh;

    /**
     * 项目编号
     */
    @JSONField(name = "xmbh")
    @Schema(description = "项目编号")
    private String xmbh;

//    /**
//     * 序号
//     */
//    @JSONField(name = "xh")
//    private Integer xh;

    /**
     * 专项代码
     */
    @JSONField(name = "zxdm")
    @Schema(description = "专项代码")
    private String zxdm;

    /**
     * 专项名称
     */
    @JSONField(name = "zxmc")
    @Schema(description = "专项名称")
    private String zxmc;

    /**
     * 年度
     */
    @JSONField(name = "zjnd")
    @Schema(description = "年度")
    private String zjnd;

    /**
     * 专项类型代码
     */
    @JSONField(name = "zxlxdm")
    @Schema(description = "专项类型代码")
    private String zxlxdm;

    /**
     * 专项类型名称
     */
    @JSONField(name = "zxlxmc")
    @Schema(description = "专项类型名称")
    private String zxlxmc;

    /**
     * 金额
     */
    @JSONField(name = "je")
    @Schema(description = "金额")
    private BigDecimal je;

    /**
     * 预算内金额
     */
    @JSONField(name = "ysnje")
    @Schema(description = "预算内金额")
    private BigDecimal ysnje;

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
