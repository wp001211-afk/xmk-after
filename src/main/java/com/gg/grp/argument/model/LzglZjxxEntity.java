package com.gg.grp.argument.model;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 论证管理——专家信息Entity
 * @TableName LZGL_ZJXX
 */
@TableName(value ="LZGL_ZJXX")
@Data
public class LzglZjxxEntity {
    /**
     * 主键ID
     */
    @TableId(value = "ID", type = IdType.AUTO)
    private Integer id;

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
     * 目录ID
     */
    @TableField(value = "MLID")
    private String mlid;

    /**
     * 单据编号
     */
    @TableField(value = "DJBH")
    private String djbh;

    /**
     * 序号
     */
    @TableField(value = "XH")
    private Integer xh;

    /**
     * 专家账号
     */
    @TableField(value = "ZJZH")
    private String zjZh;

    /**
     * 专家姓名
     */
    @TableField(value = "ZJXM")
    private String zjxm;

    /**
     * 专家部门/单位代码
     */
    @TableField(value = "ZJBMDM")
    private String zjbmdm;

    /**
     * 专家部门/单位名称
     */
    @TableField(value = "ZJBMMC")
    private String zjbmmc;

    /**
     * 专家职务
     */
    @TableField(value = "ZJZW")
    private String zjzw;

    /**
     * 专家手机号
     */
    @TableField(value = "ZJ_PHONE")
    private String zjPhone;

    /**
     * 专家类型代码
     */
    @TableField(value = "ZJLXDM")
    private String zjlxdm;

    /**
     * 专家类型
     */
    @TableField(value = "ZJLXMC")
    private String zjlxmc;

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
     * 是否删除
     */
    @TableField(value = "DEL")
    private boolean del;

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
     * 删除人时间
     */
    @TableField(value = "DEL_TIME")
    private LocalDateTime delTime;
}