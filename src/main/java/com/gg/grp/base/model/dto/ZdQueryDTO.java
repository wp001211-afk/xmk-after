package com.gg.grp.base.model.dto;

import lombok.Data;

@Data
public class ZdQueryDTO {
    /**
     * 当前页码
     */
    private Integer current = 1;

    /**
     * 每页大小
     */
    private Integer size = 10;

    private String zdlx;

    private String zddm;

    private String condition;

}
