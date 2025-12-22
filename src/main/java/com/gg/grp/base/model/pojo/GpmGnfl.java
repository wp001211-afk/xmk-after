package com.gg.grp.base.model.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("GPM_GNFL")
public class GpmGnfl {
    /**
     * 代码
     */
    @TableId("CODE")
    private String code;

    /**
     * 名称
     */
    @TableField("NAME")
    private String name;

    /**
     * 前端URL
     */
    @TableField("URL")
    private String url;

    /**
     * 默认PFP
     */
    @TableField("MODULECODE")
    private String modulecode;

    /**
     * 功能状态：1-启用，0-停用
     */
    @TableField("STATUS")
    private String status;
}
