package com.gg.grp.subscribe.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/09 19:49
 * @description:
 * @version: v1.0
 */
@Data
public class SgglMlDTO {
    /**
     * 主键id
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
     * 校办公会备注
     */
    private String xbghbz;

    /**
     * 党委会备注
     */
    private String dwhbz;

    /**
     * 单据名称
     */
    private String djmc;

    /**
     * 填报人代码
     */
    private String tbrdm;

    /**
     * 填报人名称
     */
    private String tbrmc;

    /**
     * 填报部门代码
     */
    private String tbbmdm;

    /**
     * 填报部门名称
     */
    private String tbbmmc;
    /**
     * 备注
     */
    private String remark;

    /**
     * 申购总金额
     */
    private BigDecimal money;

    /**
     * 金额大写
     */
    private String jedx;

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
     * 审核状态
     */
    private Integer shzt;

    /**
     * 创建人ID
     */
    private String createPeopleId;

    /**
     * 创建人姓名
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
     * 是否删除
     */
    private Boolean del;

    /**
     * 删除人ID
     */
    private String delPeopleId;

    /**
     * 删除名称
     */
    private String delPeopleName;

    /**
     * 删除时间
     */
    private LocalDateTime delTime;
}
