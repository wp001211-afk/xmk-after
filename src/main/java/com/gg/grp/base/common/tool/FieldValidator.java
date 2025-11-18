package com.gg.grp.base.common.tool;

import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.model.dto.QueryPageDto;
import org.apache.poi.ss.formula.functions.T;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * @author: WangPeng
 * @createTime: 2025/11/14 16:16
 * @description:
 * @version: v1.0
 */
public class FieldValidator {
    /**
     * 必填字符串校验（null 或空字符串都抛异常）
     * @param value 判断的值
     * @param fieldName 字段名称
     * @return 去除首尾空格后的非空字符串
     */
    public static String requireNonBlank(String value, String fieldName) {
        return Optional.ofNullable(value)
                .map(String::trim) // 去掉首尾空格
                .filter(s -> !s.isEmpty()) // 过滤空串
                .orElseThrow(() -> new GlobalException(fieldName + "不能为空或空字符串"));
    }

    /**
     * 列表非空校验
     * @param list 判断的列表
     * @param fieldName 字段名称
     * @return 原列表（如果非空）
     */
    public static String requireNonEmpty(List<T> list, String fieldName) {
        return Optional.ofNullable(list)
                .filter(l -> !l.isEmpty())
                .map(Object::toString)
                .orElseThrow(() -> new GlobalException(fieldName + "不能为空或空列表"));
    }

    /**
     * 判断的值
     * @param value
     * @return
     */
    public static  String normalizeBlank(String value) {
        return Optional.ofNullable(value)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .orElse(null);
    }
    /**
     * 通用必填校验
     * @param value 判断的值
     * @param fieldName 字段名称
     * @return 非空的值
     */
    public static <T> T requireNonNull(T value, String fieldName) {
        return Optional.ofNullable(value)
                .orElseThrow(() -> new GlobalException(fieldName + " 不能为空"));
    }

    /**
     * 通用必填校验（自定义异常消息）
     * @param value 判断的值
     * @param message 自定义异常消息
     * @return 非空的值
     */
    public static <T> T requireObjectNonNull(T value, String message) {
        return Optional.ofNullable(value)
                .orElseThrow(() -> new GlobalException(message));
    }

    /**
     * 分页参数必填校验
     * @param value 分页查询参数
     */
    public static void requireNonNull(QueryPageDto value) {
        // 检查页码
        Optional.ofNullable(value.getPageNum())
                .orElseThrow(() -> new GlobalException("页码不能为空"));
        // 检查每页大小
        Optional.ofNullable(value.getPageSize())
                .orElseThrow(() -> new GlobalException("每页大小不能为空"));
    }

    /**
     * 通用可选处理 (null 就返回 null)
     * @param value 待处理的值
     * @return 原值或 null
     */
    public static <T> T normalizeNull(T value) {
        return Optional.ofNullable(value).orElse(null);
    }

    /**
     * 附带规则的非空判断
     * @param value 判断的值
     * @param fieldName 提示词的字段名
     * @param predicate 验证规则
     * @param message 规则提示词
     * @return 通过验证的值
     * @param <T> 泛型类型
     */
    public static <T> T requireNonNullAnd(T value, String fieldName, Predicate<T> predicate, String message) {
        return Optional.ofNullable(value)
                .filter(predicate)
                .orElseThrow(() -> new GlobalException(fieldName + " 不合法: " + message));
    }

}
