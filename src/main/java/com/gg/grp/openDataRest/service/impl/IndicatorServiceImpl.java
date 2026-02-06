package com.gg.grp.openDataRest.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.openDataRest.param.OpenApiDetailedIndicatorParam;
import com.gg.grp.openDataRest.service.IndicatorService;
import org.apache.poi.hssf.record.SSTRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

/**
 * @author: WangPeng
 * @createTime: 2026/02/06 15:02
 * @description:
 * @version: v1.0
 */

@Service
public class IndicatorServiceImpl implements IndicatorService {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${open-api.base-url}")
    private String baseUrl;
    @Value("${open-api.personalIndicator-url}")
    private String personalIndicatorUrl;
    @Value("${open-api.personalIndicatorDetail-url}")
    private String personalIndicatorDetailUrl;
    @Value("${open-api.deptIndicator-url}")
    private String deptIndicatorUrl;
    @Value("${open-api.deptIndicatorDetail-url}")
    private String deptIndicatorDetailUrl;

    @Override
    public Result<Object> getPersonalIndicatorList(OpenApiDetailedIndicatorParam param, String apiKey) {
        String url = baseUrl + personalIndicatorUrl;
        return callFinancialSystem(url, param, apiKey);
    }

    @Override
    public Result<Object> getPersonalIndicatorDetailList(OpenApiDetailedIndicatorParam param, String apiKey) {
        String url = baseUrl + personalIndicatorDetailUrl;
        return callFinancialSystem(url, param, apiKey);
    }

    @Override
    public Result<Object> getDeptIndicatorList(OpenApiDetailedIndicatorParam param, String apiKey) {
        String url = baseUrl + deptIndicatorUrl;
        return callFinancialSystem(url, param, apiKey);
    }

    @Override
    public Result<Object> getDeptIndicatorDetailList(OpenApiDetailedIndicatorParam param, String apiKey) {
        String url = baseUrl + deptIndicatorDetailUrl;
        return callFinancialSystem(url, param, apiKey);
    }

    private Result<Object> callFinancialSystem(String url, OpenApiDetailedIndicatorParam param, String apiKey) {
        // 参数验证
        if (param.getEmployeeCode() == null || param.getEmployeeCode().trim().isEmpty()) {
            return Result.error("职员编码不能为空");
        }

        try {
            // 构建请求头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            if (apiKey != null && !apiKey.trim().isEmpty()) {
                headers.set("X-API-Key", apiKey);
            }

            // 构建请求实体
            HttpEntity<OpenApiDetailedIndicatorParam> requestEntity = new HttpEntity<>(param, headers);

            // 发送请求到财务内控系统
            ResponseEntity<String> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    String.class
            );

            // 解析响应
            JSONObject jsonObject = JSONObject.parseObject(response.getBody());
            Result<Object> result = new Result<>();
            result.setSuccess(jsonObject.getBoolean("success"));
            result.setCode(jsonObject.getInteger("status"));
            result.setMessage(jsonObject.getString("msg"));
            result.setData(jsonObject.get("data"));
            result.setTotal(jsonObject.getInteger("pageCount"));

            return result;

        } catch (HttpClientErrorException | HttpServerErrorException e) {
            // 处理HTTP错误
            Result<Object> errorResponse = new Result<>();
            errorResponse.setSuccess(false);
            errorResponse.setCode(e.getRawStatusCode());
            errorResponse.setMessage("调用财务系统接口失败: " + e.getMessage());
            return errorResponse;
        } catch (Exception e) {
            // 处理其他异常
            Result<Object> errorResponse = new Result<>();
            errorResponse.setSuccess(false);
            errorResponse.setCode(500);
            errorResponse.setMessage("系统异常: " + e.getMessage());
            return errorResponse;
        }
    }

}
