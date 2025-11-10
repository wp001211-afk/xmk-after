package com.gg.grp.base.model.dto;

import lombok.Data;

@Data
public class ZdbDeleteDTO {
    /**
     * 字典类型
     */
    private String zdlx;
    
    /**
     * 要删除的记录ID
     */
    private String id;
} 