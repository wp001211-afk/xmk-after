package com.gg.grp.project.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.gg.grp.base.model.vo.AttachmentVO;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 11:41
 * @description:
 * @version: v1.0
 */
@Data
public class PmsXmxxDTO {
    /**
     * 主键ID
     */
    private Long id;

    /**
     * 公司代码
     */
    private String gsdm;

    /**
     * 会计年度
     */
    private String kjnd;

    /**
     * 项目流水号
     */
    private Integer xmlsh;

    /**
     * 项目编号
     */
    private String xmbh;

    /**
     * 单据编号
     */
    private String djbh;

    /**
     * 项目名称
     */
    private String xmmc;

    /**
     * 专项代码
     */
    private String zxdm;

    /**
     * 专项名称
     */
    private String zxmc;

    /**
     * 专项类型代码
     */
    private String zxlxdm;

    /**
     * 专项类型名称
     */
    private String zxlxmc;

    /**
     * 填报人代码
     */
    private String tbrdm;

    /**
     * 填报人名称
     */
    private String tbrmc;

    /**
     * 申报年度
     */
    private String sbnd;

    /**
     * 申报部门代码
     */
    private String sbbmdm;

    /**
     * 申报部门名称
     */
    private String sbbmmc;

    /**
     * 建设参与部门代码
     */
    private String jscybmdm;

    /**
     * 建设参与部门名称
     */
    private String jscybmmc;

    /**
     * 项目负责人代码
     */
    private String xmfzrdm;

    /**
     * 项目负责人名称
     */
    private String xmfzrmc;

    /**
     * 项目负责人联系电话
     */
    private String xmfzrPhone;

    /**
     * 项目性质代码
     */
    private String xmxzdm;

    /**
     * 项目性质名称
     */
    private List<String> xmxzmc;

    /**
     * 资金计划预算
     */
    private BigDecimal zjjhys;

    /**
     * 申报时间
     */
    private LocalDateTime sbsj;

    /**
     * 申报金额
     */
    private BigDecimal sbje;

    /**
     * 金额大写
     */
    private String jedx;

    /**
     * 项目开始时间
     */
    private LocalDateTime projectBeginTime;

    /**
     * 项目结束时间
     */
    private LocalDateTime projectEndTime;

    /**
     * 项目周期
     */
    private Long xmzq;

    /**
     * 使用类型代码
     */
    private String sylxdm;

    /**
     * 使用类型名称
     */
    private String sylxmc;

    /**
     * 使用部门代码
     */
    private String sybmdm;

    /**
     * 使用部门名称
     */
    private String sybmmc;

    /**
     * 拟定系统管理员代码
     */
    private String ndxtglydm;

    /**
     * 拟定系统管理员名称
     */
    private String ndxtglymc;

    /**
     * 是否需要服务器
     */
    private String isNeedFwq;

    /**
     * 关联服务器
     */
    private String glfwq;

    /**
     * 备注
     */
    private String remark;

    /**
     * 录入人ID
     */
    private String lrrid;

    /**
     * 录入人名称
     */
    private String lrrmc;

    /**
     * 录入日期
     */
    private LocalDateTime lrrq;

    /**
     * 送审人ID
     */
    private String ssrid;

    /**
     * 送审人名称
     */
    private String ssrmc;

    /**
     * 送审日期
     */
    private LocalDateTime ssrq;

    /**
     * 审核流程代码
     */
    private String flowCode;

    /**
     * 当前审核节点
     */
    private Integer currentShjd;

    /**
     * 下一审核节点
     */
    private Integer nextShjd;

    /**
     * 审核人ID
     */
    private String shrid;

    /**
     * 审核人名称
     */
    private String shrmc;

    /**
     * 审核日期
     */
    private LocalDateTime shrq;

    /**
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回，6已暂存）
     */
    private Integer shzt;

    /**
     * 流程状态(1申报，2论证，3申购，4签订，5建设，6验收，7支付）
     */
    private Integer lczt;

    /**
     * 创建人ID
     */
    private String createPeopleId;

    /**
     * 创建人名称
     */
    private String createPeopleName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人ID
     */
    private String updatePeopleId;

    /**
     * 修改人名称
     */
    private String updatePeopleName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除人ID
     */
    private String delPeopleId;

    /**
     * 删除人名称
     */
    private String delPeopleName;

    /**
     * 删除时间
     */
    private LocalDateTime delTime;

    /**
     * 是否删除（0未删除 1删除）
     */
    private Integer del;

    List<AttachmentVO> files;

    List<AttachmentVO> sbsfiles;


    List<AttachmentVO> jsfafiles;

    /**
     * 是否上传申报项目
     */
    private Boolean sfscsbs;

    /**
     * 是否上传建设方案
     */
    private Boolean sfscjsfa;

    /**
     *
     * 如果一次上传两个附件 该字段初始值为0，在终审后修改为2
     * 如果一次上传一个附件 该字段初始值为0，在终审后修改为1-->第二次上传之后再次提交审核 终审之后修改为2
     * 附件审核状态（0初始值,1上传了一个附件终审,2两个附件都上传了）
     */
    private Integer fjshzt;

    /**
     * 是否通过技术论证（0未通过 1已通过）
     */
    private Boolean sfjslz;

    /**
     * 是否通过可行性论证（0未通过 1已通过）
     */
    private Boolean sfkxxlz;

    /**
     * 论证状态
     */
    private String lzzt;

    /**
     * 是否通过校长办公会
     */
    private Boolean isPrincipalOfficeMeeting;

    /**
     * 校长办公会上会状态
     */
    private String xzbghShzt;

    /**
     * 是否通过党委会
     */
    private Boolean isPartyCommitOfficeMeeting;

    /**
     * 党委办公会上会状态
     */
    private String dwbhgShzt;

    /**
     * 项目简介
     */
    private String xmjj;


    //项目变更表字段
    private String xxmfzrdm;

    private String xxmfxrmc;

    private BigDecimal xxmys;

//    private BigDecimal yxmys;
//
//    private String yxmfzrdm;
//
//    private String yxmfzrmc;

//    private String sbsj;

}
