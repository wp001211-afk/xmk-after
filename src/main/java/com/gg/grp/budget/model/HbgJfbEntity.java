package com.gg.grp.budget.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 预算经费明细表——（与项目明细对应）
 * @TableName HBG_JFB
 */
@TableName(value ="HBG_JFB")
@Data
public class HbgJfbEntity {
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
     * 项目编号
     */
    @TableField(value = "XMBH")
    private String xmbh;

    /**
     * 预算编号
     */
    @TableField(value = "DJBH")
    private String djbh;

    /**
     * 序号
     */
    @TableField(value = "XH")
    private Long xh;

    /**
     * 业务内容
     */
    @TableField(value = "YWNR")
    private String ywnr;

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
     * 标准（元）
     */
    @TableField(value = "STANDARD")
    private BigDecimal standard;

    /**
     * 计量单位1
     */
    @TableField(value = "JLDW1")
    private String jldw1;

    /**
     * 数量1
     */
    @TableField(value = "NUMBER1")
    private BigDecimal number1;

    /**
     * 计量单位2
     */
    @TableField(value = "JLDW2")
    private String jldw2;

    /**
     * 数量2
     */
    @TableField(value = "NUMBER2")
    private BigDecimal number2;

    /**
     * 预算数（=标准*数量1*数量2）
     */
    @TableField(value = "YSS")
    private BigDecimal yss;

    /**
     * 子项目代码
     */
    @TableField(value = "ZXMDM")
    private String zxmdm;

    /**
     * 子项目名称
     */
    @TableField(value = "ZXMMC")
    private String zxmmc;

    /**
     * 申报金额
     */
    @TableField(value = "SBJE")
    private BigDecimal sbje;

    /**
     * 批复金额
     */
    @TableField(value = "PFJE")
    private BigDecimal pfje;

    /**
     * 财政项目代码
     */
    @TableField(value = "CZXMDM")
    private String czxmdm;

    /**
     * 财政项目名称
     */
    @TableField(value = "CZXMMC")
    private String czxmmc;

    /**
     * 资金来源代码
     */
    @TableField(value = "ZJLYDM")
    private String zjlydm;

    /**
     * 资金来源名称
     */
    @TableField(value = "ZJLYMC")
    private String zjlymc;

    /**
     * 会计科目代码
     */
    @TableField(value = "KJKMDM")
    private String kjkmdm;

    /**
     * 会计科目名称
     */
    @TableField(value = "KJKMMC")
    private String kjkmmc;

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

    @TableField(value = "DEL")
    private Boolean del;
}