package com.gg.grp.project.vo;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 11:43
 * @description:
 * @version: v1.0
 */
@Data
public class PmsFundsSourceVO {
    /**
     * 主键ID
     */
    @JSONField(name = "xh")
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
    private Integer xmlsh;

    /**
     * 项目编号
     */
    @JSONField(name = "xmbh")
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
    private String zxdm;

    /**
     * 专项名称
     */
    @JSONField(name = "zxmc")
    private String zxmc;

    /**
     * 年度
     */
    @JSONField(name = "zjnd")
    private String zjnd;

    /**
     * 专项类型代码
     */
    @JSONField(name = "zxlxdm")
    private String zxlxdm;

    /**
     * 专项类型名称
     */
    @JSONField(name = "zxlxmc")
    private String zxlxmc;

    /**
     * 金额
     */
    @JSONField(name = "je")
    private BigDecimal je;

    /**
     * 预算内金额
     */
    @JSONField(name = "ysnje")
    private BigDecimal ysnje;

    /**
     * 备注
     */
    @JSONField(name = "remark")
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
