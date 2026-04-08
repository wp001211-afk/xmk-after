package com.gg.grp.argument.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 项目论证管理目录表VO
 * @version: v1.0
 */
@Data
@Schema(description = "论证信息返回对象")
public class LzglMlVO {
    /**
     * 主键ID
     */
    @JSONField(name = "uid")
    @Schema(description = "主键ID")
    private Integer id;

//    /**
//     * 公司代码
//     */
//    @JSONField(name = "gsdm")
//    @Schema(description = "公司代码")
//    private String gsdm;
//
//    /**
//     * 会计年度
//     */
//    @JSONField(name = "kjnd")
//    @Schema(description = "会计年度")
//    private String kjnd;

    /**
     * 单据目录ID
     */
    @JSONField(name = "mlid")
    @Schema(description = "单据目录ID")
    private String mlid;

    /**
     * 单据编号（会议流水号）
     */
    @JSONField(name = "djbh")
    @Schema(description = "单据编号（会议流水号）")
    private String djbh;

    /**
     * 单据名称
     */
    @JSONField(name = "djmc")
    @Schema(description = "单据名称")
    private String djmc;

    /**
     * 会议标题
     */
    @JSONField(name = "hybt")
    @Schema(description = "会议标题")
    private String hybt;

    /**
     * 会议时间
     */
    @JSONField(name = "hysj")
    @Schema(description = "会议时间")
    private LocalDateTime hysj;

    /**
     * 是否短信通知专家
     */
    @JSONField(name = "shdxtzzj")
    @Schema(description = "是否短信通知专家")
    private String shdxtzzj;

    /**
     * 会议地点
     */
    @JSONField(name = "hydd")
    @Schema(description = "会议地点")
    private String hydd;

    /**
     * 填报人代码
     */
    @JSONField(name = "tbrdm")
    @Schema(description = "填报人代码")
    private String tbrdm;

    /**
     * 填报人名称
     */
    @JSONField(name = "tbrmc")
    @Schema(description = "填报人名称")
    private String tbrmc;

    /**
     * 填报年度
     */
    @JSONField(name = "tbnd")
    @Schema(description = "填报年度")
    private String tbnd;

    /**
     * 填报部门代码
     */
    @JSONField(name = "tbbmdm")
    @Schema(description = "填报部门代码")
    private String tbbmdm;

    /**
     * 填报部门名称
     */
    @JSONField(name = "tbbmmc")
    @Schema(description = "填报部门名称")
    private String tbbmmc;

    /**
     * 摘要
     */
    @JSONField(name = "remark")
    @Schema(description = "摘要")
    private String remark;

    /**
     * 项目预算总金额
     */
    @JSONField(name = "money")
    @Schema(description = "项目预算总金额")
    private BigDecimal money;

    /**
     * 金额大写
     */
    @JSONField(name = "jedx")
    @Schema(description = "金额大写")
    private String jedx;

    /**
     * 论证方式
     */
    @JSONField(name = "lzfs")
    @Schema(description = "论证方式")
    private String lzfs;

//    /**
//     * 送审人ID
//     */
//    @JSONField(name = "ssrid")
//    @Schema(description = "送审人ID")
//    private String ssrid;
//
//    /**
//     * 送审人名称
//     */
//    @JSONField(name = "ssrmc")
//    @Schema(description = "送审人名称")
//    private String ssrmc;
//
//    /**
//     * 送审时间
//     */
//    @JSONField(name = "ssrq")
//    @Schema(description = "送审时间")
//    private LocalDateTime ssrq;
//
//    /**
//     * 审核流程代码
//     */
//    @JSONField(name = "flowCode")
//    @Schema(description = "审核流程代码")
//    private String flowCode;
//
    /**
     * 当前审核节点
     */
    @JSONField(name = "currentShjd")
    @Schema(description = "当前审核节点")
    private Integer currentShjd;
//
    /**
     * 下一审核节点
     */
    @JSONField(name = "nextshjd")
    @Schema(description = "下一审核节点")
    private Integer nextShjd;
//
//    /**
//     * 审核人ID
//     */
//    @JSONField(name = "shrid")
//    @Schema(description = "审核人ID")
//    private String shrid;
//
//    /**
//     * 审核人名称
//     */
//    @JSONField(name = "shrmc")
//    @Schema(description = "审核人名称")
//    private String shrmc;
//
//    /**
//     * 审核日期
//     */
//    @JSONField(name = "shrq")
//    @Schema(description = "审核日期")
//    private LocalDateTime shrq;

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
     * 节点名称
     */
    @JSONField(name = "nodeName")
    @Schema(description = "节点名称")
    private String nodeName;

    /**
     * 补充会议纪要状态
     */
    @JSONField(name = "bchyjyzt")
    @Schema(description = "补充会议纪要状态")
    private String bchyjyzt;

    /**
     * 单据类型
     */
    private Integer djlx;
//    /**
//     * 创建人ID
//     */
//    @JSONField(name = "createPeopleId")
//    @Schema(description = "创建人ID")
//    private String createPeopleId;
//
//    /**
//     * 创建人名称
//     */
//    @JSONField(name = "createPeopleName")
//    @Schema(description = "创建人名称")
//    private String createPeopleName;
//
//    /**
//     * 添加时间
//     */
//    @JSONField(name = "createTime")
//    @Schema(description = "添加时间")
//    private LocalDateTime createTime;
//
//    /**
//     * 修改人ID
//     */
//    @JSONField(name = "updatePeopleId")
//    @Schema(description = "修改人ID")
//    private String updatePeopleId;
//
//    /**
//     * 修改人名称
//     */
//    @JSONField(name = "updatePeopleName")
//    @Schema(description = "修改人名称")
//    private String updatePeoipleName;
//
//    /**
//     * 修改时间
//     */
//    @JSONField(name = "updateTime")
//    @Schema(description = "修改时间")
//    private LocalDateTime updateTime;
//
//    /**
//     * 是否删除
//     */
//    @JSONField(name = "isDel")
//    @Schema(description = "是否删除")
//    private boolean del;
//
//    /**
//     * 删除人ID
//     */
//    @JSONField(name = "delPeopleId")
//    @Schema(description = "删除人ID")
//    private String delPeopleId;
//
//    /**
//     * 删除人名称
//     */
//    @JSONField(name = "delPeopleName")
//    @Schema(description = "删除人名称")
//    private String delPeopleAnme;
//
//    /**
//     * 删除时间
//     */
//    @JSONField(name = "delPeopleTime")
//    @Schema(description = "删除时间")
//    private LocalDateTime delPeopletime;
}
