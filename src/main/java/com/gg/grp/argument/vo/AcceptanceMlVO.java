// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\vo\AcceptanceMlVO.java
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
 * @description: 项目验收论证管理目录表VO
 * @version: v1.0
 */
@Data
@Schema(description = "验收论证信息返回对象")
public class AcceptanceMlVO {
    /**
     * 主键ID
     */
    @JSONField(name = "uid")
    @Schema(description = "主键ID")
    private Long id;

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
     * 验收论证方式
     */
    @JSONField(name = "yslzfs")
    @Schema(description = "验收论证方式")
    private String yslzfs;

    /**
     * 当前审核节点
     */
    @JSONField(name = "currentShjd")
    @Schema(description = "当前审核节点")
    private Integer currentShjd;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    @JSONField(name = "shzt")
    @Schema(description = "审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）")
    private Integer shzt;

    @Schema(description = "审核状态 （已保存，已提交，审核中，已终审，已退回，已暂存）")
    @JSONField(name = "state", serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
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
}
