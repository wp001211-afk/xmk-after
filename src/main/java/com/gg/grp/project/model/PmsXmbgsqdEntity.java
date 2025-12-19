package com.gg.grp.project.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 项目变更申请单
 * @author 123
 * @TableName PMS_XMBGSQD
 */
@TableName(value ="PMS_XMBGSQD")
@Data
public class PmsXmbgsqdEntity {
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
     * 单据编号
     */
    @TableField(value = "DJBH")
    private String djbh;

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
     * 所属年份
     */
    @TableField(value = "SSND")
    private String ssnd;

    /**
     * 申请人代码
     */
    @TableField(value = "SQRDM")
    private String sqrdm;

    /**
     * 申请人名称
     */
    @TableField(value = "SQRMC")
    private String sqrmc;

    /**
     * 申请日期
     */
    @TableField(value = "SQRQ")
    private LocalDateTime sqrq;

    /**
     * 变更选项-负责人(0否1是)
     */
    @TableField(value = "BGXX_FZR")
    private Boolean bgxxFzr;

    /**
     * 变更选项-资金预算(0否1是)
     */
    @TableField(value = "BGXX_ZJYS")
    private Boolean bgxxZjys;

    /**
     * 变更选项-申报书(0否1是)
     */
    @TableField(value = "BGXX_SBS")
    private Boolean bgxxSbs;

    /**
     * 变更选项-建设方案(0否1是)
     */
    @TableField(value = "BGXX_JSFA")
    private Boolean bgxxJsfa;

    /**
     * 变更选项-建设小组成员(0否1是)
     */
    @TableField(value = "BGXX_JSXZCY")
    private Boolean bgxxJsxzcy;

    /**
     * 变更事由
     */
    @TableField(value = "BGSY")
    private String bgsy;

    /**
     * 原项目负责人代码
     */
    @TableField(value = "Y_XMFZRDM")
    private String yXmfzrdm;

    /**
     * 原项目负责人名称
     */
    @TableField(value = "Y_XMFZRMC")
    private String yXmfzrmc;

    /**
     * 现项目负责人代码
     */
    @TableField(value = "X_XMFZRDM")
    private String xXmfzrdm;

    /**
     * 现项目负责人名称
     */
    @TableField(value = "X_XMFZRMC")
    private String xXmfzrmc;

    /**
     * 原项目预算
     */
    @TableField(value = "Y_XMYS")
    private BigDecimal yXmys;

    /**
     * 现项目预算
     */
    @TableField(value = "X_XMYS")
    private BigDecimal xXmys;

    /**
     * 备注
     */
    @TableField(value = "REMARK")
    private String remark;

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
     * 流程代码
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
     * 审核状态（1已保存，2已提交，3审核中，4已终审，5已退回）
     */
    @TableField(value = "SHZT")
    private Integer shzt;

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
     * 是否删除 0：未删除；1：已删除
     */
    @TableField(value = "DEL")
    private Boolean del;
}

