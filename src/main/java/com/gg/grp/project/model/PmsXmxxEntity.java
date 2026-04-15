package com.gg.grp.project.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 项目申报——项目信息主表
 * @TableName PMS_XMXX
 */
@TableName(value ="PMS_XMXX")
@Data
public class PmsXmxxEntity {
    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
    private Long id;

    /**
     * 公司代码
     */
    @TableField(value = "GSDM")
    private String gsdm;

    /**
     * 会计年度
     */
    @TableField(value = "KJND")
    private String kjnd;

    /**
     * 项目流水号
     */
    @TableField(value = "XMLSH")
    private Integer xmlsh;

    /**
     * 项目编号
     */
    @TableField(value = "XMBH")
    private String xmbh;

    /**
     * 项目名称
     */
    @TableField(value = "XMMC")
    private String xmmc;

    /**
     * 专项代码
     */
    @TableField(value = "ZXDM")
    private String zxdm;

    /**
     * 专项名称
     */
    @TableField(value = "ZXMC")
    private String zxmc;

    /**
     * 专项类型代码
     */
    @TableField(value = "ZXLXDM")
    private String zxlxdm;

    /**
     * 专项类型名称
     */
    @TableField(value = "ZXLXMC")
    private String zxlxmc;

    /**
     * 填报人代码
     */
    @TableField(value = "TBRDM")
    private String tbrdm;

    /**
     * 填报人名称
     */
    @TableField(value = "TBRMC")
    private String tbrmc;

    /**
     * 申报年度
     */
    @TableField(value = "SBND")
    private String sbnd;

    /**
     * 申报部门代码
     */
    @TableField(value = "SBBMDM")
    private String sbbmdm;

    /**
     * 申报部门名称
     */
    @TableField(value = "SBBMMC")
    private String sbbmmc;

    /**
     * 建设参与部门代码
     */
    @TableField(value = "JSCYBMDM")
    private String jscybmdm;

    /**
     * 建设参与部门名称
     */
    @TableField(value = "JSCYBMMC")
    private String jscybmmc;

    /**
     * 项目负责人代码
     */
    @TableField(value = "XMFZRDM")
    private String xmfzrdm;

    /**
     * 项目负责人名称
     */
    @TableField(value = "XMFZRMC")
    private String xmfzrmc;

    /**
     * 项目负责人联系电话
     */
    @TableField(value = "XMFZR_PHONE")
    private String xmfzrPhone;

    /**
     * 项目性质代码
     */
    @TableField(value = "XMXZDM")
    private String xmxzdm;

    /**
     * 项目性质名称
     */
    @TableField(value = "XMXZMC")
    private String xmxzmc;

    /**
     * 资金计划预算
     */
    @TableField(value = "ZJJHYS")
    private BigDecimal zjjhys;

    /**
     * 申报时间
     */
    @TableField(value = "SBSJ")
    private LocalDateTime sbsj;

    /**
     * 申报金额
     */
    @TableField(value = "SBJE")
    private BigDecimal sbje;

    /**
     * 金额大写
     */
    @TableField(value = "JEDX")
    private String jedx;

    /**
     * 项目开始时间
     */
    @TableField(value = "PROJECT_BEGIN_TIME")
    private LocalDateTime projectBeginTime;

    /**
     * 项目结束时间
     */
    @TableField(value = "PROJECT_END_TIME")
    private LocalDateTime projectEndTime;

    /**
     * 项目周期
     */
    @TableField(value = "XMZQ")
    private Integer xmzq;

    /**
     * 使用类型代码
     */
    @TableField(value = "SYLXDM")
    private String sylxdm;

    /**
     * 使用类型名称
     */
    @TableField(value = "SYLXMC")
    private String sylxmc;

    /**
     * 使用部门代码
     */
    @TableField(value = "SYBMDM")
    private String sybmdm;

    /**
     * 使用部门名称
     */
    @TableField(value = "SYBMMC")
    private String sybmmc;

    /**
     * 拟定系统管理员代码
     */
    @TableField(value = "NDXTGLYDM")
    private String ndxtglydm;

    /**
     * 拟定系统管理员名称
     */
    @TableField(value = "NDXTGLYMC")
    private String ndxtglymc;

    /**
     * 是否需要服务器
     */
    @TableField(value = "IS_NEED_FWQ")
    private String isNeedFwq;

    /**
     * 关联服务器
     */
    @TableField(value = "GLFWQ")
    private String glfwq;

