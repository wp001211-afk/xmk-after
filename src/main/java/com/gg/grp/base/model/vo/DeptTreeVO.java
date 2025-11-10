package com.gg.grp.base.model.vo;

import lombok.Data;

import java.util.List;

/**
 * 部门树形结构VO
 * @author rmx
 */
@Data
public class DeptTreeVO {

    /**
     * 部门代码，作为树形结构的id
     */
    private String id;

    /**
     * 部门名称，作为树形结构的label
     */
    private String label;

    /**
     * 子部门列表
     */
    private List<DeptTreeVO> children;

    /**
     * 构造方法
     */
    public DeptTreeVO() {
    }

    /**
     * 构造方法
     * @param id 部门代码
     * @param label 部门名称
     */
    public DeptTreeVO(String id, String label) {
        this.id = id;
        this.label = label;
    }

    /**
     * 构造方法
     * @param id 部门代码
     * @param label 部门名称
     * @param children 子部门列表
     */
    public DeptTreeVO(String id, String label, List<DeptTreeVO> children) {
        this.id = id;
        this.label = label;
        this.children = children;
    }
} 