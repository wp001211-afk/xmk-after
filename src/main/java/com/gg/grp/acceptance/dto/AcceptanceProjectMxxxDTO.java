package com.gg.grp.acceptance.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 17:28
 * @description:
 * @version: v1.0
 */
@Data
public class AcceptanceProjectMxxxDTO {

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
     * 是否有加密狗
     */
    private Boolean isEncryptionDog;

    /**
     * 序号
     */
    private Integer xh;

    /**
     * 备注
     */
    private String remark;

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
    private Boolean del;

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

