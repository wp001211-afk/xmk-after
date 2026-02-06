package com.gg.grp.budget.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 资金预算明细
 * @TableName YSSQ_ZJYSMX
 */
@TableName(value ="YSSQ_ZJYSMX")
@Data
public class YssqZjysmxEntity {
    /**
     * 主键id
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
     * 单据编号
     */
    @TableField(value = "DJBH")
    private String djbh;

    /**
     * 项目编号
     */
    @TableField(value = "XMBH")
    private String xmbh;

    /**
     * 采购方案编号
     */
    @TableField(value = "CGFABH")
    private String cgfabh;

    /**
     * 序号
     */
    @TableField(value = "XH")
    private Integer xh;

    /**
     * 资金预算年度
     */
    @TableField(value = "ZJYSND")
    private String zjysnd;

    /**
     * 财务系统项目代码
     */
    @TableField(value = "CWXTXMDM")
    private String cwxtxmdm;

    /**
     * 财务系统项目名称
     */
    @TableField(value = "CWXTXMMC")
    private String cwxtxmmc;

    /**
     * 经费类型代码
     */
    @TableField(value = "JFLXDM")
    private String jflxdm;

    /**
     * 经费类型名称
     */
    @TableField(value = "JFLXMC")
    private String jflxmc;

    /**
     * 金额
     */
    @TableField(value = "MONEY")
    private BigDecimal money;

    /**
     * 金额大写
     */
    @TableField(value = "JEDX")
    private String jedx;

    /**
     * 创建人ID
     */
    @TableField(value = "CREATE_PEOPLE_ID")
    private String createPeopleId;

    /**
     * 创建人姓名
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
     * 是否删除
     */
    @TableField(value = "DEL")
    private Boolean del;

    /**
     * 删除人ID
     */
    @TableField(value = "DEL_PEOPLE_ID")
    private String delPeopleId;

    /**
     * 删除名称
     */
    @TableField(value = "DEL_PEOPLE_NAME")
    private String delPeopleName;

    /**
     * 删除时间
     */
    @TableField(value = "DEL_TIME")
    private LocalDateTime delTime;
}