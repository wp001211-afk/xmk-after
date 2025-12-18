package com.gg.grp.acceptance.vo;

import cn.hutool.core.text.replacer.StrReplacer;
import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 17:29
 * @description:
 * @version: v1.0
 */
@Data
public class AcceptanceApplyVO {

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
     * 是否有加密狗
     */
    @JSONField(name = "isEncryptionDog")
    @Schema(description = "是否有加密狗")
    private String isEncryptionDog;

//    private String isEncryptionDogText;

    /**
     * 审核状态
     */
    @JSONField(name = "shzt")
    @Schema(description = "审核状态")
    private Integer shzt;

    /**
     * 采购类型代码
     */
    @JSONField(name = "cglxdm")
    @Schema(description = "采购类型代码")
    private String cglxdm;

    /**
     * 采购类型名称
     */
    @JSONField(name = "cglxmc")
    @Schema(description = "采购类型名称")
    private String cglxmc;

    /**
     * 合同编号
     */
    @JSONField(name = "htbh")
    @Schema(description = "合同编号")
    private String htbh;

    /**
     * 合同说明
     */
    @JSONField(name = "htsm")
    @Schema(description = "合同说明")
    private String htsm;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    @Schema(description = "审核状态 （已保存，已提交，审核中，已终审，已退回，已暂存）")
    @JSONField(name = "state",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    private String state;

    /**
    * 申请状态
     */
    @JSONField(name = "applyState")
    @Schema(description = "申请状态")
    private String applyState;

    /**
     * 项目验收单据编号
     */
    private String xmysDjbh;

    /**
     * 项目验收ID
     */
    private String xmysId;

    /**
     * 项目验收审核状态
     */
    private String xmysShzt;

    /**
     * 项目验收状态
     */
    @Schema(description = "审核状态 （已保存，已提交，审核中，已终审，已退回，已暂存）")
    @JSONField(name = "xmysState",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    private String xmysState;


//    /**
//     * 获取是否的文本表示
//     * @return "是" 或 "否"
//     */
//    public String isEncryptionDogText() {
//        if (isEncryptionDog == null) {
//            return "否";
//        }
//        return isEncryptionDog ? "是" : "否";
//    }
//    /**
//     * 填报人代码
//     */
//    private String tbrdm;
//
//    /**
//     * 填报人名称
//     */
//    private String tbrmc;
//
//    /**
//     * 填报名称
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
//     * 审核流程代码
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
//    private String crretePeopleName;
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
//    private Boolean del;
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
