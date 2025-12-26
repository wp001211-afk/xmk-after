package com.gg.grp.base.common.config;

import com.gg.grp.base.annotation.IgnoreResponseAdvice;
import com.gg.grp.base.common.consts.Result;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

//全局的响应体增强器,启用的时候，需要给对文件流操作的方法添加@Ignore注解
//@RestControllerAdvice("com.gg.grp")
public class ResponseAdvice implements ResponseBodyAdvice {

    @Override
    public boolean supports(MethodParameter returnType, Class converterType) {
        if (returnType.hasMethodAnnotation(IgnoreResponseAdvice.class)){
            return false;
        }
        if (returnType.getContainingClass().isAnnotationPresent(IgnoreResponseAdvice.class) ||
                (returnType.getMethod() != null && returnType.getMethod().isAnnotationPresent(IgnoreResponseAdvice.class))
        ) {
            return false;
        }
        return true;
    }

    /**
     * 对返回数据进行包装
     * 作用对于那些在controller中直接返回数据类型的接口，进行数据包
     * @param body 原始数据
     * @param returnType 返回类型
     * @param selectedContentType 选择的媒体类型
     * @param selectedConverterType 选择的转换器类型
     * @param request
     * @param response
     * @return
     */
    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType, Class selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {
        if (body instanceof Result){
            return body;
        }else{
            return Result.success(body);
        }
    }
}
