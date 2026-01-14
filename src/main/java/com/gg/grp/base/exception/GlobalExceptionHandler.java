package com.gg.grp.base.exception;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.exception.GlobalException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;

/**
 * 全局异常处理器
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * 处理自定义全局异常
     */
    @ExceptionHandler(GlobalException.class)
    @ResponseStatus(HttpStatus.OK)
    public Result handleGlobalException(GlobalException e, HttpServletRequest request) {

        String clientIp = getClientIp(request);

        log.error("业务异常详情 - Message: {}, IP: {}, Code: {}, StackTrace: ",
                e.getMessage(), clientIp, e.getCode(), e);

        System.err.println("业务异常: " + e.getMessage() + ", IP: " + clientIp + ", Code: " + e.getCode());

        log.error("业务异常完整堆栈: ", e);
        // 返回自定义错误码和错误信息
        return Result.error(e.getCode(), e.getMessage());
    }



    /**
     * 处理限流异常
     */
    @ExceptionHandler(RateLimitException.class)
    @ResponseStatus(HttpStatus.TOO_MANY_REQUESTS)
    public Result handleRateLimitException(RateLimitException e, HttpServletRequest request) {
        System.err.println("限流异常: " + e.getMessage() + ", IP: " + e.getClientIp() + ", Key: " + e.getLimitKey());

        // 返回429状态码和错误信息
        return Result.error(429, e.getMessage());
    }

    /**
     * 处理认证异常（登录失败）
     */
    @ExceptionHandler(BadCredentialsException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public Result handleBadCredentialsException(BadCredentialsException e, HttpServletRequest request) {
        String clientIp = getClientIp(request);
        System.err.println("登录认证失败: " + e.getMessage() + ", IP: " + clientIp);

        // 返回401状态码和错误信息
        return Result.error(401, e.getMessage());
    }

    /**
     * 处理其他认证异常
     */
    @ExceptionHandler(AuthenticationException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public Result handleAuthenticationException(AuthenticationException e, HttpServletRequest request) {
        String clientIp = getClientIp(request);
        System.err.println("认证异常: " + e.getMessage() + ", IP: " + clientIp);

        // 返回401状态码和错误信息
        return Result.error(401, "认证失败，请检查用户名和密码");
    }

    /**
     * 处理其他异常（兜底处理）
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.OK)
    public Result handleException(Exception e, HttpServletRequest request) {
        String clientIp = getClientIp(request);
        System.err.println("系统异常: " + e.getMessage() + ", IP: " + clientIp);
        log.error("系统异常信息: ", e);

        return Result.error(500,"请联系管理员!");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.OK)
    public Result handleValidationExceptions(MethodArgumentNotValidException ex) {
        // 从异常中获取第一个字段的错误信息
        FieldError firstError = ex.getBindingResult().getFieldError();
        if (firstError != null) {
            String fieldName = firstError.getField();
            String errorMessage = firstError.getDefaultMessage();

            return Result.error(500, errorMessage);
        }

        // 默认的降级处理
        return Result.error(500, "发生错误!");
    }

    /**
     * 获取客户端IP地址
     */
    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_CLIENT_IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return ip;
    }
} 