package com.gg.grp.budget.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/02/04 17:51
 *  预算申请信息主表
 * @version: v1.0
 */
@Schema(description="预算申请信息主表")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class YssqMlVO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @Schema(description="主键ID")
    @JSONField(name = "id")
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
     * 预算申请单据编号
     */
    @JSONField(name = "djbh")
    @Schema(description="预算申请单据编号")
    private String djbh;

    /**
     * 项目编号
     */
    @JSONField(name = "xmbh")
    @Schema(description="项目编号")
    private String xmbh;

    /**
     * 项目名称
     */
    @JSONField(name = "xmmc")
    @Schema(description="项目名称")
    private String xmmc;

    /**
     * 项目申报年度
     */
    @JSONField(name = "sbnd")
    @Schema(description="项目申报年度")
    private String sbnd;

    /**
     * 项目申报时间
     */
    @JSONField(name = "sbsj")
    @Schema(description="项目申报时间")
    private LocalDateTime sbsj;
    /**
     * 专项代码
     */
    @JSONField(name = "zxdm")
    @Schema(description="专项代码")
    private String zxdm;

    /**
     * 专项名称
     */
    @JSONField(name = "zxmc")
    @Schema(description="专项名称")
    private String zxmc;

    /**
     * 专项类型代码
     */
    @JSONField(name = "zxlxdm")
    @Schema(description="专项类型代码")
    private String zxlxdm;

    /**
     * 专项类型名称
     */
    @JSONField(name = "zxlxmc")
    @Schema(description="专项类型名称")
    private String zxlxmc;

    /**
     * 申报人代码
     */
    @JSONField(name = "tbrdm")
    @Schema(description="申报人代码")
    private String tbrdm;

    /**
     * 申报人名称
     */
    @JSONField(name = "tbrmc")
    @Schema(description="申报人名称")
    private String tbrmc;

    /**
     * 申报部门代码
     */
    @JSONField(name = "sbbmdm")
    @Schema(description="申报部门代码")
    private String tbbmdm;

    /**
     * 申报部门名称
     */
    @JSONField(name = "sbbmmc")
    @Schema(description="申报部门名称")
    private String tbbmmc;

    /**
     * 建设参与部门代码
     */
    @JSONField(name = "jscybmdm")
    @Schema(description="建设参与部门代码")
    private String jscybmdm;

    /**
     * 建设参与部门名称
     */
    @JSONField(name = "jscybmmc")
    @Schema(description="建设参与部门名称")
    private String jscybmmc;

    /**
     * 项目负责人代码
     */
    @JSONField(name = "xmfzrdm")
    @Schema(description="项目负责人代码")
    private List<String> xmfzrdm;

    private String fzrdm;


    /**
     * 项目负责人名称
     */
    @JSONField(name = "xmfzrmc")
    @Schema(description="项目负责人名称")
    private List<String> xmfzrmc;

    private String fzrmc;

    /**
     * 项目负责人联系电话
     */
    @Schema(description="项目负责人联系电话")
    private String xmfzrPhone;

    /**
     * 项目性质代码
     */
    @JSONField(name = "xmxzdm")
    @Schema(description="项目性质代码")
    private List<String> xmxzdm;

    private String xmxzCode;

    /**
     * 项目性质名称
     */
    @JSONField(name = "xmxzmc")
    @Schema(description="项目性质名称")
    private List<String> xmxzmc;

    private String xmxzName;

    /**
     * 资金计划预算-项目申报金额
     */
    @JSONField(name = "zjjhys")
    @Schema(description="资金计划预算-项目申报金额")
    private BigDecimal xmsbje;

    /**
     * 项目申报金额大写
     */
    @JSONField(name = "xmsbjeJedx")
    @Schema(description="项目申报金额大写")
    private String xmsbjeJedx;

    /**
     * 预算申请金额
     */
    @JSONField(name = "yssqje")
    @Schema(description="预算申请金额")
    private BigDecimal yssqje;

    /**
     * 预算申请金额大学
     */
    @JSONField(name = "yssqjeJedx")
    @Schema(description="预算申请金额大学")
    private String yssqjeJedx;

    /**
     * 预算批复金额
     */
    @JSONField(name = "yspfje")
    @Schema(description="预算批复金额")
    private BigDecimal yspfje;

    /**
     * 预算批复金额大写
     */
    @Schema(description="预算批复金额大写")
    private String yspfjeJedx;

    /**
     * 项目开始时间
     */
    @JSONField(name = "projectBeginTime")
    @Schema(description="项目开始时间")
    private LocalDateTime projectBeginTime;

    /**
     * 项目结束时间
     */
    @JSONField(name = "projectEndTime")
    @Schema(description="项目结束时间")
    private LocalDateTime projectEndTime;

    /**
     * 项目周期
     */
    @JSONField(name = "xmzq")
    @Schema(description="项目周期")
    private Integer xmzq;

    /**
     * 使用类型代码
     */
    @JSONField(name = "sylxdm")
    @Schema(description="使用类型代码")
    private String sylxdm;

    /**
     * 使用类型名称
     */
    @JSONField(name = "sylxmc")
    @Schema(description="使用类型名称")
    private String sylxmc;

    /**
     * 使用部门代码
     */
    @JSONField(name = "sybmdm")
    @Schema(description="使用部门代码")
    private String sybmdm;

    /**
     * 使用部门名称
     */
    @JSONField(name = "sybmmc")
    @Schema(description="使用部门名称")
    private String sybmmc;

    /**
     * 拟定系统管理员代码
     */
    @JSONField(name = "ndxtglydm")
    @Schema(description="拟定系统管理员代码")
    private String ndxtglydm;

    /**
     * 拟定系统管理员名称
     */
    @JSONField(name = "ndxtglymc")
    @Schema(description="拟定系统管理员名称")
    private String ndxtglymc;

    /**
     * 是否需要服务器
     */
    @JSONField(name = "isNeedFwq")
    @Schema(description="是否需要服务器")
    private String isNeedFwq;

    /**
     * 关联服务器
     */
    @JSONField(name = "glfwq")
    @Schema(description="关联服务器")
    private String glfwq;

    /**
     * 预算申请时间
     */
    @JSONField(name = "yssqsj")
    @Schema(description="预算申请时间")
    private LocalDateTime yssqsj;

    /**
     * 备注
     */
    @JSONField(name = "remark")
    @Schema(description="备注")
    private String remark;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    @JSONField(name = "shzt")
    @Schema(description="审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存，7已拒绝）")
    private Integer shzt;


    @JSONField(name = "state",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    @Schema(description="审核状态(已保存，已提交,审核中，已终审，已退回，已暂存,已拒绝)")
    private String state;

    /**
     * 预算申请状态
     */
    @JSONField(name = "yssqState")
    @Schema(description="预算申请状态")
    private String yssqState;

//    /**
//     * 送审人ID
//     */
//    @Schema(description="送审人ID")
//    private String ssrid;
//
//    /**
//     * 送审人名称
//     */
//    @Schema(description="送审人名称")
//    private String ssrmc;
//
//    /**
//     * 送审日期
//     */
//    @Schema(description="送审日期")
//    private LocalDateTime ssrq;
//
//    /**
//     * 审核流程代码
//     */
//    @Schema(description="审核流程代码")
//    private String flowCode;
//
//    /**
//     * 当前审核节点
//     */
//    @Schema(description="当前审核节点")
//    private BigDecimal currentShjd;
//
//    /**
//     * 下一审核节点
//     */
//    @Schema(description="下一审核节点")
//    private BigDecimal nextShjd;
//
//    /**
//     * 审核人ID
//     */
//    private String shrid;
//
//    /**
//     * 审核人名称
//     */
//    @Schema(description="审核人名称")
//    private String shrmc;
//
//    /**
//     * 审核日期
//     */
//    @Schema(description="审核日期")
//    private LocalDateTime shrq;
//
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
//     * 是否删除（0未删除 1删除）
//     */
//    @TableField(value = "DEL")
//    private BigDecimal del;
}