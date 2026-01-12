package com.gg.grp.budget.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.deserializer.BillnoTypeByModeDeserializer;
import com.gg.grp.base.common.enums.CheckBillType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2026/01/07 11:29
 * @description:
 * @version: v1.0
 */
@Data
public class BudgetQueryParam {

    /**
     * 页码
     */
    @JSONField(name = "pageNum")
    private Integer pageNum;

    /**
     * 每页数量
     */
    @JSONField(name = "pageSize")
    private Integer pageSize;

    /**
     * 开始时间
     */
    @JSONField(name = "startTime")
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    @JSONField(name = "endTime")
    private LocalDateTime endTime;

    /**
     * 单据编号
     */
    @JSONField(name = "djbh")
    protected String djbh;

    /**
     * 状态
     */
    @JSONField(name = "status", serialize = false,deserializeUsing = BillCheckStatusJsonDeserializer.class)
    protected Integer status;


    private String kjnd;

    private String dept;

    private String xmfl;

    /**
     * 查询条件
     */
    private String condition;
}
