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
    @TableId(value = "YEARLY_SPECIAL_PROJECT_ID")
    private Long yearlySpecialProjectId;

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

    /** 预算总资金额 */
    @TableField("BUDGET_TOTAL_AMOUNT")
    private BigDecimal budgetTotalAmount;

    /** 预算内资金 */
    @TableField("BUDGET_INNER_AMOUNT")
    private BigDecimal budgetInnerAmount;

    /** 预算外资金 */
    @TableField("BUDGET_OUTER_AMOUNT")
    private BigDecimal budgetOuterAmount;

    /** 项目编号 */
    @TableField("PROJECT_NUMBER")
    private String projectNumber;

    /** 项目名称 */
    @TableField("PROJECT_NAME")
    private String projectName;

    /** 删除标志（0-未删除，1-已删除） */
    @TableField("DEL")
    @TableLogic(value = "0", delval = "1")
    private Integer del;
}

