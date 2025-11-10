package com.gg.grp.base.model.dto;

import lombok.Data;

/**
 * 部门分页查询DTO
 */
@Data
public class BmxxPageQueryDTO {
    
    /**
     * 当前页码（从1开始）
     */
    private Integer current = 1;
    
    /**
     * 每页大小
     */
    private Integer size = 10;
    
    /**
     * 部门代码（模糊查询）
     */
    private String deptCode;
    
    /**
     * 部门名称（模糊查询）
     */
    private String deptName;

    /**
     * 查询条件（模糊查询）
     */
    private String condition;

} 