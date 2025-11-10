package com.gg.grp.base.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 单据类型枚举
 */
@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum BillnoConstant {

    ZCGL("commitProxyByZcglbh", "资产管理", "ZCGL_FLOW_001", "资产申请审核流程", "资产管理");

    private String method;

    private String businessType;

    private String flowCode;

    private String flowName;

    private String bizName;

} 