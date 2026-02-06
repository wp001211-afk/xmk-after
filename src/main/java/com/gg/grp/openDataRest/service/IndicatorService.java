package com.gg.grp.openDataRest.service;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.openDataRest.param.OpenApiDetailedIndicatorParam;

/**
 * @author: WangPeng
 * @createTime: 2026/02/06 15:01
 * @description:
 * @version: v1.0
 */
public interface IndicatorService {

    /**
     * 查询个人指标列表
     */
    Result<Object> getPersonalIndicatorList(OpenApiDetailedIndicatorParam param, String apiKey);

    /**
     * 查询个人指标明细
     */
    Result<Object> getPersonalIndicatorDetailList(OpenApiDetailedIndicatorParam param, String apiKey);
    /**
     * 查询部门指标列表
     */
    Result<Object> getDeptIndicatorList(OpenApiDetailedIndicatorParam param, String apiKey);
    /**
     * 查询部门指标列表明细
     */
    Result<Object> getDeptIndicatorDetailList(OpenApiDetailedIndicatorParam param, String apiKey);
}
