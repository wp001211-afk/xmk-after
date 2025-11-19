package com.gg.grp.project.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 项目申报——项目资金来源
 * @TableName PMS_FUNDS_SOURCE
 */
@TableName(value ="PMS_FUNDS_SOURCE")
@Data
public class PmsFundsSourceEntity {
    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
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
     * 项目流水号
     */
    @TableField(value = "XMLSH")
    private Integer xmlsh;

    /**
     * 项目编号
     */
    @TableField(value = "XMBH")
    private String xmbh;

    /**
     * 序号
     */
    @TableField(value = "XH")
    private Integer xh;

    /**
     * 专项代码
     */
    @TableField(value = "ZXDM")
    private String zxdm;

    /**
     * 专项名称
     */
    @TableField(value = "ZXMC")
    private String zxmc;

    /**
     * 年度
     */
    @TableField(value = "ZJND")
    private String zjnd;

    /**
     * 专项类型代码
     */
    @TableField(value = "ZXLXDM")
    private String zxlxdm;

    /**
     * 专项类型名称
     */
    @TableField(value = "ZXLXMC")
    private String zxlxmc;

    /**
     * 金额
     */
    @TableField(value = "JE")
    private BigDecimal je;

    /**
     * 预算内金额
     */
    @TableField(value = "YSNJE")
    private BigDecimal ysnje;

    /**
     * 备注
     */
    @TableField(value = "REMARK")
    private String remark;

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
     * 是否删除（0未删除 1删除）
     */
    @TableField(value = "DEL")
    private Integer del;
}