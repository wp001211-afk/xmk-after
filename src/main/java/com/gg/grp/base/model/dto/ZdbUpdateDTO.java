package com.gg.grp.base.model.dto;

import lombok.Data;

@Data
public class ZdbUpdateDTO {
    /**
     * 字典类型
     */
    private String zdlx;
    
    /**
     * 要更新的记录ID
     */
    private String id;
    
    /**
     * 代码
     */
    private String dm;
    
    /**
     * 名称
     */
    private String mc;
    
    /**
     * 负责人代码（仅部门信息使用）
     */
    private String fzrdm;
    
    /**
     * 助记码
     */
    private String zjm;
    
    /**
     * 备注
     */
    private String bz;
} 