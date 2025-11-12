package com.gg.grp.projectBaseConfig.constant;

/**
 * 项目库开关配置常量
 *
 * @author shan
 * @date 2025-11-11
 */
public class ProjectSwitchConstant {

    /**
     * 操作状态：关闭
     */
    public static final Integer OPERATION_CLOSE = 0;

    /**
     * 操作状态：开启
     */
    public static final Integer OPERATION_OPEN = 1;

    /**
     * 删除标志：未删除
     */
    public static final Integer DEL_NO = 0;

    /**
     * 删除标志：已删除
     */
    public static final Integer DEL_YES = 1;

    /**
     * 获取操作状态文本
     *
     * @param operation 操作状态
     * @return 状态文本
     */
    public static String getOperationText(Integer operation) {
        if (operation == null) {
            return "未知";
        }
        return operation.equals(OPERATION_OPEN) ? "开启" : "关闭";
    }
}

