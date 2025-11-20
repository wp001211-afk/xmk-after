package com.gg.grp.projectBaseConfig.model.pojo;

import com.baomidou.mybatisplus.annotation.*;
import com.gg.grp.base.model.Entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 专项类型配置对象 pms_special_project_type
 * 
 * @author shan
 * @date 2025-11-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("PMS_SPECIAL_PROJECT_TYPE")
public class PmsSpecialProjectType extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @TableId(value = "SPECIAL_PROJECT_TYPE_ID")
    private String specialProjectTypeId;

    /** 公司/机构代码 */
    @TableField("GSDM")
    private String gsdm;

    /** 会计年度 */
    @TableField("KJND")
    private String kjnd;

    /** 关联专项维护主表ID */
    @TableField("SPECIAL_PROJECT_ID")
    private String specialProjectId;

    /** 类型编码 */
    @TableField("CODE")
    private String code;

    /** 类型名称 */
    @TableField("NAME")
    private String name;

    /** 删除标志（0-未删除，1-已删除） */
    @TableField("DEL")
    @TableLogic(value = "0", delval = "1")
    private Integer del;
}

