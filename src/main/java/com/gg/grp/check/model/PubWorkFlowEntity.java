package com.gg.grp.check.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 工作流程表
 * @TableName PUBWORKFLOW
 */
@TableName(value ="PUBWORKFLOW")
@Data
public class PubWorkFlowEntity {
    /**
     * 
     */
    @TableField(value = "GSDM")
    private String gsdm;

    /**
     * 
     */
    @TableField(value = "KJND")
    private String kjnd;

    /**
     * 流程代码
     */
    @TableId(value = "FLOWCODE")
    private String flowCode;

    /**
     * 流程名称
     */
    @TableField(value = "FLOWNAME")
    private String flowName;

    /**
     * 
     */
    @TableField(value = "MODNAME")
    private String modName;

    /**
     * 
     */
    @TableField(value = "BIZCODE")
    private String bizCode;

    /**
     * 
     */
    @TableField(value = "BIZNAME")
    private String bizName;

    /**
     * 
     */
    @TableField(value = "ISSTART")
    private String isStart;

    /**
     * 
     */
    @TableField(value = "REMARK")
    private String remark;
}