package com.gg.grp.openDataRest.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.openDataRest.common.bean.AccessTokenResponse;
import com.gg.grp.openDataRest.common.bean.TokenEntity;
import com.gg.grp.openDataRest.common.utils.HttpUtils;
import com.gg.grp.openDataRest.service.AccessTokenService;
import io.swagger.v3.oas.annotations.media.Schema;
import org.apache.http.HttpException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author 2017
 * @since Created in 2023-12-28 10:14:55
 */
@Service
@Schema(description = "认证Token请求方法实现")
public class AccessTokenServiceImpl implements AccessTokenService {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private final ConcurrentHashMap<String, AccessTokenResponse> accessTokenMap = new ConcurrentHashMap<>();

    @Override
    public String getAccessToken(String tokenUrl, String appKey, String appSecret) throws HttpException {
        // 1. 查询缓存在这种是否存在对应应用的accessToken信息
        AccessTokenResponse accessTokenResponse = this.accessTokenMap.get(appKey);
        if (null != accessTokenResponse) {
            if (accessTokenResponse.checkTokenTime()) {
                return accessTokenResponse.getAccessToken();
            }
        }

        // 2. 缓存不存在或Token已过期，需要重新调用接口获取
        Map<String, String> tokenParams = new HashMap<>(8);
        tokenParams.put("appKey", appKey);
        System.out.println("认证接口请求参数：{}" + appKey);
        tokenParams.put("appSecret", appSecret);
        System.out.println("认证接口请求参数：{}" + appSecret);
        String tokenResponse = HttpUtils.sendPost(tokenUrl, tokenParams, new ArrayList<>());
        logger.warn("认证接口响应信息：{}", tokenResponse);
        AccessTokenResponse accessToken = JSONObject.parseObject(tokenResponse, AccessTokenResponse.class);
        if (!"success".equalsIgnoreCase(accessToken.getStatus())) {
            throw new RuntimeException("Token认证接口调用失败，失败信息：" + accessToken.getToken());
        }

        TokenEntity tokenEntity = JSONObject.parseObject(accessToken.getToken(), TokenEntity.class);
        accessToken.setTokenExpiryTime(tokenEntity.getTokenExpiryTime());
        accessToken.setAccessToken(tokenEntity.getAccessToken());
        // 设置缓存Token的有效时常，默认为5400秒，只要消息接口返回的认证Token有效时间即可
        accessToken.setExpireTime(5400L);
        accessToken.setLastRefreshTime(System.currentTimeMillis());
        // 本地缓存有效accessToken
        this.accessTokenMap.put(appKey, accessToken);

        return accessToken.getAccessToken();
    }

}
