package com.gg.grp.budget.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 预算绩效指标表
 * @TableName HBG_YSJXZB
 */
@TableName(value ="HBG_YSJXZB")
@Data
public class HbgYsjxzbEntity {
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
     * 一级指标代码
     */
    @TableField(value = "FIRST_INDEX_CODE")
    private String firstIndexCode;

    /**
     * 一级指标名称
     */
    @TableField(value = "FIRST_INDEX_NAME")
    private String firstIndexName;

    /**
     * 二级指标代码
     */
    @TableField(value = "SECOND_INDEX_CODE")
    private String secondIndexCode;

    /**
     * 二级指标名称
     */
    @TableField(value = "SECOND_INDEX_NAME")
    private String secondIndexName;

    /**
     * 指标名称
     */
    @TableField(value = "ZBMC")
    private String zbmc;

    /**
     * 计算符号
     */
    @TableField(value = "COMPUTE_SIGN")
    private String computeSign;

    /**
     * 指标值
     */
    @TableField(value = "ZBZ")
    private String zbz;

    /**
     * 单位
     */
    @TableField(value = "UNIT")
    private String unit;

    /**
     * 权重
     */
    @TableField(value = "QUAN_ZHONG")
    private String quanZhong;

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
     * 删除标识
     */
    @TableField(value = "DEL")
    private Boolean del;
}