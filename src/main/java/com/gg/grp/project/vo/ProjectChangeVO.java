package com.gg.grp.project.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.deserializer.BillLcztStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillLcztStatusObjectSerializer;
import com.gg.grp.base.model.vo.AttachmentVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/05 10:27
 * @description:
 * @version: v1.0
 */
@Data
public class ProjectChangeVO {
    /**
     * 主键ID
     */
    @JSONField(name = "uid")
    @Schema(description = "主键ID")
    private Integer id;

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
     * 变更属性 0：变更前，1：变更前
     */
    @JSONField(name = "bgsx")
    @Schema(description = "变更属性 0：变更前，1：变更前")
    private Integer bgsx;

    /**
     * 资金计划预算——变更前
     */
    @JSONField(name = "zjjhysBefore")
    @Schema(description = "资金计划预算——变更前")
    private BigDecimal zjjhysBefore;

    /**
     * 资金计划预算——变更后
     */
    @JSONField(name = "zjjhysAfter")
    @Schema(description = "资金计划预算——变更后")
    private BigDecimal zjjhysAfter;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    @JSONField(name = "shzt")
    @Schema(description = "审核状态")
    private Integer shzt;

    /**
     * 状态
     */
    @JSONField(name = "state",deserializeUsing = BillCheckStatusJsonDeserializer.class)
    @Schema(description = "状态")
    private String state;

    /**
     * 修订状态
     */
    @JSONField(name = "xdzt")
    @Schema(description = "修订状态")
    private Integer xdzt;

    /**
     * 金额
     */
    @JSONField(name = "money")
    @Schema(description = "金额")
    private BigDecimal money;

    /**
     * 备注
     */
    @JSONField(name = "remark")
    @Schema(description = "备注")
    private String remark;

    /**
     * 项目流水号
     */
    @JSONField(name = "xmlsh")
    private Integer xmlsh;

    /**
     * 项目名称
     */
    @JSONField(name = "xmmc")
    private String xmmc;

    /**
     * 专项代码
     */
    @JSONField(name = "zxdm")
    private String zxdm;

    /**
     * 专项名称
     */
    @JSONField(name = "zxmc")
    private String zxmc;

    /**
     * 专项类型代码
     */
    @JSONField(name = "zxlxdm")
    private String zxlxdm;

    /**
     * 专项类型名称
     */
    @JSONField(name = "zxlxmc")
    private String zxlxmc;

    /**
     * 申报年度
     */
    @JSONField(name = "sbnd")
    private String sbnd;

    /**
     * 申报部门代码
     */
    @JSONField(name = "sbbmdm")
    private String sbbmdm;

    /**
     * 申报部门名称
     */
    @JSONField(name = "sbbmmc")
    private String sbbmmc;

    /**
     * 建设参与部门代码
     */
    @JSONField(name = "jscybmdm")
    private String jscybmdm;

    /**
     * 建设参与部门名称
     */
    @JSONField(name = "jscybmmc")
    private String jscybmmc;

    /**
     * 项目负责人代码
     */
    @JSONField(name = "xmfzrdm")
    private List<String> xmfzrdm;

    /**
     * 项目负责人名称
     */
    @JSONField(name = "xmfzrmc")
    private List<String> xmfzrmc;

    /**
     * 项目负责人联系电话
     */
    @JSONField(name = "xmfzrPhone")
    private String xmfzrPhone;

    /**
     * 项目性质代码
     */
    @JSONField(name = "xmxzdm")
    private String xmxzdm;

    /**
     * 项目性质名称
     */
    @JSONField(name = "xmxzmc")
    private List<String> xmxzmc;

//    /**
//     * 资金计划预算
//     */
//    @JSONField(name = "zjjhys")
//    private BigDecimal zjjhys;

    /**
     * 申报时间
     */
    @JSONField(name = "sbsj")
    private LocalDateTime sbsj;

    /**
     * 申报金额
     */
    @JSONField(name = "sbje")
    private BigDecimal sbje;

    /**
     * 金额大写
     */
    @JSONField(name = "jedx")
    private String jedx;

    /**
     * 项目开始时间
     */
    @JSONField(name = "xmkssj")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime projectBeginTime;

    /**
     * 项目结束时间
     */
    @JSONField(name = "xmjssj")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime projectEndTime;

    /**
     * 项目周期
     */
    @JSONField(name = "xmzq")
    private Integer xmzq;

