package com.gg.grp.projectBaseConfig.model.pojo;

import com.baomidou.mybatisplus.annotation.*;
import com.gg.grp.base.model.Entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 年度专项信息对象 pms_yearly_special_project
 * 
 * @author shan
 * @date 2025-11-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("PMS_YEARLY_SPECIAL_PROJECT")
public class PmsYearlySpecialProject extends BaseEntity {
    
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @TableId(value = "YEARLY_SPECIAL_PROJECT_ID", type = IdType.AUTO)
    private Long yearlySpecialProjectId;

    /** 公司/机构代码 */
    @TableField("GSDM")
    private String gsdm;

    /** 会计年度 */
    @TableField("KJND")
    private String kjnd;

    /** 专项代码 */
    @TableField("SPECIAL_PROJECT_CODE")
    private String specialProjectCode;

    /** 专项名称 */
    @TableField("SPECIAL_PROJECT_NAME")
    private String specialProjectName;

    /** 类型名称 */
    @TableField("TYPE_CODE")
    private String typeCode;

    /** 类型名称 */
    @TableField("TYPE_NAME")
    private String typeName;

    /** 项目编号 */
    @TableField("PROJECT_NUMBER")
    private String projectNumber;

    /** 项目名称 */
    @TableField("PROJECT_NAME")
    private String projectName;

    /** 预算总资金 */
    @TableField("BUDGET_TOTAL")
    private BigDecimal budgetTotal;

    /** 预算内资金 */
    @TableField("BUDGET_INSIDE")
    private BigDecimal budgetInside;

    /** 预算外资金 */
    @TableField("BUDGET_OUTSIDE")
    private BigDecimal budgetOutside;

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

