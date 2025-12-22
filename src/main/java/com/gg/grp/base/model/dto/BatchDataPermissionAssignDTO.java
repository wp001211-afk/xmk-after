package com.gg.grp.base.model.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 批量数据权限分配DTO
 */
@Data
public class BatchDataPermissionAssignDTO {
    
    /**
     * 职员代码列表
     */
    @NotEmpty(message = "职员代码列表不能为空")
    private List<String> zydmList;
    
    /**
     * 数据权限代码
     */
    @NotEmpty(message = "专项类型代码不能为空")
    private List<String> dataCodeList;
} 