package com.gg.grp.projectBaseConfig.model.pojo;

import com.baomidou.mybatisplus.annotation.*;
import com.gg.grp.base.model.Entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 里程碑信息对象 pms_milestone
 *
 * @author shan
 * @date 2025-11-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("PMS_MILESTONE")
public class PmsMilestone extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @TableId(value = "MILESTONE_ID", type = IdType.AUTO)
    private Long milestoneId;

    /** 会计年度 */
    @TableField("KJND")
    private String kjnd;

    /** 公司/机构代码 */
    @TableField("GSDM")
    private String gsdm;

    /** 里程碑编号 */
    @TableField("MILESTONE_CODE")
    private String milestoneCode;

    /** 状态名称 */
    @TableField("STATUS_NAME")
    private String statusName;

    /** 里程碑描述 */
    @TableField("MILESTONE_DESC")
    private String milestoneDesc;

    /** 删除标志（0-未删除，1-已删除） */
    @TableField("DEL")
    @TableLogic(value = "0", delval = "1")
    private Integer del;
}




