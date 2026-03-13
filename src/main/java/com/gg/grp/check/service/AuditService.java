package com.gg.grp.check.service;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.check.model.PubObjFlowTempEntity;
import com.gg.grp.check.interfacefile.ProjectUpdateAudit;
import com.gg.grp.check.param.AuditParam;

import java.util.List;
import java.util.Map;

/**
 * @author: WangPeng
 * @createTime: 2025/11/14 16:50
 * @description:
 * @version: v1.0
 */
public interface AuditService {
    /**
     * 提交审核
     * @param param 审核参数
     * @param status 单据状态
     * @param types 单据类型
     * @return 审核结果
     */
    Object commit(AuditParam param, DocumentStatus status, BillnoType types);

    /**
     * 代理提交
     * @param billType 单据类型
     * @param nild 节点ID
     * @param v 版本号
     * @param auditor 审核人
     * @param objectService 对象服务
     * @return 审核流程模板
     */
    Map<Integer, List<PubObjFlowTempEntity>> commitProxy(BillnoType billType, String nild, Double v, String auditor, ProjectUpdateAudit objectService,AuditParam param);

    /**
     * 收回
     * @param param 审核参数
     * @param status 单据状态
     * @param types 单据类型
     * @return 回调结果
     */
    Object callback(AuditParam param, DocumentStatus status, BillnoType types);

    /**
     * 退回制编人
     * @param param 审核参数
     * @param status 单据状态
     * @param types 单据类型
     * @return 检查结果
     */
    Object checkCallback(AuditParam param, DocumentStatus status, BillnoType types);

    /**
     * 拒绝
     * @param param 拒绝参数
     * @param status 单据状态
     * @param types 单据类型
     * @return 拒绝结果
     */
    Object refused(AuditParam param, DocumentStatus status, BillnoType types);

    /**
     * 审核
     * @param param 审核参数
     * @param types 单据类型
     * @param status 单据状态
     * @return 检查结果
     */
    Object check(AuditParam param, BillnoType types, DocumentStatus status);

    /**
     * 跳过审核的退回制编人
     * @param param 审核参数
     * @param types 单据类型
     * @param status 单据状态
     * @return 检查结果
     */
    Object checkCallbackSkipAudit(AuditParam param, BillnoType types, DocumentStatus status);

    /**
     * 查询审核日志
     * @param param 审核参数
     * @param types 单据类型
     * @param status 单据状态
     * @return 审核日志
     */
    JSONObject queryCheckLog(AuditParam param, BillnoType types, DocumentStatus status);

    /**
     * 销审
     * @param param 免审核参数
     * @param types 单据类型
     * @param status 单据状态
     * @return 审核结果
     */
    Object noAudit(AuditParam param,BillnoType types,DocumentStatus status);

    Object addSign(AuditParam param, BillnoType types, DocumentStatus status);

    /**
     * 知会
     * @param param 审核参数
     * @param types 单据类型
     * @param status 单据状态
     * @return 检查结果
     */
    Object notice(AuditParam param, BillnoType types, DocumentStatus status);

    /**
     * 审核知会
     * @param param 审核参数
     * @param types 单据类型
     * @param status 单据状态
     * @return 检查结果
     */
    Object checkNotice(AuditParam param, BillnoType types, DocumentStatus status);

    /**
     * 查询用户审核日志
     * @param params 日志参数
     * @param types 单据类型
     * @param status 单据状态
     * @return 分页的审核日志
     */
//    PageInfo<AuditLogVO> queryUserCheckLog(LogParams params, BillnoType types, DocumentStatus status);
}

