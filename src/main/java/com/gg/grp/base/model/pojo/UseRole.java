package com.gg.grp.base.model.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户选中列表(USE_ROLE)实体类
 * @author rmx
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@TableName("USE_ROLE")
public class UseRole {

    /**
     * 公司代码
     */
    @TableField("GSDM")
    private String gsdm;

    /**
     * 用户ID
     */
    @TableField("USER_ID")
    private String userId;

    /**
     * 选中的列
     */
    @TableField("SELECTED_COLUMNS")
    private String selectedColumns;

    /**
     * 类型
     */
    @TableField("TYPE")
    private String type;
} 