package com.gg.grp.argument.vo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.deserializer.BillCheckStatusJsonDeserializer;
import com.gg.grp.base.common.serializer.BillCheckStatusObjectSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author: WangPeng
 * @createTime: 2025/12/01 11:05
 * @description:
 * @version: v1.0
 */
@Data
public class CheckLZDBillVO {
    /**
     * 单据编号
     */
    private String billNo;

    private String xmbh;
    /**
     * 节点名称
     */
    private String nodeName;
    /**
     * 备注
     */
    private String remark;
    /**
     *  申请人ID
     */
    private String proposerId;
    /**
     * 申请人名称
     */
    private String proposer;
    /**
     * 单据申报时间
     */
    private LocalDateTime sbsj;
    /**
     * 流程发起时间
     */
    private LocalDateTime fqsj;
    /**
     * 单据名称
     */
    private String billName;
    /**
     * 单据金额
     */
    private BigDecimal money;
    /**
     * 单据审批人列表
     */
    private String shrList;
    /**
     * 单据流程名称
     */
    private String flowName;
    /**
     * 是否结束
     */
    private String whetherEnd;
    /**
     * 单据状态
     */
    private Integer status;
    /**
     * 会议时间
     */
    private LocalDateTime hysj;
    /**
     * 会议地点
     */
    private String hydd;
    /**
     * 会议标题
     */
    private String hybt;

    /**
     * 总数(分页)
     */
    private Long total;

    /**
     * 记录序号
     */
    private Long rn;
}
