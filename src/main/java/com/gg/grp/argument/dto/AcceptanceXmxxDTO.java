// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\dto\AcceptanceXmxxDTO.java
package com.gg.grp.argument.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:26
 * @description: 项目验收论证项目信息DTO
 * @version: v1.0
 */
@Data
public class AcceptanceXmxxDTO {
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
     * 单据目录ID
     */
    private String mlid;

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
     * 项目金额
     */
    private String xmje;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 创建人ID
     */
    private String createPeopleId;

    /**
     * 创建人姓名
     */
    private String createPeopleName;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 更新人ID
     */
    private String updatePeopleId;

    /**
     * 更新人姓名
     */
    private String updatePeopleName;

    /**
     * 是否删除
     */
    private Boolean del;

    /**
     * 删除时间
     */
    private LocalDateTime delTime;

    /**
     * 删除人ID
     */
    private String delPeopleId;

    /**
     * 删除人姓名
     */
    private String delPeopleName;

    /**
     * 合同编号
     */
    private String htbh;

    /**
     * 采购方案编号
     */
    private String cgfabh;

    /**
     * 采购方案名称
     */
    private String cgfamc;

    /**
     * 采购方式代码
     */
    private String cgfsdm;

    /**
     * 采购方式
     */
    private String cgfs;

    /**
     * 合同金额
     */
    private BigDecimal htje;
}
