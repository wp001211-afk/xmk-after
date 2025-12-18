package com.gg.grp.paymentProject.param;

import lombok.Data;

/**
 * @author: WangPeng
 * @createTime: 2025/12/18 11:54
 * @description:
 * @version: v1.0
 */
@Data
public class PayParam {

    /**
     * 付款方式
     */
    private String fkfs;

    /**
     * 模糊查询条件
     */
    private String con;

    private Integer pageNum;

    private Integer pageSize;

}
