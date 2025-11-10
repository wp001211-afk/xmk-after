package com.gg.grp.base.model.dto;

import lombok.Data;

@Data
public class RoleDto {
    private String roleCode;

    private String roleName;

    /**
     * 唯一识别码
     */
    private String id;

    /**
     * 角色页签List
     */
    private String gnflLists;

    /**
     * 角色授权人员List
     */
    private String roleUserLists;

    /**
     * 角色授权指标List
     */
    private String indexLists;

    /**
     * 网页端审核指标时，传授权人
     */
    private String sqr;
}
