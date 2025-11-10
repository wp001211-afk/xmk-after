package com.gg.grp.base.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum CftBillStatus{
    /**
     * 正式流程
     */
    NEW(0,"正式流程"),
    /**
     * 预览正式流程
     *
     */
    PREVIEW(0,"预览正式流程"),
    /**
     * 已保存
     */
    SAVED(1,"临时保存的流程");

    /**
     * 代码
     */
    private final Integer code;
    /**
     * 名称
     */
    private final String name;
}
