package com.gg.grp.base.model.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class BillTypeVO {
    /**
     * 代码
     */
    private Integer code;
    /**
     * 名称
     */
    @JsonProperty("name")
    private String comment;
}