    /**
     * 使用类型代码
     */
    @JSONField(name = "sylxdm")
    private String sylxdm;

    /**
     * 使用类型名称
     */
    @JSONField(name = "sylxmc")
    private String sylxmc;

    /**
     * 使用部门代码
     */
    @JSONField(name = "sybmdm")
    private String sybmdm;

    /**
     * 使用部门名称
     */
    @JSONField(name = "sybmmc")
    private String sybmmc;

    /**
     * 拟定系统管理员代码
     */
    @JSONField(name = "ndxtglydm")
    private String ndxtglydm;

    /**
     * 拟定系统管理员名称
     */
    @JSONField(name = "ndxtglymc")
    private String ndxtglymc;

    /**
     * 是否需要服务器
     */
    @JSONField(name = "isNeedFwq")
    private String isNeedFwq;

    /**
     * 关联服务器
     */
    @JSONField(name = "glfwq")
    private String glfwq;

    /**
     * 流程状态(1申报，2论证，3申购，4签订，5建设，6验收，7支付）
     */
    @JSONField(name = "lczt")
    private Integer lczt;

    @JSONField(name = "lcState",serializeUsing = BillLcztStatusObjectSerializer.class,deserializeUsing = BillLcztStatusJsonDeserializer.class)
    private String lcState;


    @JSONField(name = "files")
    List<AttachmentVO> files;

    /**
     * 是否上传申报项目
     */
    @JSONField(name = "sfscsbs")
    private Boolean sfscsbs;

    /**
     * 是否上传建设方案
     */
    @JSONField(name = "sfscjsfa")
    private Boolean sfscjsfa;

    /**
     *
     * 如果一次上传两个附件 该字段初始值为0，在终审后修改为2
     * 如果一次上传一个附件 该字段初始值为0，在终审后修改为1-->第二次上传之后再次提交审核 终审之后修改为2
     * 附件审核状态（0初始值,1上传了一个附件终审,2两个附件都上传了）
     */
    @JSONField(name = "fjshzt")
    @Schema(description = "附件审核状态")
    private Integer fjshzt;

    /**
     * 项目简介
     */
    @JSONField(name = "xmjj")
    @Schema(description = "项目简介")
    private String xmjj;

//    /**
//     * 填报人代码
//     */
//    @JSONField(name = "tbrdm")
//    @Schema(description = "填报人代码")
//    private String tbrdm;
//
//    /**
//     * 填报人名称
//     */
//    @JSONField(name = "tbrmc")
//    @Schema(description = "填报人名称")
//    private String tbrmc;
//
//    /**
//     * 填报年度
//     */
//    @JSONField(name = "tbnd")
//    @Schema(description = "填报年度")
//    private String tbnd;
//
//    /**
//     * 填报部门代码
//     */
//    @JSONField(name = "tbbmdm")
//    @Schema(description = "填报部门代码")
//    private String tbbmdm;
//
//    /**
//     * 填报部门名称
//     */
//    @JSONField(name = "tbbmmc")
//    @Schema(description = "填报部门名称")
//    private String tbbmmc;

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
//     * 送审日期
//     */
//    @JSONField(name = "ssrq")
//    @Schema(description = "送审日期")
//    private LocalDateTime ssrq;
//
//    /**
//     * 流程代码
//     */
//    @JSONField(name = "flowCode")
//    @Schema(description = "流程代码")
//    private String flowCode;
//
//    /**
//     * 当前审核节点
//     */
//    @JSONField(name = "currentShjd")
//    @Schema(description = "当前审核节点")
//    private Integer currentShjd;
//
//    /**
//     * 下一审核节点
//     */
//    @JSONField(name = "nextShjd")
//    @Schema(description = "下一审核节点")
//    private Integer nextShjd;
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
//     * 创建时间
//     */
//    @JSONField(name = "createTime")
//    @Schema(description = "创建时间")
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
//    private String updatePeopleName;
//
//    /**
//     * 修改时间
//     */
//    @JSONField(name = "updateTime")
//    @Schema(description = "修改时间")
//    private LocalDateTime updateTime;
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
//    private String delPeopleName;
//
//    /**
//     * 删除时间
//     */
//    @JSONField(name = "delTime")
//    @Schema(description = "删除时间")
//    private LocalDateTime delTime;
//
//    /**
//     * 是否删除 0：未删除；1：已删除
//     */
//    @JSONField(name = "del")
//    @Schema(description = "是否删除 0：未删除；1：已删除")
//    private String del;
}
