package com.gg.grp.projectBaseConfig.model.pojo;

import com.baomidou.mybatisplus.annotation.*;
import com.gg.grp.base.model.Entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 专项维护对象 pms_special_project_main
 * 
 * @author shan
 * @date 2025-11-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("PMS_SPECIAL_PROJECT_MAIN")
public class PmsSpecialProjectMain extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @TableId(value = "SPECIAL_PROJECT_MAIN_ID")
    private String specialProjectMainId;

    /** 公司/机构代码 */
    @TableField("GSDM")
    private String gsdm;

    /** 会计年度 */
    @TableField("KJND")
    private String kjnd;

    /** 专项编号 */
    @TableField("CODE")
    private String code;

    /** 专项名称 */
    @TableField("NAME")
    private String name;

    /** 删除标志（0-未删除，1-已删除） */
    @TableField("DEL")
    @TableLogic(value = "0", delval = "1")
    private Integer del;
}

