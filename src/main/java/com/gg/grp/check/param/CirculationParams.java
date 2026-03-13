package com.gg.grp.check.param;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/09/22 10:00
 * @description: 添加传阅信息表参数
 * @version: v1.0
 */
@Data
public class CirculationParams {

    /**
     * 单据编号
     */
    @JSONField(name = "djbh")
    private String djbh;

    /**
     * 单据类型
     */
    @JSONField(name = "djlx")
    private String djlx;

    /**
     * 附件附言
     */
    @JSONField(name = "fqfy")
    private String fqfy;

    /**
     * 上一节点名称
     */
    @JSONField(name = "nodeName")
    private String nodeName;

    /**
     * 下一节点名称
     */
    @JSONField(name = "nextNodeName")
    private String nextNodeName;

    /**
     * 传阅接收人
     */
    @JSONField(name = "cyjsrList")
    private List<String> cyjsrList;


    private String tbrdm;

    private String tbrmc;

    @JSONField(name = "pageSize")
    private Integer pageSize;

    @JSONField(name = "pageNum")
    private Integer pageNum;

    @JSONField(name = "beginDate")
    private String beginDate;

    @JSONField(name = "endDate")
    private String endDate;

    @JSONField(name = "isRead")
    private String isRead;


}
