package com.gg.grp.openDataRest.controller;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.openDataRest.common.utils.HttpUtils;
import com.gg.grp.openDataRest.model.HrInfoMidEntity;
import com.gg.grp.openDataRest.service.AccessTokenService;
import com.gg.grp.openDataRest.service.HrInfoMidEntityService;
import com.gg.grp.openDataRest.service.QueryDataService;
import com.itextpdf.text.pdf.PRIndirectReference;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.RequiredArgsConstructor;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.message.BasicHeader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author 2017
 * @since Created in 2023-12-28 11:04:58
 */
@RestController
@Schema(name = "开放数据接口调用示例")
@RequiredArgsConstructor
public class OpenDataRestController {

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
    //人员信息数据接口
    @Value("${openDataRest.userInfoUri}")
    private  String DATA_URL ;
    //人员通讯方式数据接口
    @Value("${openDataRest.userContactUri}")
    private String userContactUri;
    //部门信息数据接口
    @Value("${openDataRest.deptInfoUri}")
    private String deptInfoUri;

    /**
     * 人事信息调用接口示例
     */
    @Operation(summary = "查询接口数据", method = "POST")
    @RequestMapping(value = "/rest/queryData")
    public Object queryData(@RequestParam Map<String, String> params) throws HttpException {
        // 认证接口与应用KEY，应用密钥
//        String tokenUrl = "http://127.0.0.1:5075/zfdc/oauth2/accessToken";
//        String tokenUrl = "https://data.zjjs.edu.cn/zfdc/oauth2/accessToken";
//        String appKey = "EEDD96E188E06359E0534B1D470A4084";
//        String appSecret = "MIIBUwIBADANBgkqhkiG9w0BAQEFAASCAT0wggE5AgEAAkEAjoo7w58/NJ8GWHrxX4gEOKWPGO6Db0tpUyGRv5CD6eHoLRLjhMahdIkO1fKVNRM0N9Oq2JU+8OSKhidDfp+eqQIDAQABAkBgmt1wcsCCqHjDhOeMSIIb5lE6o4Re7KxAlFLUk1xkKR1ljqBA0RE2ydLS9D6aMo+Fex1ERo8MzajOnye7SOuRAiEAx4eH+hdFCicy2E7n7QfvuE6Jkv5F9cDqDhQE3MjNd/0CIQC24agKvRN45+pK5yj8woATxPDVmqtkNe2Z3f/mBNpTHQIgCeEnFXYDgB4ywU0e5Lio4Ppai4G1mxaDQFEzcG8s5U0CIGM1RtOMfmO4a4D2pWV4ncIbtAosPY2/M4WkyI0fVNCBAiBzLmlGyp3B3bQzrxhza+EjVJJUIDvdDVskBxg4dSYa+g==";
        // 获取认证Token信息
        String accessToken = this.accessTokenService.getAccessToken(tokenUrl, appKey, appSecret);
        // 请求头添加认证Token信息
        List<Header> headers = new ArrayList<>();
        headers.add(new BasicHeader("Authorization", "Bearer " + accessToken));
        headers.add(new BasicHeader("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8"));

        // 注：1. 请先使用postman功能调试接口是否可以正常调用成功；
        // 2. 需确保调用服务对应的IP是否授权，应用信息是否正确，否则接口调用可能会出现异常。

        // 数据接口
//        String dataUrl = "http://127.0.0.1:5075/zfdc/api/metadata/V1.0/object_E43E4AE93C682860E0534B1D470ACBBC/getList";
//        String dataUrl = "https://data.zjjs.edu.cn/zfdc/api/metadata/V1.0/object_303521CF997E3F36E063F4010A0A5BC2/getList";
        return JSONObject.parse(HttpUtils.sendPost(DATA_URL, params, headers));
    }
    /**
     * 人事通讯方式信息调用接口示例
     */
    @Operation(summary = "查询接口数据", method = "POST")
    @RequestMapping(value = "/rest/queryGrtxfsData")
    public Object queryGrtxfsData(@RequestParam Map<String, String> params) throws HttpException {
        // 认证接口与应用KEY，应用密钥
//        String tokenUrl = "http://127.0.0.1:5075/zfdc/oauth2/accessToken";
//        String tokenUrl = "https://data.zjjs.edu.cn/zfdc/oauth2/accessToken";
//        String appKey = "EEDD96E188E06359E0534B1D470A4084";
//        String appSecret = "MIIBUwIBADANBgkqhkiG9w0BAQEFAASCAT0wggE5AgEAAkEAjoo7w58/NJ8GWHrxX4gEOKWPGO6Db0tpUyGRv5CD6eHoLRLjhMahdIkO1fKVNRM0N9Oq2JU+8OSKhidDfp+eqQIDAQABAkBgmt1wcsCCqHjDhOeMSIIb5lE6o4Re7KxAlFLUk1xkKR1ljqBA0RE2ydLS9D6aMo+Fex1ERo8MzajOnye7SOuRAiEAx4eH+hdFCicy2E7n7QfvuE6Jkv5F9cDqDhQE3MjNd/0CIQC24agKvRN45+pK5yj8woATxPDVmqtkNe2Z3f/mBNpTHQIgCeEnFXYDgB4ywU0e5Lio4Ppai4G1mxaDQFEzcG8s5U0CIGM1RtOMfmO4a4D2pWV4ncIbtAosPY2/M4WkyI0fVNCBAiBzLmlGyp3B3bQzrxhza+EjVJJUIDvdDVskBxg4dSYa+g==";
        // 获取认证Token信息
        String accessToken = this.accessTokenService.getAccessToken(tokenUrl, appKey, appSecret);
        // 请求头添加认证Token信息
        List<Header> headers = new ArrayList<>();
        headers.add(new BasicHeader("Authorization", "Bearer " + accessToken));
        headers.add(new BasicHeader("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8"));

        // 注：1. 请先使用postman功能调试接口是否可以正常调用成功；
        // 2. 需确保调用服务对应的IP是否授权，应用信息是否正确，否则接口调用可能会出现异常。

        // 数据接口
//        String dataUrl = "http://127.0.0.1:5075/zfdc/api/metadata/V1.0/object_E43E4AE93C682860E0534B1D470ACBBC/getList";
//        String dataUrl = "https://data.zjjs.edu.cn/zfdc/api/metadata/V1.0/object_303521CF997E3F36E063F4010A0A5BC2/getList";
        return JSONObject.parse(HttpUtils.sendPost(userContactUri, params, headers));
    }

