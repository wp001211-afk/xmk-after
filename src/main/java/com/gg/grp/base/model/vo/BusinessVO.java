package com.gg.grp.base.model.vo;

import lombok.Data;

/**
 * @author: WangPeng
 * @createTime: 2026/01/19 16:04
 * @description: 业务类型对象
 * @version: v1.0
 */
@Data
public class BusinessVO {

    /**
     * 业务id
     */
    private String businessCode;

    /**
     * 业务名称
     */
    private String businessName;

    /**
     * 业务描述
     */
    private String businessDesc;

}
