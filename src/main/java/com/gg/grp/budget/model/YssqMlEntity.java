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
 * @createTime: 2026/02/04 17:51
 * @description:
 * @version: v1.0
 */
/**
 * 预算申请信息主表
 */
@Schema(description="预算申请信息主表")
@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "JSXMK.YSSQ_ML")
public class YssqMlEntity implements Serializable {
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
     * 预算申请单据编号
     */
    @TableField(value = "DJBH")
    @Schema(description="预算申请单据编号")
    private String djbh;

    /**
     * 项目编号
     */
    @TableField(value = "XMBH")
    @Schema(description="项目编号")
    private String xmbh;

    /**
     * 项目申报年度
     */
    @TableField(value = "SBND")
    @Schema(description="项目申报年度")
    private String sbnd;

    /**
     * 项目申报时间
     */
    @TableField(value = "SBSJ")
    @Schema(description="项目申报时间")
    private LocalDateTime sbsj;

    /**
     * 项目名称
     */
    @TableField(value = "XMMC")
    @Schema(description="项目名称")
    private String xmmc;

    /**
     * 专项代码
     */
    @TableField(value = "ZXDM")
    @Schema(description="专项代码")
    private String zxdm;

    /**
     * 专项名称
     */
    @TableField(value = "ZXMC")
    @Schema(description="专项名称")
    private String zxmc;

    /**
     * 专项类型代码
     */
    @TableField(value = "ZXLXDM")
    @Schema(description="专项类型代码")
    private String zxlxdm;

    /**
     * 专项类型名称
     */
    @TableField(value = "ZXLXMC")
    @Schema(description="专项类型名称")
    private String zxlxmc;

    /**
     * 申报人代码
     */
    @TableField(value = "TBRDM")
    @Schema(description="申报人代码")
    private String tbrdm;

    /**
     * 申报人名称
     */
    @TableField(value = "TBRMC")
    @Schema(description="申报人名称")
    private String tbrmc;

    /**
     * 申报部门代码
     */
    @TableField(value = "TBBMDM")
    @Schema(description="申报部门代码")
    private String tbbmdm;

    /**
     * 申报部门名称
     */
    @TableField(value = "TBBMMC")
    @Schema(description="申报部门名称")
    private String tbbmmc;

    /**
     * 建设参与部门代码
     */
    @TableField(value = "JSCYBMDM")
    @Schema(description="建设参与部门代码")
    private String jscybmdm;

    /**
     * 建设参与部门名称
     */
    @TableField(value = "JSCYBMMC")
    @Schema(description="建设参与部门名称")
    private String jscybmmc;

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
     * 项目负责人联系电话
     */
    @TableField(value = "XMFZR_PHONE")
    @Schema(description="项目负责人联系电话")
    private String xmfzrPhone;

    /**
     * 项目性质代码
     */
    @TableField(value = "XMXZDM")
    @Schema(description="项目性质代码")
    private String xmxzdm;

    /**
     * 项目性质名称
     */
    @TableField(value = "XMXZMC")
    @Schema(description="项目性质名称")
    private String xmxzmc;

    /**
     * 项目申报金额
     */
    @TableField(value = "XMSBJE")
    @Schema(description="项目申报金额")
    private BigDecimal xmsbje;

    /**
     * 项目申报金额大写
     */
    @TableField(value = "XMSBJE_JEDX")
    @Schema(description="项目申报金额大写")
    private String xmsbjeJedx;

    /**
     * 预算申请金额
     */
    @TableField(value = "YSSQJE")
    @Schema(description="预算申请金额")
    private BigDecimal yssqje;

    /**
     * 预算申请金额大学
     */
    @TableField(value = "YSSQJE_JEDX")
    @Schema(description="预算申请金额大学")
    private String yssqjeJedx;

    /**
     * 预算批复金额
     */
    @TableField(value = "YSPFJE")
    @Schema(description="预算批复金额")
    private BigDecimal yspfje;

    /**
     * 预算批复金额大写
     */
    @TableField(value = "YSPFJE_JEDX")
    @Schema(description="预算批复金额大写")
    private String yspfjeJedx;

    /**
     * 项目开始时间
     */
    @TableField(value = "PROJECT_BEGIN_TIME")
    @Schema(description="项目开始时间")
    private LocalDateTime projectBeginTime;

    /**
     * 项目结束时间
     */
    @TableField(value = "PROJECT_END_TIME")
    @Schema(description="项目结束时间")
    private LocalDateTime projectEndTime;

    /**
     * 项目周期
     */
    @TableField(value = "XMZQ")
    @Schema(description="项目周期")
    private Integer xmzq;

    /**
     * 使用类型代码
     */
    @TableField(value = "SYLXDM")
    @Schema(description="使用类型代码")
    private String sylxdm;

    /**
     * 使用类型名称
     */
    @TableField(value = "SYLXMC")
    @Schema(description="使用类型名称")
    private String sylxmc;

    /**
     * 使用部门代码
     */
    @TableField(value = "SYBMDM")
    @Schema(description="使用部门代码")
    private String sybmdm;

    /**
     * 使用部门名称
     */
    @TableField(value = "SYBMMC")
    @Schema(description="使用部门名称")
    private String sybmmc;

    /**
     * 拟定系统管理员代码
     */
    @TableField(value = "NDXTGLYDM")
    @Schema(description="拟定系统管理员代码")
    private String ndxtglydm;

    /**
     * 拟定系统管理员名称
     */
    @TableField(value = "NDXTGLYMC")
    @Schema(description="拟定系统管理员名称")
    private String ndxtglymc;

    /**
     * 是否需要服务器
     */
    @TableField(value = "IS_NEED_FWQ")
    @Schema(description="是否需要服务器")
    private String isNeedFwq;

    /**
     * 关联服务器
     */
    @TableField(value = "GLFWQ")
    @Schema(description="关联服务器")
    private String glfwq;

    /**
     * 预算申请时间
     */
    @TableField(value = "YSSQSJ")
    @Schema(description="预算申请时间")
    private LocalDateTime yssqsj;

    /**
     * 备注
     */
    @TableField(value = "REMARK")
    @Schema(description="备注")
    private String remark;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    @TableField(value = "SHZT")
    @Schema(description="审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）")
    private Integer shzt;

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

    /**
     * 是否删除（0未删除 1删除）
     */
    @TableField(value = "DEL")
    @Schema(description="是否删除（0未删除 1删除）")
    private Boolean del;
}