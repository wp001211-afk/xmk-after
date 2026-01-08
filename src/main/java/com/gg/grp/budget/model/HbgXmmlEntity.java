package com.gg.grp.budget.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 预算申报——项目目录表
 * @TableName HBG_XMML
 */
@TableName(value ="HBG_XMML")
@Data
public class HbgXmmlEntity {
    /**
     * 主键ID
     */
    @TableId(value = "ID",type = IdType.AUTO)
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
     * 预算编号
     */
    @TableField(value = "YSBH")
    private String ysbh;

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
     * 项目年度
     */
    @TableField(value = "XMND")
    private String xmnd;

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
     * 项目负责人联系方式
     */
    @TableField(value = "XMFZR_TEL")
    private String xmfzrTel;

    /**
     * 项目属性代码
     */
    @TableField(value = "XMSXDM")
    private String xmsxdm;

    /**
     * 项目属性名称
     */
    @TableField(value = "XMSXMC")
    private String xmsxmc;

    /**
     * 项目申报部门代码
     */
    @TableField(value = "XMSBBMDM")
    private String xmsbbmdm;

    /**
     * 项目申报部门名称
     */
    @TableField(value = "XMSBBMMC")
    private String xmsbbmmc;

    /**
     * 预算申报部门代码
     */
    @TableField(value = "YSSBBMDM")
    private String yssbbmdm;

    /**
     * 预算申报部门名称
     */
    @TableField(value = "YSSBBMMC")
    private String yssbbmmc;

    /**
     * 审核状态
     */
    @TableField(value = "SHZT")
    private Integer shzt;

    /**
     * 项目类别代码
     */
    @TableField(value = "XMLBDM")
    private String xmlbdm;

    /**
     * 项目类别名称
     */
    @TableField(value = "XMLBMC")
    private String xmlbmc;

    /**
     * 功能科目代码
     */
    @TableField(value = "GNKMDM")
    private String gnkmdm;

    /**
     * 功能科目名称
     */
    @TableField(value = "GNKMMC")
    private String gnkmmc;

    /**
     * 经济科目代码
     */
    @TableField(value = "JJKMDM")
    private String jjkmdm;

    /**
     * 经济科目名称
     */
    @TableField(value = "JJKMMC")
    private String jjkmmc;

    /**
     * 项目分类代码
     */
    @TableField(value = "XMFLDM")
    private String xmfldm;

    /**
     * 项目分类名称
     */
    @TableField(value = "XMFLMC")
    private String xmflmc;

    /**
     * 项目申报金额
     */
    @TableField(value = "XMSBJE")
    private BigDecimal xmsbje;

    /**
     * 项目申报金额大写
     */
    @TableField(value = "XMSBJE_JEDX")
    private String xmsbjeJedx;

    /**
     * 项目批复金额
     */
    @TableField(value = "XMPFJE")
    private BigDecimal xmpfje;

    /**
     * 项目批复金额大写
     */
    @TableField(value = "XMPFJE_JEDX")
    private String xmpfjeJedx;
    /**
     * 项目控制金额
     */
    @TableField(value = "XMKZJE")
    private BigDecimal xmkzje;

    /**
     * 项目控制金额大写
     */
    @TableField(value = "XMKZJE_JEDX")
    private String xmkzjeJedx;

    /**
     * 财政拨款金额
     */
    @TableField(value = "CZBKJE")
    private BigDecimal czbkje;

    /**
     * 财政拨款金额大写
     */
    @TableField(value = "CZBKJE_JEDX")
    private String czbkjeJedx;
    /**
     * 备注
     */
    @TableField(value = "REMARK")
    private String remark;

    /**
     * 项目申报说明
     */
    @TableField(value = "XMSBSM")
    private String xmsbsm;

    /**
     * 是否绩效考核
     */
    @TableField(value = "IS_JXKH")
    private String isJxkh;

    /**
     * 项目上级
     */
    @TableField(value = "PROJECT_SUPERIOR")
    private String projectSuperior;

    /**
     * 项目类型
     */
    @TableField(value = "PROJECT_TYPE")
    private String projectType;

    /**
     * 项目大类
     */
    @TableField(value = "XMDL")
    private String xmdl;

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
     * 录入人电话
     */
    @TableField(value = "LRR_TEL")
    private String lrrTel;

    /**
     * 录入时间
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
     * 是否删除
     */
    @TableField(value = "DEL")
    private Boolean del;
}