    /**
     * 备注
     */
    @TableField(value = "REMARK")
    private String remark;

    /**
     * 录入人ID
     */
    @TableField(value = "LRRID")
    private String lrrid;

    /**
     * 录入人名称
     */
    @TableField(value = "LRRMC")
    private String lrrmc;

    /**
     * 录入日期
     */
    @TableField(value = "LRRQ")
    private LocalDateTime lrrq;

    /**
     * 送审人ID
     */
    @TableField(value = "SSRID")
    private String ssrid;

    /**
     * 送审人名称
     */
    @TableField(value = "SSRMC")
    private String ssrmc;

    /**
     * 送审日期
     */
    @TableField(value = "SSRQ")
    private LocalDateTime ssrq;

    /**
     * 审核流程代码
     */
    @TableField(value = "FLOW_CODE")
    private String flowCode;

    /**
     * 当前审核节点
     */
    @TableField(value = "CURRENT_SHJD")
    private Integer currentShjd;

    /**
     * 下一审核节点
     */
    @TableField(value = "NEXT_SHJD")
    private Integer nextShjd;

    /**
     * 审核人ID
     */
    @TableField(value = "SHRID")
    private String shrid;

    /**
     * 审核人名称
     */
    @TableField(value = "SHRMC")
    private String shrmc;

    /**
     * 审核日期
     */
    @TableField(value = "SHRQ")
    private LocalDateTime shrq;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    @TableField(value = "SHZT")
    private Integer shzt;

    /**
     * 流程状态(1申报，2论证，3申购，4签订，5建设，6验收，7支付）
     */
    @TableField(value = "LCZT")
    private Integer lczt;

    /**
     * 创建人ID
     */
    @TableField(value = "CREATE_PEOPLE_ID")
    private String createPeopleId;

    /**
     * 创建人名称
     */
    @TableField(value = "CREATE_PEOPLE_NAME")
    private String createPeopleName;

    /**
     * 创建时间
     */
    @TableField(value = "CREATE_TIME")
    private LocalDateTime createTime;

    /**
     * 修改人ID
     */
    @TableField(value = "UPDATE_PEOPLE_ID")
    private String updatePeopleId;

    /**
     * 修改人名称
     */
    @TableField(value = "UPDATE_PEOPLE_NAME")
    private String updatePeopleName;

    /**
     * 修改时间
     */
    @TableField(value = "UPDATE_TIME")
    private LocalDateTime updateTime;

    /**
     * 删除人ID
     */
    @TableField(value = "DEL_PEOPLE_ID")
    private String delPeopleId;

    /**
     * 删除人名称
     */
    @TableField(value = "DEL_PEOPLE_NAME")
    private String delPeopleName;

    /**
     * 删除时间
     */
    @TableField(value = "DEL_TIME")
    private LocalDateTime delTime;
    /**
     * 是否删除（0未删除 1删除）
     */
    @TableField(value = "DEL")
    private Integer del;

    /**
     * 是否上传申报书（0未上传 1已上传）
     */
    @TableField(value = "SFSCSBS")
    private Boolean sfscsbs;

    /**
     * 是否上传建设方案（0未上传 1已上传）
     */
    @TableField(value = "SFSCJSFA")
    private Boolean sfscjsfa;

    /**
     *
     * 如果一次上传两个附件 该字段初始值为0，在终审后修改为2
     * 如果一次上传一个附件 该字段初始值为0，在终审后修改为1-->第二次上传之后再次提交审核 终审之后修改为2
     * 附件审核状态（0初始值,1上传了一个附件终审,2两个附件都上传了）
     * 搭配shzt 字段使用 审核状态（1,0）和（4,1）
     */
    private Integer fjshzt;

    /**
     * 是否通过技术论证（0未通过 1已通过）
     */
    @TableField(value = "SFJSLZ")
    private Boolean sfjslz;

    /**
     * 是否通过可行性论证（0未通过 1已通过）
     */
    @TableField(value = "SFKXXLZ")
    private Boolean sfkxxlz;

    /**
     * 是否通过校长办公会
     */
    @TableField(value = "IS_PRINCIPAL_OFFICE_MEETING")
    private Boolean isPrincipalOfficeMeeting;

    /**
     * 是否通过党委会
     */
    @TableField(value = "IS_PARTY_COMMIT_OFFICE_MEETING")
    private Boolean isPartyCommitOfficeMeeting;

    /**
     * 项目简介
     */
    @TableField(value = "XMJJ")
    private String xmjj;
}