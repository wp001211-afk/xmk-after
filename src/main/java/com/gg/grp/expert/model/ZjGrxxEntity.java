package com.gg.grp.expert.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 专家——个人基础信息表
 * @TableName ZJ_GRXX
 */
@TableName(value ="ZJ_GRXX")
@Data
public class ZjGrxxEntity {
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
     * 专家姓名
     */
    @TableField(value = "ZJ_NAME")
    private String zjName;

    /**
     * 专家账号
     */
    @TableField(value = "ZJ_ZH")
    private String zjZh;

    /**
     * 专家类型
     */
    @TableField(value = "ZJLX")
    private String zjlx;

    /**
     * 职称
     */
    @TableField(value = "ZC")
    private String zc;

    /**
     * 手机号
     */
    @TableField(value = "TEL")
    private String tel;

    /**
     * 邮箱
     */
    @TableField(value = "EMAIL")
    private String email;

    /**
     * 职务
     */
    @TableField(value = "ZW")
    private String zw;

    /**
     * 单位
     */
    @TableField(value = "UNIT")
    private String unit;

    /**
     * 身份证号
     */
    @TableField(value = "SFZH")
    private String sfzh;

    /**
     * 是否删除
     */
    @TableField(value = "DEL")
    private String del;

    /**
     * 创建人
     */
    @TableField(value = "CREATOR_PERSONAL")
    private String creatorPersonal;

    /**
     * 修改人
     */
    @TableField(value = "UPDATE_PERSONAL")
    private String updatePersonal;

    /**
     * 创建时间
     */
    @TableField(value = "CREATOR_TIME")
    private LocalDateTime creatorTime;

    /**
     * 修改时间
     */
    @TableField(value = "UPDATE_TIME")
    private LocalDateTime updateTime;

    /**
     * 删除人
     */
    @TableField(value = "DEL_PERSONAL")
    private String delPersonal;

    /**
     * 删除时间
     */
    @TableField(value = "DEL_TIME")
    private LocalDateTime delTime;

    /**
     * 性别
     */
    @TableField(value = "SEX")
    private String sex;

    /**
     * 部门
     */
    @TableField(value = "DEPT")
    private String dept;

    /**
     * 备注
     */
    @TableField(value = "REMARK")
    private String remark;

    /**
     * 专业
     */
    @TableField(value = "MAJOR")
    private String major;

    /**
     * 是否校外专家
     */
    @TableField(value = "IS_OUT_SCHOOL")
    private String isOutSchool;

    @TableField(value = "ZjGS")
    private String zjgs;
}