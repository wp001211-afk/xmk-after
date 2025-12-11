package com.gg.grp.subscribe.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/09 19:52
 * @description:
 * @version: v1.0
 */
@Data
public class SgZjysmxDTO {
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
     * 采购方案编号
     */
    private String cgfabh;

    /**
     * 序号
     */
    private Integer xh;

    /**
     * 资金预算年度
     */
    private String zjysnd;

    /**
     * 财务系统项目代码
     */
    private String cwxtxmdm;

    /**
     * 财务系统项目名称
     */
    private String cwxtxmmc;

    /**
     * 经费类型代码
     */
    private String jflxdm;

    /**
     * 经费类型名称
     */
    private String jflxmc;

    /**
     * 金额
     */
    private BigDecimal money;

    /**
     * 金额大写
     */
    private String jedx;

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
