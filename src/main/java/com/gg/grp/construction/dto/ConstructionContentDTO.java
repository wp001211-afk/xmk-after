package com.gg.grp.construction.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 9:53
 * @description:
 * @version: v1.0
 */
@Data
public class ConstructionContentDTO {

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
     * 序号
     */
    private Integer xh;

    /**
     * 采购方案代码
     */
    private String cgfadm;

    /**
     * 采购方案名称
     */
    private String cgfamc;

    /**
     * 采购类型代码
     */
    private String cglxdm;

    /**
     * 采购类型名称
     */
    private String cglxmc;

    /**
     * 采购金额
     */
    private BigDecimal cgMoney;

    /**
     * 采购金额大写
     */
    private String cgMoneyJedx;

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
     * 是否删除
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
