package com.gg.grp.base.model.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 用户选中列表保存DTO
 * @author rmx
 */
@Data
public class UseRoleSaveDTO {

    /**
     * 选中的列
     */
    private String selectedColumns;

    /**
     * 类型
     */
    @NotBlank(message = "类型不能为空")
    private String type;
} 