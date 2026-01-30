// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\model\AcceptanceZjxxEntity.java
package com.gg.grp.argument.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 项目验收论证专家信息Entity
 * @TableName YSSL_ZJXX
 */
@TableName(value ="YSSL_ZJXX")
@Data
public class AcceptanceZjxxEntity implements Serializable {
    /**
     * 主键ID
     */
    @TableId(value = "ID",type = IdType.ASSIGN_ID)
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
     * 单据目录ID
     */
    @TableField(value = "MLID")
    private String mlid;

    /**
     * 单据编号
     */
    @TableField(value = "DJBH")
    private String djbh;

    /**
     * 专家编号
     */
    @TableField(value = "ZJID")
    private String zjid;

    /**
     * 专家姓名
     */
    @TableField(value = "ZJXM")
    private String zjxm;

    /**
     * 专家电话
     */
    @TableField(value = "ZJDH")
    private String zjdh;

    /**
     * 专家身份证号
     */
    @TableField(value = "ZJSFZH")
    private String zjsfzh;

    /**
     * 专家专业
     */
    @TableField(value = "ZJZY")
    private String zjzy;

    /**
     * 专家单位
     */
    @TableField(value = "ZJDW")
    private String zjdw;

    /**
     * 专家职务
     */
    @TableField(value = "ZJZW")
    private String zjzw;

    /**
     * 专家职称
     */
    @TableField(value = "ZJZC")
    private String zjzc;

    /**
     * 专家类别
     */
    @TableField(value = "ZJLB")
    private String zjlb;

    /**
     * 创建时间
     */
    @TableField(value = "CREATE_TIME")
    private LocalDateTime createTime;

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
     * 更新时间
     */
    @TableField(value = "UPDATE_TIME")
    private LocalDateTime updateTime;

    /**
     * 更新人ID
     */
    @TableField(value = "UPDATE_PEOPLE_ID")
    private String updatePeopleId;

    /**
     * 更新人姓名
     */
    @TableField(value = "UPDATE_PEOPLE_NAME")
    private String updatePeopleName;

    /**
     * 是否删除
     */
    @TableField(value = "DEL")
    private Boolean del;

    /**
     * 删除时间
     */
    @TableField(value = "DEL_TIME")
    private LocalDateTime delTime;

    /**
     * 删除人ID
     */
    @TableField(value = "DEL_PEOPLE_ID")
    private String delPeopleId;

    /**
     * 删除人姓名
     */
    @TableField(value = "DEL_PEOPLE_NAME")
    private String delPeopleName;

    /**
     * 专家账号
     */
    @TableField(value = "ZJZH")
    private String zjzh;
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
    @TableField(value = "ZJLXDM")
    private String zjlxmc;

    private static final long serialVersionUID = 1L;
}
