package com.gg.grp.base.model.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * GPM_USERDATA表对应的实体类
 */
@Data
@TableName("GPM_USERDATA")
public class GpmUserData {
    
    /**
     * 职员代码
     */
    @TableId
    @TableField("zydm")
    private String zydm;
    
    /**
     * 数据编码
     */
    @TableField("DATACODE")
    private String datacode;
} 