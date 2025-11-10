package com.gg.grp.base.common.converter;

import java.util.List;

/**
 * 通用转换接口
 * 支持任意两种类型之间的转换
 * @param <S> 源类型
 * @param <T> 目标类型
 */
public interface BaseConverter<S, T> {

    /**
     * 单个对象转换
     * @param source 源对象
     * @return 目标对象
     */
    T toTarget(S source);

    /**
     * 单个对象反向转换
     * @param target 目标对象
     * @return 源对象
     */
    S toSource(T target);

    /**
     * List转换
     * @param sourceList 源对象List
     * @return 目标对象List
     */
    List<T> toTargetList(List<S> sourceList);

    /**
     * List反向转换
     * @param targetList 目标对象List
     * @return 源对象List
     */
    List<S> toSourceList(List<T> targetList);
} 