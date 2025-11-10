package com.gg.grp.base.model.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("GPM_ROLEGNFL")
public class GpmRolegnfl {

    /**
     * 角色代码
     */
    @TableId("ROLECODE")
    private String rolecode;

    /**
     * 功能分类代码
     */
    @TableField("GNFLCODE")
    private String gnflcode;
}
