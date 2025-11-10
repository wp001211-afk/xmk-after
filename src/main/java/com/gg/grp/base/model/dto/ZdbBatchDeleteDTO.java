package com.gg.grp.base.model.dto;

import lombok.Data;

import java.util.List;

@Data
public class ZdbBatchDeleteDTO {
    /**
     * 字典类型
     */
    private String zdlx;
    
    /**
     * 要删除的记录ID列表
     */
    private List<String> ids;
} 