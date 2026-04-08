package com.gg.grp.check.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.deserializer.BillnoTypeByModeDeserializer;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.CheckBillType;
import lombok.Data;
import org.openxmlformats.schemas.drawingml.x2006.chart.STErrBarType;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/11/25 20:17
 * @description:
 * @version: v1.0
 */
@Data
@Accessors(chain = true)
public class QueryCheckParam {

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
     * 单据类型
     */
    @JSONField(name = "billType", serialize = false,deserializeUsing = BillnoTypeByModeDeserializer.class)
    protected CheckBillType billType;

    /**
     * 单据编号
     */
    @JSONField(name = "billNo")
    private String billNo;

    /**
     * 单据审核状态
     */
    @JSONField(name = "status", serialize = false,deserializeUsing = BillCheckStatusJsonDeserializer.class)
    private Integer status;


    /**
     * 已审核日志的状态
     */
    private String atype;

    private String kjnd;

    /**
     * 查询条件
     */
    private String condition;

    private Integer djlx;
}
