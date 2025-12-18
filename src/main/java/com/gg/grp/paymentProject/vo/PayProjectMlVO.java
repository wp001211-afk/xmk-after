package com.gg.grp.paymentProject.vo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/18 11:23
 * @description:
 * @version: v1.0
 */
@Data
public class PayProjectMlVO {
    /**
     * 主键ID
     */
    @JSONField(name = "id")
    @Schema(description = "主键ID")
    private Integer id;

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
     * 单据编号
     */
    @JSONField(name = "djbh")
    @Schema(description = "单据编号")
    private String djbh;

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
     * 采购方案编号
     */
    @JSONField(name = "cgfabh")
    @Schema(description = "采购方案编号")
    private String cgfabh;

    /**
     * 采购方案名称
     */
    @JSONField(name = "cgfamc")
    @Schema(description = "采购方案名称")
    private String cgfamc;

    /**
     * 合同编号
     */
    @JSONField(name = "htbh")
    @Schema(description = "合同编号")
    private String htbh;

    /**
     * 合同金额
     */
    @JSONField(name = "htje")
    @Schema(description = "合同金额")
    private BigDecimal htje;

    /**
     * 合同金额大写
     */
    @JSONField(name = "htjeJedx")
    @Schema(description = "合同金额大写")
    private String htjeJedx;

    /**
     * 采购金额
     */
    @JSONField(name = "cgMoney")
    @Schema(description = "采购金额")
    private BigDecimal cgMoney;

    /**
     * 采购金额大写
     */
    @JSONField(name = "cgMoneyJedx")
    @Schema(description = "采购金额大写")
    private String cgMoneyJedx;

    /**
     * 合同预付款金额
     */
    @JSONField(name = "htyfkje")
    @Schema(description = "合同预付款金额")
    private String htyfkje;

    /**
     * 合同预付款金额大写
     */
    @JSONField(name = "htyfkjeJedx")
    @Schema(description = "合同预付款金额大写")
    private String htyfkjeJedx;

    /**
     * 开户银行
     */
    @JSONField(name = "khyh")
    @Schema(description = "开户银行")
    private String khyh;

    /**
     * 付款账号
     */
    @JSONField(name = "fkzh")
    @Schema(description = "付款账号")
    private String fkzh;

    /**
     * 付款方式代码
     */
    @JSONField(name = "fkfsdm")
    @Schema(description = "付款方式代码")
    private String fkfsdm;

    /**
     * 付款方式名称
     */
    @JSONField(name = "fkfsmc")
    @Schema(description = "付款方式名称")
    private String fkfsmc;

    /**
     * 签约方单位
     */
    @JSONField(name = "qydw")
    @Schema(description = "签约方单位")
    private String qydw;

    /**
     * 签约方联系电话
     */
    @JSONField(name = "qyfTel")
    @Schema(description = "签约方联系电话")
    private String qyfTel;

    /**
     * 需付款总金额
     */
    @JSONField(name = "xfkzje")
    @Schema(description = "需付款总金额")
    private BigDecimal xfkzje;

    /**
     * 需付款总金额大写
     */
    @JSONField(name = "xfkzjeJedx")
    @Schema(description = "需付款总金额大写")
    private String xfkzjeJedx;

    /**
     * 本次支付金额
     */
    @JSONField(name = "bczfje")
    @Schema(description = "本次支付金额")
    private BigDecimal bczfje;

    /**
     * 本次支付金额大写
     */
    @JSONField(name = "bczfjeJedx")
    @Schema(description = "本次支付金额大写")
    private String bczfjeJedx;

    /**
     * 是否备案
     */
    @JSONField(name = "isBeian")
    @Schema(description = "是否备案")
    private String isBeian;

    /**
     * 备注
     */
    @JSONField(name = "remark")
    @Schema(description = "备注")
    private String remark;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    @JSONField(name = "shzt")
    @Schema(description = "审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）")
    private Integer shzt;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    @Schema(description = "审核状态 （已保存，已提交，审核中，已终审，已退回，已暂存）")
    @JSONField(name = "state",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    private String state;

    /**
     * 文件列表
     */
    @JSONField(name = "fileDownloadList")
    @Schema(description = "文件列表")
    private JSONArray fileDownloadList;

    /**
     * 已付款总金额
     */
    @JSONField(name = "yfkzje")
    @Schema(description = "已付款总金额")
    private BigDecimal yfkzje;

    /**
     * 已付款总金额大写
     */
    @JSONField(name ="yfkzjeJedx")
    @Schema(description = "已付款总金额大写")
    private String yfkzjeJedx;

    /**
     * 合同付款比例
     */
    @JSONField(name = "htfkbfb")
    @Schema(description = "合同付款比例")
    private String htfkbfb;

//    /**
//     * 填报人代码
//     */
//    private String tbrdm;
//
//    /**
//     * 填表人代码
//     */
//    private String tbrmc;
//
//    /**
//     * 填报人名称
//     */
//    private String tbnd;
//
//    /**
//     * 填报部门代码
//     */
//    private String tbbmdm;
//
//    /**
//     * 填报部门名称
//     */
//    private String tbbmmc;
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
//     * 审核流程码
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
//     * 是否删除（0未删除 1已删除）
//     */
//    private String del;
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
}
