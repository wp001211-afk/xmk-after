package com.gg.grp.budget.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 预算申报——项目目录表
 * @TableName HBG_XMML
 */
@Data
public class HbgXmmlDTO {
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
     * 预算编号
     */
    private String ysbh;

    /**
     * 项目编号
     */
    private String xmbh;

    /**
     * 项目名称
     */
    private String xmmc;

    /**
     * 项目年度
     */
    private String xmnd;

    /**
     * 项目负责人代码
     */
    private String xmfzrdm;

    /**
     * 项目负责人名称
     */
    private String xmfzrmc;

    /**
     * 项目负责人联系方式
     */
    private String xmfzrTel;
    /**
     * 项目属性代码
     */
    private String xmsxdm;

    /**
     * 项目属性名称
     */
    private String xmsxmc;

    /**
     * 项目申报部门代码
     */
    private String xmsbbmdm;

    /**
     * 项目申报部门名称
     */
    private String xmsbbmmc;

    /**
     * 预算申报部门代码
     */
    private String yssbbmdm;

    /**
     * 预算申报部门名称
     */
    private String yssbbmmc;

    /**
     * 审核状态
     */
    private Integer shzt;

    /**
     * 项目类别代码
     */
    private String xmlbdm;

    /**
     * 项目类别名称
     */
    private String xmlbmc;

    /**
     * 功能科目代码
     */
    private String gnkmdm;

    /**
     * 功能科目名称
     */
    private String gnkmmc;

    /**
     * 经济科目代码
     */
    private String jjkmdm;

    /**
     * 经济科目名称
     */
    private String jjkmmc;

    /**
     * 项目分类代码
     */
    private String xmfldm;

    /**
     * 项目分类名称
     */
    private String xmflmc;

    /**
     * 项目申报金额
     */
    private BigDecimal xmsbje;

    /**
     * 项目申报金额大写
     */
    private String xmsbjeJedx;

    /**
     * 项目批复金额
     */
    private BigDecimal xmpfje;

    /**
     * 项目批复金额大写
     */
    private String xmpfjeJedx;
    /**
     * 项目控制金额
     */
    private BigDecimal xmkzje;

    /**
     * 项目控制金额大写
     */
    private String xmkzjeJedx;

    /**
     * 财政拨款金额
     */
    private BigDecimal czbkje;

    /**
     * 财政拨款金额大写
     */
    private String czbkjeJedx;

    /**
     * 备注
     */
    private String remark;

    /**
     * 项目申报说明
     */
    private String xmsbsm;

    /**
     * 是否绩效考核
     */
    private String isJxkh;

    /**
     * 项目上级
     */
    private String projectSuperior;

    /**
     * 项目类型
     */
    private String projectType;

    /**
     * 项目大类
     */
    private String xmdl;

    /**
     * 录入人ID
     */
    private String lrrid;

    /**
     * 录入人名称
     */
    private String lrrmc;

    /**
     * 录入人电话
     */
    private String lrrTel;

    /**
     * 录入时间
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
     * 流程代码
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
     * 是否删除
     */
    private Boolean del;
}