package com.gg.grp.project.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 项目预立项DTO
 * @author: shan
 * @createTime: 2025/11/14
 * @description: 项目预立项数据传输对象
 * @version: v1.0
 */
@Data
public class PmsXmylxDTO {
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
     * 申报年度
     */
    private String sbnd;

    /**
     * 申报编号
     */
    private String sbbh;

    /**
     * 申报状态
     */
    private String sbzt;

    /**
     * 申报时间
     */
    private LocalDate sbsj;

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
    private String xmxzmc;

    /**
     * 资金计划预算
     */
    private BigDecimal zjjhys;

    /**
     * 使用部门代码
     */
    private String sybmdm;

    /**
     * 使用部门名称
     */
    private String sybmmc;

    /**
     * 使用周期
     */
    private String syzq;

    /**
     * 使用类型代码
     */
    private String sylxdm;

    /**
     * 使用类型名称
     */
    private String sylxmc;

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
     * 项目申报书文件ID
     */
    private String xmsbsFileId;

    /**
     * 项目申报书文件名称
     */
    private String xmsbsFileName;

    /**
     * 项目建议方案文件ID
     */
    private String xmjyfaFileId;

    /**
     * 项目建议方案文件名称
     */
    private String xmjyfaFileName;

    /**
     * 备注
     */
    private String remark;

    /**
     * 备选项目（0否 1是）
     */
    private boolean bxxm;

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
}







