package com.gg.grp.openDataRest.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.openDataRest.common.utils.HttpUtils;
import com.gg.grp.openDataRest.service.AccessTokenService;
import com.gg.grp.openDataRest.service.QueryDataService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.message.BasicHeader;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author: WangPeng
 * @createTime: 2026/01/26 18:41
 * @description:
 * @version: v1.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class queryDataServiceImpl implements QueryDataService {

    private final AccessTokenService accessTokenService;
    //获取token请求地址
    @Value("${openDataRest.tokenUri}")
    private String tokenUrl ;
    // 应用KEY
    @Value("${openDataRest.appKey}")
    private String appKey;
    //应用密钥
    @Value("${openDataRest.appSecret}")
    private String appSecret;
    // 数据接口
    @Value("${openDataRest.userInfoUri}")
    private  String DATA_URL ;

    @Value("${openDataRest.userContactUri}")
    private String userContactUri;

    @Value("${openDataRest.deptInfoUri}")
    private String deptInfoUri;

    @Override
    public Object queryZyxxData(Map<String, String> params) {

        try {
            // 获取认证Token信息
            String accessToken = null;
            accessToken = accessTokenService.getAccessToken(tokenUrl, appKey, appSecret);
            // 请求头添加认证Token信息
            List<Header> headers = new ArrayList<>();
            headers.add(new BasicHeader("Authorization", "Bearer " + accessToken));
            headers.add(new BasicHeader("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8"));

            // 注：1. 请先使用postman功能调试接口是否可以正常调用成功；
            // 2. 需确保调用服务对应的IP是否授权，应用信息是否正确，否则接口调用可能会出现异常。
            // 数据接口
            Object parse = JSONObject.parse(HttpUtils.sendPost(DATA_URL, params, headers));
            log.info("请求数据接口响应信息：{}", parse);
            return  parse;
        } catch (HttpException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public Object queryZyGrtxfsData(Map<String, String> params) {

        try {
            // 获取认证Token信息
            String accessToken = null;
            accessToken = accessTokenService.getAccessToken(tokenUrl, appKey, appSecret);
            // 请求头添加认证Token信息
            List<Header> headers = new ArrayList<>();
            headers.add(new BasicHeader("Authorization", "Bearer " + accessToken));
            headers.add(new BasicHeader("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8"));

            // 注：1. 请先使用postman功能调试接口是否可以正常调用成功；
            // 2. 需确保调用服务对应的IP是否授权，应用信息是否正确，否则接口调用可能会出现异常。
            // 数据接口
            Object parse = JSONObject.parse(HttpUtils.sendPost(userContactUri, params, headers));
            log.info("请求数据接口响应信息：{}", parse);
            return  parse;
        } catch (HttpException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Object queryDeptData(Map<String, String> params) {

        try {
            // 获取认证Token信息
            String accessToken = null;
            accessToken = accessTokenService.getAccessToken(tokenUrl, appKey, appSecret);
            // 请求头添加认证Token信息
            List<Header> headers = new ArrayList<>();
            headers.add(new BasicHeader("Authorization", "Bearer " + accessToken));
            headers.add(new BasicHeader("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8"));

            // 注：1. 请先使用postman功能调试接口是否可以正常调用成功；
            // 2. 需确保调用服务对应的IP是否授权，应用信息是否正确，否则接口调用可能会出现异常。
            // 数据接口
            Object parse = JSONObject.parse(HttpUtils.sendPost(deptInfoUri, params, headers));
            log.info("请求数据接口响应信息：{}", parse);
            return  parse;
        } catch (HttpException e) {
            throw new RuntimeException(e);
        }
    }
}
