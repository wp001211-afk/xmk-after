package com.gg.grp.base.model.vo;

import com.alibaba.fastjson.annotation.JSONField;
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
    @JSONField(name = "name")
    private String comment;
}
