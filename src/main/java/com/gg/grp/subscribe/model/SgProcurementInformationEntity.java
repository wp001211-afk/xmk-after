package com.gg.grp.subscribe.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 采购方案信息表 
 * @TableName SG_PROCUREMENT_INFORMATION
 */
@TableName(value ="SG_PROCUREMENT_INFORMATION")
@Data
public class SgProcurementInformationEntity {
    /**
     * 主键id
     */
    @TableId(value = "ID",type = IdType.AUTO)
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
     * 采购方案名称
     */
    @TableField(value = "CGFAMC")
    private String cgfamc;

    /**
     * 采购金额
     */
    @TableField(value = "CG_MONEY")
    private BigDecimal cgMoney;

    /**
     * 序号
     */
    @TableField(value = "XH")
    private Integer xh;

    /**
     * 金额大写
     */
    @TableField(value = "JEDX")
    private String jedx;

    /**
     * 采购类型代码
     */
    @TableField(value = "CGLXDM")
    private String cglxdm;

    /**
     * 采购类型名称
     */
    @TableField(value = "CGLXMC")
    private String cglxmc;

    /**
     * 该采购方案是否需要下达确认书
     */
    @TableField(value = "IS_NEED_XDQRS")
    private Boolean isNeedXdqrs;

    /**
     * 是否适宜面向中小企业
     */
    @TableField(value = "IS_SYMXZXQY")
    private Boolean isSymxzxqy;

    /**
     * 采购方案备注
     */
    @TableField(value = "CGFA_REMARK")
    private String cgfaRemark;

    /**
     * 采购意向公开连接
     */
    @TableField(value = "CGYXGKLJ")
    private String cgyxgklj;

    /**
     * 填报人代码
     */
    @TableField(value = "TBRDM")
    private String tbrdm;

    /**
     * 填报人名称
     */
    @TableField(value = "TBRMC")
    private String tbrmc;

    /**
     * 填报部门代码
     */
    @TableField(value = "TBBMDM")
    private String tbbmdm;

    /**
     * 填报部门名称
     */
    @TableField(value = "TBBMMC")
    private String tbbmmc;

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