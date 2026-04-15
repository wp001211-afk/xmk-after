package com.gg.grp.project.vo;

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
 * @createTime: 2025/11/12 11:42
 * @description:
 * @version: v1.0
 */
@Data
public class PmsXmxxVO {
    /**
     * 主键ID
     */
    @JSONField(name = "xh")
    private Long id;

//    /**
//     * 公司代码
//     */
//    @JSONField(name = "gsdm")
//    private String gsdm;
//
//    /**
//     * 会计年度
//     */
//    @JSONField(name = "kjnd")
//    private String kjnd;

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
     * 单据编号
     */
    private String djbh;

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

//    /**
//     * 填报人代码
//     */
//    @JSONField(name = "sbrdm")
//    private String tbrdm;
//
//    /**
//     * 填报人名称
//     */
//    @JSONField(name = "sbrmc")
//    private String tbrmc;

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
     * 备注
     */
    @JSONField(name = "remark")
    private String remark;

//    /**
//     * 录入人ID
//     */
//    @JSONField(name = "lrrid")
//    private String lrrid;
//
//    /**
//     * 录入人名称
//     */
//    @JSONField(name = "lrrmc")
//    private String lrrmc;
//
//    /**
//     * 录入日期
//     */
//    @JSONField(name = "lrq")
//@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
//    private LocalDateTime lrrq;
//
//    /**
//     * 送审人ID
//     */
//    @JSONField(name = "ssrid")
//    private String ssrid;
//
//    /**
//     * 送审人名称
//     */
//    @JSONField(name = "ssrmc")
//    private String ssrmc;
//
//    /**
//     * 送审日期
//     */
//    @JSONField(name = "ssrq")
//    private LocalDateTime ssrq;
//
//    /**
//     * 审核流程代码
//     */
//    @JSONField(name = "flowCode")
//    private String flowCode;
//
//    /**
//     * 当前审核节点
//     */
//    @JSONField(name = "currentShjd")
//    private Long currentShjd;
//
//    /**
//     * 下一审核节点
//     */
//    @JSONField(name = "nextShjd")
//    private Long nextShjd;
//
//    /**
//     * 审核人ID
//     */
//    @JSONField(name = "shrid")
//    private String shrid;
//
//    /**
//     * 审核人名称
//     */
//    @JSONField(name = "shrmc")
//    private String shrmc;
//
//    /**
//     * 审核日期
//     */
//    @JSONField(name = "shrq")
//    private LocalDateTime shrq;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    @JSONField(name = "shzt")
    private Integer shzt;

    @JSONField(name = "state",serializeUsing = BillCheckStatusObjectSerializer.class, deserializeUsing = BillCheckStatusJsonDeserializer.class)
    private String state;

    /**
     * 流程状态(1申报，2论证，3申购，4签订，5建设，6验收，7支付）
     */
    @JSONField(name = "lczt")
    private Integer lczt;

    @JSONField(name = "lcState",serializeUsing = BillLcztStatusObjectSerializer.class,deserializeUsing = BillLcztStatusJsonDeserializer.class)
    private String lcState;


    @JSONField(name = "files")
    List<AttachmentVO> files;

    List<AttachmentVO> sbsfiles;


    List<AttachmentVO> jsfafiles;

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
     * 是否通过技术论证（0未通过 1已通过）
     */
    @JSONField(name = "sfjslz")
    @Schema(description = "是否通过技术论证")
    private Boolean sfjslz;

    /**
     * 是否通过可行性论证（0未通过 1已通过）
     */
    @JSONField(name = "sfkxxlz")
    @Schema(description = "是否通过可行性论证")
    private Boolean sfkxxlz;

    /**
     * 论证状态
     */
    @JSONField(name = "lzzt")
    @Schema(description = "论证状态")
    private String lzzt;

    /**
     * 是否通过校长办公会
     */
    @JSONField(name = "isPrincipalOfficeMeeting")
    @Schema(description = "是否通过校长办公会")
    private Boolean isPrincipalOfficeMeeting;

    /**
     * 校长办公会上会状态
     */
    @JSONField(name = "xzbghShzt")
    @Schema(description = "校长办公会上会状态")
    private String xzbghShzt;

    /**
     * 是否通过党委会
     */
    @JSONField(name = "isPartyCommitOfficeMeeting")
    @Schema(description = "是否通过党委会")
    private Boolean isPartyCommitOfficeMeeting;

    /**
     * 党委办公会上会状态
     */
    @JSONField(name = "dwbhgShzt")
    @Schema(description = "党委办公会上会状态")
    private String dwbhgShzt;

    /**
     * 项目简介
     */
    @JSONField(name = "xmjj")
    @Schema(description = "项目简介")
    private String xmjj;


    //项目变更表字段
    private String xxmfzrdm;

    private String xxmfxrmc;

    private BigDecimal xxmys;

    private BigDecimal yxmys;

    private String yxmfzrdm;

    private String yxmfzrmc;
//    /**
//     * 创建人ID
//     */
//    @JSONField(name = "createPeopleId")
//    private String createPeopleId;
//
//    /**
//     * 创建人名称
//     */
//    @JSONField(name = "createPeopleName")
//    private String createPeopleName;
//
//    /**
//     * 创建时间
//     */
//    @JSONField(name = "createTime")
//    private LocalDateTime createTime;
//
//    /**
//     * 修改人ID
//     */
//    @JSONField(name = "updatePeopleId")
//    private String updatePeopleId;
//
//    /**
//     * 修改人名称
//     */
//    @JSONField(name = "updatePeopleName")
//    private String updatePeopleName;
//
//    /**
//     * 修改时间
//     */
//    @JSONField(name = "updateTime")
//    private LocalDateTime updateTime;
//
//    /**
//     * 删除人ID
//     */
//    @JSONField(name = "delPeopleId")
//    private String delPeopleId;
//
//    /**
//     * 删除人名称
//     */
//    @JSONField(name = "delPeopleName")
//    private String delPeopleName;
//
//    /**
//     * 删除时间
//     */
//    @JSONField(name = "delTime")
//    private LocalDateTime delTime;

    @JSONField(name = "configId")
    private Long configId;
}
