package com.gg.grp.budget.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.budget.vo.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/07 11:27
 * @description : 预算管理参数类
 * @version: v1.0
 */
@Data
public class BudgetBillParam {

    /**
     * 预算项目信息
     */
    @JSONField(name = "baseInfo")
    @Schema(description = "预算项目信息")
    private HbgXmmlVO hbgXmmlVO;

    /**
     * 年度预算绩效指标信息
     */
    @JSONField(name = "ndjxzbList")
    @Schema(description = "年度预算绩效指标信息")
    private List<HbgYsjxzbVO> hbgYsjxzbVOList;

    /**
     * 预算明细数据
     */
    @JSONField(name = "mxsjList")
    @Schema(description = "预算明细数据")
    private List<HbgJfbVO> hbgJfbVOList;

    /**
     * 预算项目概述信息
     */
    @JSONField(name = "xmgs")
    @Schema(description = "预算项目概述信息")
    private HbgXmgsVO hbgXmgsVO;

    /**
     * 预算绩效目标信息
     */
    @JSONField(name = "jxmb")
    @Schema(description = "预算绩效目标信息")
    private HbgJxmbVO hbgJxmbVO;

}
