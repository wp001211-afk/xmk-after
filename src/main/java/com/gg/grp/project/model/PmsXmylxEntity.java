package com.gg.grp.project.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 项目预立项表
 * @author 123
 * @TableName PMS_XMYLX
 */
@TableName(value = "PMS_XMYLX")
@Data
public class PmsXmylxEntity {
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
     * 申报年度
     */
    @TableField(value = "SBND")
    private String sbnd;

    /**
     * 申报编号
     */
    @TableField(value = "SBBH")
    private String sbbh;

    /**
     * 申报状态
     */
    @TableField(value = "SBZT")
    private String sbzt;

    /**
     * 申报时间
     */
    @TableField(value = "SBSJ")
    private LocalDate sbsj;

    /**
     * 申报部门代码
     */
    @TableField(value = "SBBMDM")
    @JSONField(name = "sbbmdm")
    private String sbbmdm;

    /**
     * 申报部门名称
     */
    @TableField(value = "SBBMMC")
    @JSONField(name = "sbbmmc")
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
     * 使用周期
     */
    @TableField(value = "SYZQ")
    private String syzq;

    /**
     * 使用类型代码
     */
    @TableField(value = "SYLXDM")
    @JSONField(name = "sylxdm")
    private String sylxdm;

    /**
     * 使用类型名称
     */
    @TableField(value = "SYLXMC")
    @JSONField(name = "sylxmc")
    private String sylxmc;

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
     * 项目申报书文件ID
     */
    @TableField(value = "XMSBS_FILE_ID")
    private String xmsbsFileId;

    /**
     * 项目申报书文件名称
     */
    @TableField(value = "XMSBS_FILE_NAME")
    private String xmsbsFileName;

    /**
     * 项目建议方案文件ID
     */
    @TableField(value = "XMJYFA_FILE_ID")
    private String xmjyfaFileId;

    /**
     * 项目建议方案文件名称
     */
    @TableField(value = "XMJYFA_FILE_NAME")
    private String xmjyfaFileName;

    /**
     * 备注
     */
    @TableField(value = "REMARK")
    private String remark;

    /**
     * 备选项目（0否 1是）
     */
    @TableField(value = "BXXM")
    private Boolean bxxm;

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
}







