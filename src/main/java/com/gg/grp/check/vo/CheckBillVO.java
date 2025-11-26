package com.gg.grp.check.vo;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * @author: WangPeng
 * @createTime: 2025/11/25 20:19
 * @description:
 * @version: v1.0
 */
@Data
public class CheckBillVO {
    /**
     * 单据类型
     */
    private String billType;

    /**
     * 单据编号
     */
    private String billNo;

    /**
     * 单据日期
     */
//    @JSONField(serializeUsing = InstantMilliSerializer.class)
    private Instant billDate;

    /**
     * 单据金额
     */
    private BigDecimal money;

    /**
     * 事由
     */
    private String note;

    /**
     * 单据状态
     */
//    @JSONField(serializeUsing = StatusSerializer.class)
    private Integer status;

    /**
     * 总数(分页)
     */
    @JSONField(serialize = false)
    private Long total;

    /**
     * 记录序号
     */
    @JSONField(serialize = false)
    private Long rn;

    private String atype;

    private String billTypeId;
}
