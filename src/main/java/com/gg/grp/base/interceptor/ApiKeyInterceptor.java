package com.gg.grp.base.interceptor;

import com.alibaba.fastjson.JSON;
import com.gg.grp.base.common.consts.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.Writer;

/**
 * API密钥校验拦截器
 * 用于校验外部系统调用接口时携带的API密钥
 */
@Component
public class ApiKeyInterceptor implements HandlerInterceptor {

    /**
     * API密钥请求头名称
     */
    private static final String API_KEY_HEADER = "X-API-Key";

    /**
     * 从配置文件读取API密钥
     */
    @Value("${open-api.projectApp-key:}")
    private String configuredApiKey;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 获取请求头中的API密钥
        String apiKey = request.getHeader(API_KEY_HEADER);

        // 校验API密钥
        if (!StringUtils.hasText(apiKey)) {
            writeErrorResponse(response, 401, "缺少API密钥，请在请求头中携带 " + API_KEY_HEADER);
            return false;
        }

        if (!StringUtils.hasText(configuredApiKey)) {
            writeErrorResponse(response, 500, "服务端未配置API密钥");
            return false;
        }

        if (!configuredApiKey.equals(apiKey)) {
            writeErrorResponse(response, 401, "API密钥无效");
            return false;
        }

        return true;
    }

    /**
     * 写入错误响应
     */
    private void writeErrorResponse(HttpServletResponse response, int code, String message) throws IOException {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(code);
        Writer writer = response.getWriter();
        Result<Object> result = Result.validateError(message);
        result.setCode(code);
        writer.write(JSON.toJSONString(result));
        writer.flush();
        writer.close();
    }
}
