package com.gg.grp.project.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.vo.PmsFundsSourceVO;
import com.gg.grp.project.vo.PmsGroupMemberVO;
import com.gg.grp.project.vo.PmsXmxxVO;
import lombok.Data;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 14:32
 * @description: 项目申报参数类
 * @version: v1.0
 */
@Data
public class ProjectBillParam {
    /**
     * 项目信息
     */
    @JSONField(name = "baseInfo")
    private PmsXmxxVO pmsXmxxVO;

    /**
     * 项目资金来源
     */
    @JSONField(name = "fundsSourceList")
    private List<PmsFundsSourceVO> fundsSourceList;

    /**
     * 项目小组成员
     */
    @JSONField(name = "groupMemberList")
    private List<PmsGroupMemberVO> groupMemberList;

    /**
     * 申报类型 区分计划内申报-1和计划外申报-2
     */
    private Integer sblx;

}