    /**
     * 部门信息调用接口示例
     */
    @Operation(summary = "查询接口数据", method = "POST")
    @RequestMapping(value = "/rest/queryDeptData")
    public Object queryDeptData(@RequestParam Map<String, String> params) throws HttpException {
        // 认证接口与应用KEY，应用密钥
//        String tokenUrl = "http://127.0.0.1:5075/zfdc/oauth2/accessToken";
//        String tokenUrl = "https://data.zjjs.edu.cn/zfdc/oauth2/accessToken";
//        String appKey = "EEDD96E188E06359E0534B1D470A4084";
//        String appSecret = "MIIBUwIBADANBgkqhkiG9w0BAQEFAASCAT0wggE5AgEAAkEAjoo7w58/NJ8GWHrxX4gEOKWPGO6Db0tpUyGRv5CD6eHoLRLjhMahdIkO1fKVNRM0N9Oq2JU+8OSKhidDfp+eqQIDAQABAkBgmt1wcsCCqHjDhOeMSIIb5lE6o4Re7KxAlFLUk1xkKR1ljqBA0RE2ydLS9D6aMo+Fex1ERo8MzajOnye7SOuRAiEAx4eH+hdFCicy2E7n7QfvuE6Jkv5F9cDqDhQE3MjNd/0CIQC24agKvRN45+pK5yj8woATxPDVmqtkNe2Z3f/mBNpTHQIgCeEnFXYDgB4ywU0e5Lio4Ppai4G1mxaDQFEzcG8s5U0CIGM1RtOMfmO4a4D2pWV4ncIbtAosPY2/M4WkyI0fVNCBAiBzLmlGyp3B3bQzrxhza+EjVJJUIDvdDVskBxg4dSYa+g==";
        // 获取认证Token信息
        String accessToken = this.accessTokenService.getAccessToken(tokenUrl, appKey, appSecret);
        // 请求头添加认证Token信息
        List<Header> headers = new ArrayList<>();
        headers.add(new BasicHeader("Authorization", "Bearer " + accessToken));
        headers.add(new BasicHeader("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8"));

        // 注：1. 请先使用postman功能调试接口是否可以正常调用成功；
        // 2. 需确保调用服务对应的IP是否授权，应用信息是否正确，否则接口调用可能会出现异常。

        // 数据接口
//        String dataUrl = "http://127.0.0.1:5075/zfdc/api/metadata/V1.0/object_E43E4AE93C682860E0534B1D470ACBBC/getList";
//        String dataUrl = "https://data.zjjs.edu.cn/zfdc/api/metadata/V1.0/object_303521CF997E3F36E063F4010A0A5BC2/getList";
        return JSONObject.parse(HttpUtils.sendPost(deptInfoUri, params, headers));
    }


}
