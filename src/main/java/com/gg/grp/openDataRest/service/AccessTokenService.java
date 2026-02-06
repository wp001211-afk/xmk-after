package com.gg.grp.openDataRest.service;

import org.apache.http.HttpException;

/**
 * @author 2017
 * @since Created in 2023-12-28 10:14:29
 */
public interface AccessTokenService {

    /**
     * 获取认证Token
     *
     * @param tokenUrl  认证Token接口地址
     * @param appKey    应用KEY
     * @param appSecret 应用秘钥
     * @return 认证Token信息
     * @throws HttpException
     */
    String getAccessToken(String tokenUrl, String appKey, String appSecret) throws HttpException;



}
