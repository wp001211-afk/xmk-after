package com.gg.grp.project.vo;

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
 * @createTime: 2025/12/01 11:55
 * @description:
 * @version: v1.0
 */
@Data
public class CheckProjectBillVO {
    /**
     * 单据编号
     */
    private String billNo;

    /**
     * 项目编号
     */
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
     * 单据年份
     */
    private String year;

    /**
     * 单据申报部门代码
     */
    private String sbbmdm;

    /**
     * 单据申报部门名称
     */
    private String sbbmmc;

    /**
     * 单据金额
     */
    private BigDecimal money;

    /**
     * 单据负责人代码
     */
    private String xmfzrdm;

    /**
     * 单据负责人名称
     */
    private String xmfzrmc;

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
     * 项目类型
     */
    private String xmlx;

    /**
     * 项目性质
     */
    private String xmxz;

    /**
     * 总数(分页)
     */
    private Long total;

    /**
     * 记录序号
     */
    private Long rn;

}
