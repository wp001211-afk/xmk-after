package com.gg.grp.base.model.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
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
public class PubworkflowEntity {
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
    private String flowcode;

    /**
     * 流程名称
     */
    @TableField(value = "FLOWNAME")
    private String flowname;

    /**
     * 
     */
    @TableField(value = "MODNAME")
    private String modname;

    /**
     * 
     */
    @TableField(value = "BIZCODE")
    private String bizcode;

    /**
     * 
     */
    @TableField(value = "BIZNAME")
    private String bizname;

    /**
     * 
     */
    @TableField(value = "ISSTART")
    private String isstart;

    /**
     * 
     */
    @TableField(value = "REMARK")
    private String remark;
}