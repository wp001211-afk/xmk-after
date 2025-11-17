package com.gg.grp.project.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.project.vo.PmsFundsSourceVO;
import com.gg.grp.project.vo.PmsXmylxVO;
import lombok.Data;

import java.util.List;

/**
 * 项目预立项参数类
 * @author: shan
 * @createTime: 2025/11/14
 * @description: 项目预立项请求参数类
 * @version: v1.0
 */
@Data
public class ProjectPreParam {
    /**
     * 项目预立项基本信息
     */
    @JSONField(name = "baseInfo")
    private PmsXmylxVO baseInfo;

    /**
     * 项目资金来源
     */
    @JSONField(name = "fundsSourceList")
    private List<PmsFundsSourceVO> fundsSourceList;
}

