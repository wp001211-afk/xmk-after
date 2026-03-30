package com.gg.grp.budget.model;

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
 * @createTime: 2026/03/27 14:29
 * @description:
 * @version: v1.0
 */
/**
 * 资金匹配项目目录表
 */
@Schema(description="资金匹配项目目录表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "JSXMK.FUND_MATCH_PROJECT_ML")
public class FundMatchProjectMlEntity implements Serializable {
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
     * 项目申报年度
     */
    @TableField(value = "SBND")
    @Schema(description="项目申报年度")
    private String sbnd;

    /**
     * 项目专项类型代码
     */
    @TableField(value = "ZXLXDM")
    @Schema(description="项目专项类型代码")
    private String zxlxdm;

    /**
     * 项目专项类型名称
     */
    @TableField(value = "ZXLXMC")
    @Schema(description="项目专项类型名称")
    private String zxlxmc;

    /**
     * 项目申报部门代码
     */
    @TableField(value = "SBBMDM")
    @Schema(description="项目申报部门代码")
    private String sbbmdm;

    /**
     * 项目申报部门名称
     */
    @TableField(value = "SBBMMC")
    @Schema(description="项目申报部门名称")
    private String sbbmmc;

    /**
     * 项目负责人代码
     */
    @TableField(value = "XMFZRDM")
    @Schema(description="项目负责人代码")
    private String xmfzrdm;

    /**
     * 项目负责人名称
     */
    @TableField(value = "XMFZRMC")
    @Schema(description="项目负责人名称")
    private String xmfzrmc;

    /**
     * 项目性质
     */
    @TableField(value = "XMXZ")
    @Schema(description="项目性质")
    private String xmxz;

    /**
     * 项目资金计划预算
     */
    @TableField(value = "ZJJHYS")
    @Schema(description="项目资金计划预算")
    private BigDecimal zjjhys;

    /**
     * 项目资金计划预算金额大写
     */
    @TableField(value = "ZJJHYS_JEDX")
    @Schema(description="项目资金计划预算金额大写")
    private String zjjhysJedx;

    /**
     * 资金匹配金额
     */
    @TableField(value = "ZJPPJE")
    @Schema(description="资金匹配金额")
    private BigDecimal zjppje;

    /**
     * 资金匹配金额大写
     */
    @TableField(value = "ZJPPJE_JEDX")
    @Schema(description="资金匹配金额大写")
    private String zjppjeJedx;

    /**
     * 备注
     */
    @TableField(value = "REMARK")
    @Schema(description="备注")
    private String remark;

    /**
     * 审核状态
     */
    @TableField(value = "SHZT")
    @Schema(description="审核状态")
    private Integer shzt;

    /**
     * 填报人代码
     */
    @TableField(value = "TBRDM")
    @Schema(description="填报人代码")
    private String tbrdm;

    /**
     * 填报人名称
     */
    @TableField(value = "TBRMC")
    @Schema(description="填报人名称")
    private String tbrmc;

    /**
     * 填报部门代码
     */
    @TableField(value = "TBBMDM")
    @Schema(description="填报部门代码")
    private String tbbmdm;

    /**
     * 填报部门名称
     */
    @TableField(value = "TBBMMC")
    @Schema(description="填报部门名称")
    private String tbbmmc;

    /**
     * 送审人ID
     */
    @TableField(value = "SSRID")
    @Schema(description="送审人ID")
    private String ssrid;

    /**
     * 送审人名称
     */
    @TableField(value = "SSRMC")
    @Schema(description="送审人名称")
    private String ssrmc;

    /**
     * 送审日期
     */
    @TableField(value = "SSRQ")
    @Schema(description="送审日期")
    private LocalDateTime ssrq;

    /**
     * 审核流程代码
     */
    @TableField(value = "FLOW_CODE")
    @Schema(description="审核流程代码")
    private String flowCode;

    /**
     * 当前审核节点
     */
    @TableField(value = "CURRENT_SHJD")
    @Schema(description="当前审核节点")
    private Integer currentShjd;

    /**
     * 下一审核节点
     */
    @TableField(value = "NEXT_SHJD")
    @Schema(description="下一审核节点")
    private Integer nextShjd;

    /**
     * 审核人ID
     */
    @TableField(value = "SHRID")
    @Schema(description="审核人ID")
    private String shrid;

    /**
     * 审核人名称
     */
    @TableField(value = "SHRMC")
    @Schema(description="审核人名称")
    private String shrmc;

    /**
     * 审核日期
     */
    @TableField(value = "SHRQ")
    @Schema(description="审核日期")
    private LocalDateTime shrq;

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
    private Boolean del;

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