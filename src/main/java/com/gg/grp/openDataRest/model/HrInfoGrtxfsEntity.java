package com.gg.grp.openDataRest.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author: WangPeng
 * @createTime: 2026/02/24 11:01
 * @description:
 * @version: v1.0
 */
/**
 * 人事信息中间表——教职工个人通讯方式数据
 */
@Schema(description="人事信息中间表——教职工个人通讯方式数据")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "JSXMK.HR_INFO_GRTXFS")
public class HrInfoGrtxfsEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
    @Schema(description="主键ID")
    private BigDecimal id;


    /**
     * 创建时间
     */
    @TableField(value = "CREATE_TIME")
    @Schema(description="创建时间")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "UPDATE_TIME")
    @Schema(description="更新时间")
    private LocalDateTime updateTime;

    /**
     * 批次号，用于标识数据同步批次
     */
    @TableField(value = "BATCH_NO")
    @Schema(description="批次号，用于标识数据同步批次")
    private String batchNo;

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
     * 工号
     */
    @TableField(value = "GH")
    @Schema(description="工号")
    private String gh;

    /**
     * 邮政编码
     */
    @TableField(value = "YZBM")
    @Schema(description="邮政编码")
    private String yzbm;

    /**
     * 杭州校区办公地点，指包括省/地/县/乡/街/门牌号的详细地址
     */
    @TableField(value = "HZXQBGDZ")
    @Schema(description="杭州校区办公地点，指包括省/地/县/乡/街/门牌号的详细地址")
    private String hzxqbgdz;

    /**
     * 杭州校区办公室电话
     */
    @TableField(value = "HZXQBGDH")
    @Schema(description="杭州校区办公室电话")
    private String hzxqbgdh;

    /**
     * 萧山校区办公地点，指包括省/地/县/乡/街/门牌号的详细地址
     */
    @TableField(value = "XSXQBGDZ")
    @Schema(description="萧山校区办公地点，指包括省/地/县/乡/街/门牌号的详细地址")
    private String xsxqbgdz;

    /**
     * 萧山校区办公室电话
     */
    @TableField(value = "XSXQBGDH")
    @Schema(description="萧山校区办公室电话")
    private String xsxqbgdh;

    /**
     * 上虞校区办公地点，指包括省/地/县/乡/街/门牌号的详细地址
     */
    @TableField(value = "SYXQBGDZ")
    @Schema(description="上虞校区办公地点，指包括省/地/县/乡/街/门牌号的详细地址")
    private String syxqbgdz;

    /**
     * 上虞校区办公室电话
     */
    @TableField(value = "SYXQBGDH")
    @Schema(description="上虞校区办公室电话")
    private String syxqbgdh;

    /**
     * 移动电话
     */
    @TableField(value = "YDDH")
    @Schema(description="移动电话")
    private String yddh;

    /**
     * 传真电话
     */
    @TableField(value = "CZDH")
    @Schema(description="传真电话")
    private String czdh;

    /**
     * 电子邮件地址
     */
    @TableField(value = "DZXX")
    @Schema(description="电子邮件地址")
    private String dzxx;

    /**
     * 网络地址，如主页、博客、微博网址
     */
    @TableField(value = "WLDZ")
    @Schema(description="网络地址，如主页、博客、微博网址")
    private String wldz;

    /**
     * 即时通讯号，如 MSN/QQ 等号码
     */
    @TableField(value = "JSTXH")
    @Schema(description="即时通讯号，如 MSN/QQ 等号码")
    private String jstxh;

    /**
     * 办公短号
     */
    @TableField(value = "BGDH")
    @Schema(description="办公短号")
    private String bgdh;
}