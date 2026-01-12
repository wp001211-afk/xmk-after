package com.gg.grp.budget.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2026/01/08 14:48
 * @description:
 * @version: v1.0
 */
@Data
public class CheckBudgetBillVO {

    /**
     * 单据编号
     */
    private String billNo;
    /**
     * 节点名称
     */
    private String nodeName;
    /**
     * 备注
     */
    private String remark;
    /**
     *  申请人ID
     */
    private String proposerId;
    /**
     * 申请人名称
     */
    private String proposer;
    /**
     * 单据申报时间
     */
    private LocalDateTime sbsj;
    /**
     * 流程发起时间
     */
    private LocalDateTime fqsj;
    /**
     * 单据名称
     */
    private String billName;
    /**
     * 单据金额
     */
    private BigDecimal money;
    /**
     * 单据审批人列表
     */
    private String shrList;
    /**
     * 单据流程名称
     */
    private String flowName;
    /**
     * 是否结束
     */
    private String whetherEnd;

    /**
     * 项目编号
     */
    private String xmbh;

    /**
     * 项目名称
     */
    private String xmmc;

    /**
     * 总数(分页)
     */
    private Long total;

    /**
     * 记录序号
     */
    private Long rn;

    /**
     * 单据类型
     */
    @JSONField(name = "billType")
    @Schema(description = "单据类型")
    private String billType;

    /**
     * 单据状态
     */
    @JSONField(name = "status",serializeUsing  = BillCheckStatusObjectSerializer.class,deserializeUsing = BillCheckStatusJsonDeserializer.class)
    @Schema(description = "单据状态")
    private String status;

    /**
     * 单据类型ID
     */
    @JSONField(name = "billTypeId")
    @Schema(description = "单据类型ID")
    private String billTypeId;

    /**
     * 预算编号
     */
    @JSONField(name = "ysbh")
    @Schema(description = "预算编号")
    private String ysbh;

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

}
