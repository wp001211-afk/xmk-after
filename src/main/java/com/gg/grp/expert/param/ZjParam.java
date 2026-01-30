package com.gg.grp.expert.param;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import javax.xml.stream.events.ProcessingInstruction;
import java.util.List;
import java.util.PriorityQueue;

/**
 * @author: WangPeng
 * @createTime: 2025/11/11 10:39
 * @description:
 * @version: v1.0
 */
@Data
public class ZjParam {

    private String kjnd;

    private String zjxm;

    private Integer pageNum;

    private Integer pageSize;

    @JSONField(name = "zjgs")
    private List<String> zjgs;

    private Integer requiredCount;

}
