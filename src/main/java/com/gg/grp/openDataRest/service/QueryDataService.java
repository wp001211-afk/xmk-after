package com.gg.grp.openDataRest.service;

import com.alibaba.fastjson.JSONObject;

import java.util.Map;

/**
 * @author: WangPeng
 * @createTime: 2026/01/26 18:40
 * @description:
 * @version: v1.0
 */
public interface QueryDataService {


    Object queryZyxxData(Map<String, String> params);

    /**
     * 获取用户个人通信方式
     * @param params
     * @return
     */
    Object queryZyGrtxfsData(Map<String, String> params);

    /**
     * 获取部门信息数据
     * @param params
     * @return
     */
    Object queryDeptData(Map<String, String> params);
}

