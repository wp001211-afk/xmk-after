package com.gg.grp.base.common.consts;

/**
 * @author: WangPeng
 * @createTime: 2025/11/18 17:40
 * @description: 审核状态常量类 用于统一管理审核流程中的各种状态值
 * @version: v1.0
 */


public final class AuditStatusConstants {

    private AuditStatusConstants() {
        // 防止实例化
    }

    // ==================== 单据状态 ====================

    /**
     * 单据状态标签
     */
    public static final String LABEL_KEY = "label";
    /**
     * 单据状态值
     */
    public static final String VALUE_KEY = "value";
    /**
     * 单据状态 - 草稿
     */
    public static final String BILL_STATUS_DRAFT = "0";

    /**
     * 单据状态 - 提交待审
     */
    public static final String BILL_STATUS_SUBMITTED = "1";

    /**
     * 单据状态 - 审核中
     */
    public static final String BILL_STATUS_AUDITING = "2";

    /**
     * 单据状态 - 审核通过
     */
    public static final String BILL_STATUS_APPROVED = "3";

    /**
     * 单据状态 - 审核完成/结束
     */
    public static final String BILL_STATUS_COMPLETED = "4";

    /**
     * 单据状态 - 审核拒绝
     */
    public static final String BILL_STATUS_REJECTED = "5";

    /**
     * 单据状态 - 审核撤回
     */
    public static final String BILL_STATUS_WITHDRAWN = "6";


    // ==================== 特殊节点标识 ====================
    /**
     * 初始状态 - 单据已保存但未提交
     * 当前审核节点为初始值，等待用户提交进入审核流程
     */
    public static final int CURRENT_CHECK_NODE = 0;
    /**
     * 开始节点标识
     * 在提交时作为当前审核节点，表示单据已进入审核流程
     * 在保存时作为下一审核节点，表示下一步将进入审核流程
     */
    public static final int START_CHECK_NODE = -9;
    /**
     * 结束节点标识
     * 审核完成状态 - 单据已完成所有审核流程
     * 单据终审时 下一审核节点为完成状态，表示审核流程已结束
     */
    public static final int END_CHECK_NODE = -1;

    /**
     * 最终节点标识（用于特殊处理） - 审核流程的终点
     * 当前节点为最终节点，表示已无后续审核步骤 审核结束
     */
    public static final int FINAL_CHECK_NODE_FLAG = 999;

    // ==================== 加审相关 ====================

    /**
     * 节点是否完结 - 是
     */
    public static final String IS_AUDIT_YES = "1";

    /**
     * 节点是否完结 - 否
     */
    public static final String IS_AUDIT_NO = "0";

    // ==================== 审核操作类型 ====================

    /**
     * 审核操作 - 通过
     */
    public static final String AUDIT_ACTION_PASS = "审核通过";

    /**
     * 审核操作 - 拒绝
     */
    public static final String AUDIT_ACTION_REJECT = "审核拒绝";

    /**
     * 审核操作 - 撤回
     */
    public static final String AUDIT_ACTION_WITHDRAW = "审核撤回";

    /**
     * 审核操作 - 转交
     */
    public static final String AUDIT_ACTION_TRANSFER = "审核转交";

    // ==================== 审核结果分值 ====================

    /**
     * 审核通过分值
     */
    public static final java.math.BigDecimal AUDIT_SCORE_PASS = java.math.BigDecimal.valueOf(5.0);

    /**
     * 审核拒绝分值
     */
    public static final java.math.BigDecimal AUDIT_SCORE_REJECT = java.math.BigDecimal.valueOf(0.0);

    /**
     * 审核部分通过分值
     */
    public static final java.math.BigDecimal AUDIT_SCORE_PARTIAL = java.math.BigDecimal.valueOf(3.0);

    // ==================== 工作流相关 ====================

    /**
     * 工作流任务状态 - 待处理
     */
    public static final String WORKFLOW_TASK_PENDING = "0";

    /**
     * 工作流任务状态 - 处理中
     */
    public static final String WORKFLOW_TASK_PROCESSING = "1";

    /**
     * 工作流任务状态 - 已完成
     */
    public static final String WORKFLOW_TASK_COMPLETED = "2";

    /**
     * 工作流任务状态 - 已关闭
     */
    public static final String WORKFLOW_TASK_CLOSED = "3";

    // ==================== 业务类型 ====================

    /**
     * 采购业务类型
     */
    public static final String BUSINESS_TYPE_PROCUREMENT = "PROCUREMENT";

    /**
     * 项目业务类型
     */
    public static final String BUSINESS_TYPE_PROJECT = "PROJECT";

    /**
     * 合同业务类型
     */
    public static final String BUSINESS_TYPE_CONTRACT = "CONTRACT";

    // ==================== 工具方法 ====================

    /**
     * 判断是否是最终状态（不可再流转）
     */
    public static boolean isFinalStatus(String status) {
        return BILL_STATUS_COMPLETED.equals(status) ||
                BILL_STATUS_REJECTED.equals(status) ||
                BILL_STATUS_WITHDRAWN.equals(status);
    }

    /**
     * 判断审核是否通过
     */
    public static boolean isApproved(String status) {
        return BILL_STATUS_APPROVED.equals(status) ||
                BILL_STATUS_COMPLETED.equals(status);
    }

    /**
     * 判断是否是结束节点
     */
    public static boolean isEndNode(int nextNode) {
        return nextNode == END_CHECK_NODE;
    }

    /**
     * 根据下一节点获取单据状态
     */
    public static String getBillStateByNextNode(int nextNode) {
        return isEndNode(nextNode) ? BILL_STATUS_COMPLETED : BILL_STATUS_APPROVED;
    }

    /**
     * 获取审核状态描述
     */
    public static String getStatusDescription(String status) {
        switch (status) {
            case BILL_STATUS_DRAFT:
                return "草稿";
            case BILL_STATUS_SUBMITTED:
                return "已提交";
            case BILL_STATUS_AUDITING:
                return "审核中";
            case BILL_STATUS_APPROVED:
                return "审核通过";
            case BILL_STATUS_COMPLETED:
                return "审核完成";
            case BILL_STATUS_REJECTED:
                return "审核拒绝";
            case BILL_STATUS_WITHDRAWN:
                return "已撤回";
            default:
                return "未知状态";
        }
    }
}
