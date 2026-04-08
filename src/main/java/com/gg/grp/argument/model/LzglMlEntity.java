package com.gg.grp.argument.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 项目论证管理目录表Entity
 * @TableName LZGL_ML
 */
@TableName(value ="LZGL_ML")
@Data
public class LzglMlEntity {
    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
    private Integer id;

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
     * 单据目录ID
     */
    @TableField(value = "MLID")
    private String mlid;

    /**
     * 单据编号（会议流水号）
     */
    @TableField(value = "DJBH")
    private String djbh;

    /**
     * 单据名称
     */
    @TableField(value = "DJMC")
    private String djmc;

    /**
     * 会议标题
     */
    @TableField(value = "HYBT")
    private String hybt;

    /**
     * 会议时间
     */
    @TableField(value = "HYSJ")
    private LocalDateTime hysj;

    /**
     * 是否短信通知专家
     */
    @TableField(value = "SHDXTZZJ")
    private String shdxtzzj;

    /**
     * 会议地点
     */
    @TableField(value = "HYDD")
    private String hydd;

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
     * 填报年度
     */
    @TableField(value = "TBND")
    private String tbnd;

    /**
     * 填报部门代码
     */
    @TableField(value = "TBBMDM")
    private String tbbmdm;

    /**
     * 填报部门名称
     */
    @TableField(value = "TBBMMC")
    private String tbbmmc;

    /**
     * 摘要
     */
    @TableField(value = "REMARK")
    private String remark;

    /**
     * 项目预算总金额
     */
    @TableField(value = "MONEY")
    private BigDecimal money;

    /**
     * 金额大写
     */
    @TableField(value = "JEDX")
    private String jedx;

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
     * 送审时间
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
     * 添加时间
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
     * 是否删除
     */
    @TableField(value = "DEL")
    private boolean del;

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
     * 单据类型
     */
    @TableField(value = "DJLX")
    private Integer djlx;
}