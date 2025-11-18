package com.gg.grp.projectBaseConfig.model.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.gg.grp.base.model.Entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 项目库开关配置对象 pms_project_switch
 * 
 * @author shan
 * @date 2025-11-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("PMS_PROJECT_SWITCH")
public class PmsProjectSwitch extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID（自增） */
    @TableId(value = "PROJECT_SWITCH_ID")
    private Long projectSwitchId;

    /** 公司/机构代码 */
    @TableField("GSDM")
    private String gsdm;

    /** 会计年度 */
    @TableField("KJND")
    private String kjnd;

    /** 专项名称 */
    @TableField("SPECIAL_PROJECT_NAME")
    private String specialProjectName;

    /** 类型名称 */
    @TableField("TYPE_NAME")
    private String typeName;

    /** 开始日期 */
    @TableField("START_DATE")
    private String startDate;

    /** 截至日期 */
    @TableField("END_DATE")
    private String endDate;

    /** 操作状态（开启/关闭） */
    @TableField("OPERATION")
    private String operation;

    /** 计划外项目申报（开启/关闭） */
    @TableField("PLAN_OUTSIDE_APPLY")
    private String planOutsideApply;

    /** 删除标志（0-未删除，1-已删除） */
    @TableField("DEL")
    @TableLogic(value = "0", delval = "1")
    private Integer del;

}
