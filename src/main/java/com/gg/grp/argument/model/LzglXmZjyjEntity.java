package com.gg.grp.argument.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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
@TableName(value = "JSXMK.LZGL_XM_ZJYJ")
public class LzglXmZjyjEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
    @Schema(description="主键ID")
    private Long id;

    /**
     * 公司代码
     */
    @TableField(value = "GSDM")
    @Schema(description="公司代码")
    private String gsdm;

    /**
     * 会计年度
     */
    @TableField(value = "KJND")
    @Schema(description="会计年度")
    private String kjnd;

    /**
     * 单据编号
     */
    @TableField(value = "DJBH")
    @Schema(description="单据编号")
    private String djbh;

    /**
     * 项目编号
     */
    @TableField(value = "XMBH")
    @Schema(description="项目编号")
    private String xmbh;

    /**
     * 项目名称
     */
    @TableField(value = "XMMC")
    @Schema(description="项目名称")
    private String xmmc;

    /**
     * 序号
     */
    @TableField(value = "XH")
    @Schema(description="序号")
    private Long xh;

    /**
     * 专家代码
     */
    @TableField(value = "ZJDM")
    @Schema(description="专家代码")
    private String zjdm;

    /**
     * 专家姓名
     */
    @TableField(value = "ZJXM")
    @Schema(description="专家姓名")
    private String zjxm;

    /**
     * 专家意见
     */
    @TableField(value = "ZJYJ")
    @Schema(description="专家意见")
    private String zjyj;

    /**
     * 单据类型
     */
    @TableField(value = "DJLX")
    @Schema(description="单据类型")
    private Long djlx;

    /**
     * 论证方式
     */
    @TableField(value = "LZFS")
    @Schema(description="论证方式")
    private String lzfs;

    /**
     * 创建人ID
     */
    @TableField(value = "CREATE_PEOPLE_ID")
    @Schema(description="创建人ID")
    private String createPeopleId;

    /**
     * 创建人名称
     */
    @TableField(value = "CREATE_PEOPLE_NAME")
    @Schema(description="创建人名称")
    private String createPeopleName;

    /**
     * 创建时间
     */
    @TableField(value = "CREATE_TIME")
    @Schema(description="创建时间")
    private LocalDateTime createTime;

    /**
     * 修改人ID
     */
    @TableField(value = "UPDATE_PEOPLE_ID")
    @Schema(description="修改人ID")
    private String updatePeopleId;

    /**
     * 修改人名称
     */
    @TableField(value = "UPDATE_PEOPLE_NAME")
    @Schema(description="修改人名称")
    private String updatePeopleName;

    /**
     * 修改时间
     */
    @TableField(value = "UPDATE_TIME")
    @Schema(description="修改时间")
    private LocalDateTime updateTime;

    /**
     * 是否删除
     */
    @TableField(value = "DEL")
    @Schema(description="是否删除")
    private String del;

    /**
     * 删除人ID
     */
    @TableField(value = "DEL_PEOPLE_ID")
    @Schema(description="删除人ID")
    private String delPeopleId;

    /**
     * 删除人名称
     */
    @TableField(value = "DEL_PEOPLE_NAME")
    @Schema(description="删除人名称")
    private String delPeopleName;

    /**
     * 删除时间
     */
    @TableField(value = "DEL_TIME")
    @Schema(description="删除时间")
    private LocalDateTime delTime;
}