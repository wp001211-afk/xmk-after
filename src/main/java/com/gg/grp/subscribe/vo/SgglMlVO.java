package com.gg.grp.subscribe.vo;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.deserializer.BillLcztStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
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
 * @createTime: 2025/12/09 20:01
 * @description:
 * @version: v1.0
 */
@Data
@Schema(description = "申购主表信息")
public class SgglMlVO {
    /**
     * 主键id
     */
    @JSONField(name = "id")
    @Schema(description = "主键id")
    private Integer id;

    /**
     * 单据编号
     */
    @JSONField(name = "djbh")
    @Schema(description = "单据编号")
    private String djbh;

    /**
     * 校办公会备注
     */
    @JSONField(name = "xbghbz")
    @Schema(description = "校办公会备注")
    private String xbghbz;

    /**
     * 党委会备注
     */
    @JSONField(name = "dwhbz")
    @Schema(description = "党委会备注")
    private String dwhbz;

    /**
     * 单据名称
     */
    @JSONField(name = "djmc")
    @Schema(description = "单据名称")
    private String djmc;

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
    /**
     * 备注
     */
    @JSONField(name = "remark")
    @Schema(description = "备注")
    private String remark;

    /**
     * 申购总金额
     */
    @JSONField(name = "money")
    @Schema(description = "申购总金额")
    private BigDecimal money;

    /**
     * 金额大写
     */
    @JSONField(name = "jedx")
    @Schema(description = "金额大写")
    private String jedx;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    @JSONField(name = "shzt")
    @Schema(description = "审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）")
    private Integer shzt;

    @JSONField(name = "state",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    @Schema(description = "审核状态（已保存，已提交，审核中，已终审，已退回，已暂存）")
    private String state;

    /**
     * 申购状态（已申购，待申购）
     */
    @JSONField(name = "sgzt")
    private String sgzt;

    //来自论证单时补充的信息
    /**
     * 是否提请院办公会审定通过后实施采购
     */
    @JSONField(name = "isYbghsd")
    @Schema(description = "是否提请院办公会审定通过后实施采购")
    private Boolean isYbghsd;

    /**
     * 是否提请党委会审定通过后实施采购
     */
    @JSONField(name = "isDwhsd")
    @Schema(description = "是否提请党委会审定通过后实施采购")
    private Boolean isdwhsd;

    //补充的项目信息
    /**
     * 项目流水号
     */
    @JSONField(name = "xmlsh")
    private Integer xmlsh;

    /**
     * 项目编号
     */
    @JSONField(name = "xmbh")
    private String xmbh;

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
     * 项目负责人代码
     */
    @JSONField(name = "fzrdm")
    private String fzrdm;

    /**
     * 项目负责人名称
     */
    @JSONField(name = "fzrmc")
    private String fzrmc;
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

    /**
     * 资金计划预算
     */
    @JSONField(name = "zjjhys")
    private BigDecimal zjjhys;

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


}
