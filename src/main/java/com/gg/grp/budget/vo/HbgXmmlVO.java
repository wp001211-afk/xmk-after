package com.gg.grp.budget.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 预算申报——项目目录表
 * @TableName HBG_XMML
 */
@Data
public class HbgXmmlVO {
    /**
     * 主键ID
     */
    @JSONField(name = "uid")
    @Schema(description = "主键ID")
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
     * 预算编号
     */
    @JSONField(name = "ysbh")
    @Schema(description = "预算编号")
    private String ysbh;

    /**
     * 项目编号
     */
    @JSONField(name = "xmbh")
    @Schema(description = "项目编号")
    private String xmbh;

    /**
     * 项目名称
     */
    @JSONField(name = "xmmc")
    @Schema(description = "项目名称")
    private String xmmc;

    /**
     * 项目年度
     */
    @JSONField(name = "xmnd")
    @Schema(description = "项目年度")
    private String xmnd;

    /**
     * 项目负责人代码
     */
    @JSONField(name = "xmfzrdm")
    @Schema(description = "项目负责人代码")
    private String xmfzrdm;

    /**
     * 项目负责人名称
     */
    @JSONField(name = "xmfzrmc")
    @Schema(description = "项目负责人名称")
    private String xmfzrmc;

    /**
     * 项目负责人联系方式
     */
    @JSONField(name = "xmfzrTel")
    @Schema(description = "项目负责人联系方式")
    private String xmfzrTel;
    /**
     * 项目属性代码
     */
    @JSONField(name = "xmsxdm")
    @Schema(description = "项目属性代码")
    private String xmsxdm;

    /**
     * 项目属性名称
     */
    @JSONField(name = "xmsxmc")
    @Schema(description = "项目属性名称")
    private String xmsxmc;

    /**
     * 项目申报部门代码
     */
    @JSONField(name = "xmsbbmdm")
    @Schema(description = "项目申报部门代码")
    private String xmsbbmdm;

    /**
     * 项目申报部门名称
     */
    @JSONField(name = "xmsbbmmc")
    @Schema(description = "项目申报部门名称")
    private String xmsbbmmc;

    /**
     * 预算申报部门代码
     */
    @JSONField(name = "yssbbmdm")
    @Schema(description = "预算申报部门代码")
    private String yssbbmdm;

    /**
     * 预算申报部门名称
     */
    @JSONField(name = "yssbbmmc")
    @Schema(description = "预算申报部门名称")
    private String yssbbmmc;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    @JSONField(name = "shzt")
    @Schema(description = "审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）")
    private Integer shzt;

    @Schema(description = "审核状态 （已保存，已提交，审核中，已终审，已退回，已暂存）")
    @JSONField(name = "state",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    private String state;

    /**
     * 项目类别代码
     */
    @JSONField(name = "xmlbdm")
    @Schema(description = "项目类别代码")
    private String xmlbdm;

    /**
     * 项目类别名称
     */
    @JSONField(name = "xmlbmc")
    @Schema(description = "项目类别名称")
    private String xmlbmc;

    /**
     * 功能科目代码
     */
    @JSONField(name = "gnkmdm")
    @Schema(description = "功能科目代码")
    private String gnkmdm;

    /**
     * 功能科目名称
     */
    @JSONField(name = "gnkmmc")
    @Schema(description = "功能科目名称")
    private String gnkmmc;

    /**
     * 经济科目代码
     */
    @JSONField(name = "jjkmdm")
    @Schema(description = "经济科目代码")
    private String jjkmdm;

    /**
     * 经济科目名称
     */
    @JSONField(name = "jjkmmc")
    @Schema(description = "经济科目名称")
    private String jjkmmc;

    /**
     * 项目分类代码
     */
    @JSONField(name = "xmfldm")
    @Schema(description = "项目分类代码")
    private String xmfldm;

    /**
     * 项目分类名称
     */
    @JSONField(name = "xmflmc")
    @Schema(description = "项目分类名称")
    private String xmflmc;

    /**
     * 项目申报金额
     */
    @JSONField(name = "xmsbje")
    @Schema(description = "项目申报金额")
    private BigDecimal xmsbje;

    /**
     * 项目申报金额大写
     */
    @JSONField(name = "xmsbjeJedx")
    @Schema(description = "项目申报金额")
    private String xmsbjeJedx;

    /**
     * 项目批复金额
     */
    @JSONField(name = "xmpfje")
    @Schema(description = "项目批复金额")
    private BigDecimal xmpfje;

    /**
     * 项目批复金额大写
     */
    @JSONField(name = "xmpfjeJedx")
    @Schema(description = "项目批复金额")
    private String xmpfjeJedx;

    /**
     * 项目控制金额
     */
    @JSONField(name = "xmkzje")
    @Schema(description = "项目控制金额")
    private BigDecimal xmkzje;

    /**
     * 项目控制金额大写
     */
    @JSONField(name = "xmkzjeJedx")
    @Schema(description = "项目控制金额")
    private String xmkzjeJedx;

    /**
     * 财政拨款金额
     */
    @JSONField(name = "czbkje")
    @Schema(description = "财政拨款金额")
    private BigDecimal czbkje;

    /**
     * 财政拨款金额大写
     */
    @JSONField(name = "czbkjeJedx")
    @Schema(description = "财政拨款金额")
    private String czbkjeJedx;

    /**
     * 备注
     */
    @JSONField(name = "remark")
    @Schema(description = "备注")
    private String remark;

    /**
     * 项目申报说明
     */
    @JSONField(name = "xmsbsm")
    @Schema(description = "项目申报说明")
    private String xmsbsm;

    /**
     * 是否绩效考核
     */
    @JSONField(name = "isJxkh")
    @Schema(description = "是否绩效考核")
    private String isJxkh;

    /**
     * 项目上级
     */
    @JSONField(name = "projectSuperior")
    @Schema(description = "项目上级")
    private String projectSuperior;

    /**
     * 项目类型
     */
    @JSONField(name = "projectType")
    @Schema(description = "项目类型")
    private String projectType;

    /**
     * 项目大类
     */
    @JSONField(name = "xmdl")
    @Schema(description = "项目大类")
    private String xmdl;

//    /**
//     * 录入人ID
//     */
//    private String lrrid;
//
//    /**
//     * 录入人名称
//     */
//    private String lrrmc;
//
//    /**
//     * 录入人电话
//     */
//    private String lrrTel;
//
//    /**
//     * 录入时间
//     */
//    private LocalDateTime lrrq;
//
//    /**
//     * 送审人ID
//     */
//    private String ssrid;
//
//    /**
//     * 送审人名称
//     */
//    private String ssrmc;
//
//    /**
//     * 送审日期
//     */
//    private LocalDateTime ssrq;
//
//    /**
//     * 流程代码
//     */
//    private String flowCode;
//
//    /**
//     * 当前审核节点
//     */
//    private Integer currentShjd;
//
//    /**
//     * 下一审核节点
//     */
//    private Integer nextShjd;
//
//    /**
//     * 审核人ID
//     */
//    private String shrid;
//
//    /**
//     * 审核人名称
//     */
//    private String shrmc;
//
//    /**
//     * 审核日期
//     */
//    private LocalDateTime shrq;
//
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
//
//    /**
//     * 是否删除
//     */
//    private String del;
}