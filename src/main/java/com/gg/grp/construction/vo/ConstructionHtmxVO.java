package com.gg.grp.construction.vo;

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
 * @createTime: 2026/03/24 8:45
 * @description:
 * @version: v1.0
 */

/**
 * 建设——合同明细表
 */
@Schema(description="建设——合同明细表")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConstructionHtmxVO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @Schema(description="主键ID")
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
     * 合同编号
     */
    @Schema(description="合同编号")
    private String htbh;

    /**
     * 合同金额
     */
    @Schema(description="合同金额")
    private BigDecimal htje;

    /**
     * 合同金额大写
     */
    @Schema(description="合同金额大写")
    private String htjeDx;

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
//
//    /**
//     * 是否删除
//     */
//    @Schema(description="是否删除")
//    private String del;
}