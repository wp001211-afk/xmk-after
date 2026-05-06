package com.gg.grp.construction.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 建设—项目主体计划
 * @TableName CONSTRUCTION_PROJECT_PLAN
 */
@TableName(value ="CONSTRUCTION_PROJECT_PLAN")
@Data
public class ConstructionPlanEntity {
    /**
     * 主键ID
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
     * 序号
     */
    @TableField(value = "XH")
    private Integer xh;

    /**
     * 阶段名称
     */
    @TableField(value = "JDMC")
    private String jdmc;

    /**
     * 开始日期
     */
    @TableField(value = "KSRQ")
    private LocalDateTime ksrq;

    /**
     * 结束日期
     */
    @TableField(value = "JSRQ")
    private LocalDateTime jsrq;

    /**
     * 创建人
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
    private Boolean del;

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
     * 阶段总结内容
     */
    @TableField(value = "JDZJNR")
    private String jdzjnr;
}