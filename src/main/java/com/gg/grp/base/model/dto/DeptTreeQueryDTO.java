package com.gg.grp.base.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 部门树查询DTO
 * @author rmx
 */
@Data
@Schema(description = "部门树查询DTO")
public class DeptTreeQueryDTO {

    /**
     * 部门代码（模糊查询）
     */
    @Schema(description = "部门代码")
    private String deptCode;

    /**
     * 部门名称（模糊查询）
     */
    @Schema(description = "部门名称")
    private String deptName;

    /**
     * 通用查询条件（模糊查询部门代码或部门名称）
     */
    @Schema(description = "通用查询条件，模糊匹配部门代码或部门名称")
    private String condition;

} 