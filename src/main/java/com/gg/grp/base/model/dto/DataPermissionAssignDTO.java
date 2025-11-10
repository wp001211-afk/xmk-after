package com.gg.grp.base.model.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 数据权限分配DTO
 */
@Data
public class DataPermissionAssignDTO {
    
    /**
     * 职员代码
     */
    @NotBlank(message = "职员代码不能为空")
    private String zydm;
    
    /**
     * 数据权限代码
     */
    @NotBlank(message = "数据权限代码不能为空")
    private String datacode;
} 