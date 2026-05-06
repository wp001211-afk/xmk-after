package com.gg.grp.base.common.consts;

import lombok.Data;

/**
 * 统一API响应结果
 */
@Data
public class Result<T> {

    /**
     * 响应码
     */
    private Integer code;

    /**
     * 响应消息
     */
    private String message;

    /**
     * 响应数据
     */
    private T data;

    private Integer total;

    /**
     * 请求是否成功
     */
    private Boolean success;

    public Result() {
    }

    public Result(Integer code, String message, T data, Boolean success) {
        this.code = code;
        this.message = message;
        this.data = data;
        this.success = success;
    }
    public Result(Integer code, String message, T data, Boolean success, Integer total) {
        this.code = code;
        this.message = message;
        this.data = data;
        this.success = success;
        this.total = total;
    }

    /**
     * 成功响应
     */
    public static <T> Result<T> success() {
        return new Result<>(200, "操作成功", null, true);
    }

    /**
     * 成功响应（带数据）
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data, true);
    }

    /**
     * 成功响应（带消息和数据）
     */
    public static <T> Result<T> success(String message, T data) {
        return new Result<>(200, message, data, true);
    }
    /**
     * 成功响应（带消息和数据）
     */
    public static <T> Result<T> success(String message, T data,Integer total) {
        return new Result<>(200, message, data, true, total);
    }

    /**
     * 成功响应（带消息和数据）
     */
    public static <T> Result<T> success(String message) {
        return new Result<>(200, message, null, true);
    }

    /**
     * 失败响应
     */
    public static <T> Result<T> error() {
        return new Result<>(500, "操作失败", null, false);
    }

    /**
     * 失败响应（带消息）
     */
    public static <T> Result<T> error(String message) {
        return new Result<>(500, message, null, false);
    }

    /**
     * 失败响应（带错误码和消息）
     */
    public static <T> Result<T> error(Integer code, String message) {
        return new Result<>(code, message, null, false);
    }

    /**
     * 失败响应（带错误码和消息）
     */
    public static <T> Result<T> error(String message,T data) {
        return new Result<>(500, message, data, false);
    }


    /**
     * 参数校验失败响应
     */
    public static <T> Result<T> validateError(String message) {
        return new Result<>(400, message, null, false);
    }
}