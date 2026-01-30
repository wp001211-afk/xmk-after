// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\model\AcceptanceXmxxEntity.java
package com.gg.grp.argument.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 项目验收论证项目信息Entity
 * @TableName YSSL_XMXX
 */
@TableName(value ="YSSL_XMXX")
@Data
public class AcceptanceXmxxEntity implements Serializable {
    /**
     * 主键ID
     */
    @TableId(value = "ID")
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
     * 项目编号
     */
    @TableField(value = "XMBH")
    private String xmbh;

    /**
     * 项目名称
     */
    @TableField(value = "XMMC")
    private String xmmc;

    /**
     * 项目金额
     */
    @TableField(value = "XMJE")
    private String xmje;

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

    @TableField(value = "HTBH")
    private String htbh;

    @TableField(value = "CGFABH")
    private String cgfabh;

    @TableField(value = "CGFAMC")
    private String cgfamc;

    @TableField(value = "CGFSDM")
    private String cgfsdm;

    @TableField(value = "CGFS")
    private String cgfs;

    @TableField(value = "HTJE")
    private BigDecimal htje;



    private static final long serialVersionUID = 1L;
}
