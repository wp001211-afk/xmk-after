package com.gg.grp.argument.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2026/04/13 15:41
 * @description:
 * @version: v1.0
 */

/**
 * 论证管理-项目-专家意见表
 */
@Schema(description="论证管理-项目-专家意见表")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LzglXmZjyjDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @Schema(description="主键ID")
    private Long id;

    /**
     * 公司代码
     */
    @Schema(description="公司代码")
    private String gsdm;

    /**
     * 会计年度
     */
    @Schema(description="会计年度")
    private String kjnd;

    /**
     * 单据编号
     */
    @Schema(description="单据编号")
    private String djbh;

    /**
     * 项目编号
     */
    @Schema(description="项目编号")
    private String xmbh;

    /**
     * 项目名称
     */
    @Schema(description="项目名称")
    private String xmmc;

    /**
     * 序号
     */
    @Schema(description="序号")
    private Long xh;

    /**
     * 专家代码
     */
    @Schema(description="专家代码")
    private String zjdm;

    /**
     * 专家姓名
     */
    @Schema(description="专家姓名")
    private String zjxm;

    /**
     * 专家意见
     */
    @Schema(description="专家意见")
    private String zjyj;

    /**
     * 单据类型
     */
    @Schema(description="单据类型")
    private Long djlx;

    /**
     * 论证方式
     */
    @Schema(description="论证方式")
    private String lzfs;

    /**
     * 创建人ID
     */
    @Schema(description="创建人ID")
    private String createPeopleId;

    /**
     * 创建人名称
     */
    @Schema(description="创建人名称")
    private String createPeopleName;

    /**
     * 创建时间
     */
    @Schema(description="创建时间")
    private LocalDateTime createTime;

    /**
     * 修改人ID
     */
    @Schema(description="修改人ID")
    private String updatePeopleId;

    /**
     * 修改人名称
     */
    @Schema(description="修改人名称")
    private String updatePeopleName;

    /**
     * 修改时间
     */
    @Schema(description="修改时间")
    private LocalDateTime updateTime;

    /**
     * 是否删除
     */
    @Schema(description="是否删除")
    private String del;

    /**
     * 删除人ID
     */
    @Schema(description="删除人ID")
    private String delPeopleId;

    /**
     * 删除人名称
     */
    @Schema(description="删除人名称")
    private String delPeopleName;

    /**
     * 删除时间
     */
    @Schema(description="删除时间")
    private LocalDateTime delTime;
}