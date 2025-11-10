package com.gg.grp.base.model.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 工作流配置实体类
 * @author rmx
 */
@Data
@TableName("PUBWORKFLOW")
public class PubWorkflow {

    @TableField("GSDM")
    private String gsdm;

    @TableField("KJND")
    private String kjnd;

    @TableField("FLOWCODE")
    private String flowcode;

    @TableField("FLOWNAME")
    private String flowname;

    @TableField("MODNAME")
    private String modname;

    @TableField("BIZCODE")
    private String bizcode;

    @TableField("BIZNAME")
    private String bizname;

    @TableField("ISSTART")
    private String isstart;

    @TableField("REMARK")
    private String remark;
} 