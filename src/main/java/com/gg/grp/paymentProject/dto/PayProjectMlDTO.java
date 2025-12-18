package com.gg.grp.paymentProject.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/18 11:23
 * @description:
 * @version: v1.0
 */
@Data
public class PayProjectMlDTO {
    /**
     * 主键ID
     */
    private Integer id;

    /**
     * 公司代码
     */
    private String gsdm;

    /**
     * 会计年度
     */
    private String kjnd;

    /**
     * 单据编号
     */
    private String djbh;

    /**
     * 项目编号
     */
    private String xmbh;

    /**
     * 项目名称
     */
    private String xmmc;

    /**
     * 采购方案编号
     */
    private String cgfabh;

    /**
     * 采购方案名称
     */
    private String cgfamc;

    /**
     * 合同编号
     */
    private String htbh;

    /**
     * 合同金额
     */
    private BigDecimal htje;

    /**
     * 合同金额大写
     */
    private String htjeJedx;

    /**
     * 采购金额
     */
    private BigDecimal cgMoney;

    /**
     * 采购金额大写
     */
    private String cgMoneyJedx;

    /**
     * 合同预付款金额
     */
    private String htyfkje;

    /**
     * 合同预付款金额大写
     */
    private String htyfkjeJedx;

    /**
     * 开户银行
     */
    private String khyh;

    /**
     * 付款账号
     */
    private String fkzh;

    /**
     * 付款方式代码
     */
    private String fkfsdm;

    /**
     * 付款方式名称
     */
    private String fkfsmc;

    /**
     * 签约方单位
     */
    private String qydw;

    /**
     * 签约方联系电话
     */
    private String qyfTel;

    /**
     * 需付款总金额
     */
    private BigDecimal xfkzje;

    /**
     * 需付款总金额大写
     */
    private String xfkzjeJedx;

    /**
     * 本次支付金额
     */
    private BigDecimal bczfje;

    /**
     * 本次支付金额大写
     */
    private String bczfjeJedx;

    /**
     * 是否备案
     */
    private Boolean isBeian;

    /**
     * 备注
     */
    private String remark;

    /**
     * 填报人代码
     */
    private String tbrdm;

    /**
     * 填表人代码
     */
    private String tbrmc;

    /**
     * 填报人名称
     */
    private String tbnd;

    /**
     * 填报部门代码
     */
    private String tbbmdm;

    /**
     * 填报部门名称
     */
    private String tbbmmc;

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
     * 审核流程码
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
     * 审核状态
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
     * 是否删除（0未删除 1已删除）
     */
    private String del;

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
}
