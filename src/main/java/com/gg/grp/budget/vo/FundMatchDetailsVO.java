package com.gg.grp.budget.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2026/03/27 14:33
 * @description:
 * @version: v1.0
 */
/**
 * 资金匹配明细表
 */
@Schema(description="资金匹配明细表")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FundMatchDetailsVO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @Schema(description="主键ID")
    @JSONField(name = "uid")
    private Long id;

//    /**
//     * 公司代码
//     */
//    @Schema(description="公司代码")
//    private String gsdm;
//
//    /**
//     * 会计年度
//     */
//    @Schema(description="会计年度")
//    private String kjnd;

    /**
     * 单据编号
     */
    @Schema(description="单据编号")
    private String djbh;

    /**
     * 资金来源代码
     */
    @Schema(description="资金来源代码")
    private String zjlydm;

    /**
     * 资金来源名称
     */
    @Schema(description="资金来源名称")
    private String zjlymc;

    /**
     * 匹配资金金额
     */
    @Schema(description="匹配资金金额")
    private BigDecimal ppzjje;

    /**
     * 匹配资金金额大写
     */
    @Schema(description="匹配资金金额大写")
    private String ppzjjeJedx;

    /**
     * 资金匹配比例
     */
    @Schema(description="资金匹配比例")
    private String zjppbl;

    /**
     * 资金到账状态
     */
    @Schema(description="资金到账状态")
    private String zjdzzt;

    /**
     * 资金预计到账日期
     */
    @Schema(description="资金预计到账日期")
    private LocalDateTime zjyjdzrq;

    /**
     * 序号
     */
    @Schema(description="序号")
    private Integer xh;

//    /**
//     * 创建人ID
//     */
//    @Schema(description="创建人ID")
//    private String createPeopleId;
//
//    /**
//     * 创建人名称
//     */
//    @Schema(description="创建人名称")
//    private String createPeopleName;
//
//    /**
//     * 创建时间
//     */
//    @Schema(description="创建时间")
//    private LocalDateTime createTime;
//
//    /**
//     * 修改人ID
//     */
//    @Schema(description="修改人ID")
//    private String updatePeopleId;
//
//    /**
//     * 修改人名称
//     */
//    @Schema(description="修改人名称")
//    private String updatePeopleName;
//
//    /**
//     * 修改时间
//     */
//    @Schema(description="修改时间")
//    private LocalDateTime updateTime;
//
//    /**
//     * 是否删除
//     */
//    @Schema(description="是否删除")
//    private String del;
//
//    /**
//     * 删除人ID
//     */
//    @Schema(description="删除人ID")
//    private String delPeopleId;
//
//    /**
//     * 删除人名称
//     */
//    @Schema(description="删除人名称")
//    private String delPeopleName;
//
//    /**
//     * 删除时间
//     */
//    @Schema(description="删除时间")
//    private LocalDateTime delTime;
}