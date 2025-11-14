package com.gg.grp.expert.param;

import lombok.Data;

import javax.xml.stream.events.ProcessingInstruction;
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

}
