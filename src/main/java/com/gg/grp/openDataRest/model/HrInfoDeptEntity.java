package com.gg.grp.openDataRest.model;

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
 * @createTime: 2026/02/27 9:05
 * @description: 人事信息部门（单位）基本数据
 * @version: v1.0
 */
@Schema(description="人事信息部门（单位）基本数据")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "JSXMK.HR_INFO_DEPT")
public class HrInfoDeptEntity implements Serializable {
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
     * 单位号
     */
    @TableField(value = "DWH")
    @Schema(description="单位号")
    private String dwh;

    /**
     * 单位名称
     */
    @TableField(value = "DWMC")
    @Schema(description="单位名称")
    private String dwmc;

    /**
     * 单位英文名称
     */
    @TableField(value = "DWYWMC")
    @Schema(description="单位英文名称")
    private String dwywmc;

    /**
     * 单位简称
     */
    @TableField(value = "DWJC")
    @Schema(description="单位简称")
    private String dwjc;

    /**
     * 单位英文简称
     */
    @TableField(value = "DWYWJC")
    @Schema(description="单位英文简称")
    private String dwywjc;

    /**
     * 单位简拼
     */
    @TableField(value = "DWJP")
    @Schema(description="单位简拼")
    private String dwjp;

    /**
     * 单位地址
     */
    @TableField(value = "DWDZ")
    @Schema(description="单位地址")
    private String dwdz;

    /**
     * 隶属单位号
     */
    @TableField(value = "LSDWH")
    @Schema(description="隶属单位号")
    private String lsdwh;

    /**
     * 单位类别码
     */
    @TableField(value = "DWLBM")
    @Schema(description="单位类别码")
    private String dwlbm;

    /**
     * 单位办别码
     */
    @TableField(value = "DWBBM")
    @Schema(description="单位办别码")
    private String dwbbm;

    /**
     * 单位有效标识，1是(有效)0否(失效)
     */
    @TableField(value = "DWYXBS")
    @Schema(description="单位有效标识，1是(有效)0否(失效)")
    private String dwyxbs;

    /**
     * 失效日期
     */
    @TableField(value = "SXRQ")
    @Schema(description="失效日期")
    private String sxrq;

    /**
     * 是否实体，1是0否（即虚体）
     */
    @TableField(value = "SFST")
    @Schema(description="是否实体，1是0否（即虚体）")
    private String sfst;

    /**
     * 建立年月，格式YYYYMM
     */
    @TableField(value = "JLNY")
    @Schema(description="建立年月，格式YYYYMM")
    private String jlny;

    /**
     * 单位行政负责人工号
     */
    @TableField(value = "DWXZFZRH")
    @Schema(description="单位行政负责人工号")
    private String dwxzfzrh;

    /**
     * 单位组织负责人工号
     */
    @TableField(value = "DWZZHZRH")
    @Schema(description="单位组织负责人工号")
    private String dwzzhzrh;

    /**
     * 办公地点
     */
    @TableField(value = "BGDD")
    @Schema(description="办公地点")
    private String bgdd;

    /**
     * 邮政编码
     */
    @TableField(value = "YZBM")
    @Schema(description="邮政编码")
    private String yzbm;

    /**
     * 电子信箱
     */
    @TableField(value = "DZXX")
    @Schema(description="电子信箱")
    private String dzxx;

    /**
     * 数据来源
     */
    @TableField(value = "SJLY")
    @Schema(description="数据来源")
    private String sjly;

    /**
     * 分管领导
     */
    @TableField(value = "FGLD")
    @Schema(description="分管领导")
    private String fgld;

    /**
     * 单位顺序
     */
    @TableField(value = "DWSX")
    @Schema(description="单位顺序")
    private String dwsx;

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
}