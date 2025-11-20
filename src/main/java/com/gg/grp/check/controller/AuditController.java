package com.gg.grp.check.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.tool.FieldValidator;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.service.AuditService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * @author: WangPeng
 * @createTime: 2025/11/14 17:14
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping(value = "/api/audit")
@RequiredArgsConstructor
@Tag(name = "审核接口管理", description = "审核相关管理接口")
public class AuditController {
    @Autowired
    private AuditService auditService;

    /**
     * 审核
     * @param djbs 单据标识
     * @param param 参数
     * @return 返回单据详细信息实体
     */
    @PostMapping("/{djbs}/commit")
    public Result<Object> commit(@PathVariable("djbs") String djbs, @RequestBody AuditParam param) {
        validateParam(param);
        // 获取单据状态和单据类型
        DocumentStatus status = DocumentStatus.findByModeCode(djbs);
        BillnoType types = BillnoType.findByModeCode(djbs);
        Object object = auditService.commit(param, status, types);
        return Result.success(object);
    }


    /**
     * 收回
     * @param djbs 单据标识
     * @param param 参数
     * @return 单据详细信息实体
     */
    @PostMapping("/{djbs}/callback")
    public Result<Object> callback(@PathVariable("djbs") String djbs, @RequestBody AuditParam param) {
        param.validateParam();
        DocumentStatus status = DocumentStatus.findByModeCode(djbs);
        BillnoType types = BillnoType.findByModeCode(djbs);
        Object object = auditService.callback(param, status, types);
        return Result.success(object);
    }
    /**
     * 退回制编人
     * @param djbs 单据标识
     * @param param 参数
     * @return 单据详细信息实体
     */
    @PostMapping("/{djbs}/checkCallback")
    public Result<Object> checkCallback(@PathVariable("djbs") String djbs, @RequestBody AuditParam param) {
        param.validateParam();
        DocumentStatus status = DocumentStatus.findByModeCode(djbs);
        BillnoType types = BillnoType.findByModeCode(djbs);
        Object object = auditService.checkCallback(param, status, types);
        return Result.success(object);
    }

    /**
     * 审核
     * @param djbs 单据标识
     * @param param 参数
     * @return  单据详细信息实体
     */
    @PostMapping("/{djbs}/check")
    public Result<Object> check(@PathVariable("djbs") String djbs, @RequestBody AuditParam param) {
        param.validateParam();
        DocumentStatus status = DocumentStatus.findByModeCode(djbs);
        BillnoType types = BillnoType.findByModeCode(djbs);
        Object object = auditService.check(param, types, status);
        return Result.success(object);
    }

    /**
     * 跳过审核
     * @param djbs 单据标识
     * @param param 跳过审核参数
     * @return 单据详细信息实体
     */
    @PostMapping("/{djbs}/checkCallbackSkipAudit")
    public Result<Object> checkCallbackSkipAudit(@PathVariable("djbs") String djbs, @RequestBody AuditParam param) {
        param.validateParam();
        DocumentStatus status = DocumentStatus.findByModeCode(djbs);
        BillnoType types = BillnoType.findByModeCode(djbs);
        Object object = auditService.checkCallbackSkipAudit(param, types, status);
        return Result.success(object);
    }

    /**
     * 查询审核日志
     * @param djbs 单据标识
     * @param param 查询参数
     * @return 审核日志列表
     */
    @PostMapping("/{djbs}/queryCheckLog")
    public Result<Object> queryCheckLog(@PathVariable("djbs") String djbs, @RequestBody AuditParam param) {
        param.validateParam();
        DocumentStatus status = DocumentStatus.findByModeCode(djbs);
        BillnoType types = BillnoType.findByModeCode(djbs);
        Object object = auditService.queryCheckLog(param, types, status);
        return Result.success(object);
    }

    @PostMapping("/{djbs}/noAudit")
    public Result<Object> noAudit(@PathVariable("djbs") String djbs,@RequestBody AuditParam param) {
        param.validateParam();
        DocumentStatus status = DocumentStatus.findByModeCode(djbs);
        BillnoType types = BillnoType.findByModeCode(djbs);
        Object object = auditService.noAudit(param, types, status);
        return Result.success(object);
    }
//    /**
//     * 批量提交
//     * @param djbs 单据类型
//     * @param params 查询参数
//     * @return 批量提交结果
//     */
//    @PostMapping("/{djbs}/queryCheckLog")
//    public Result<Object> queryCheckLog(@PathVariable("djbs") String djbs, @RequestBody LogParams params) {
//        FieldValidator.requireNonNull( params.getPageNum(),"分页参数");
//        FieldValidator.requireNonNull( params.getPages(),"分页参数");
//        DocumentStatus status = DocumentStatus.findByModeCode(djbs);
//        BillnoType types = BillnoType.findByModeCode(djbs);
//        Object object = auditService.queryUserCheckLog(params, types, status);
//        return Result.success(object);
//    }

    private void validateParam (AuditParam param){
        FieldValidator.requireNonBlank(param.getBillNo(), "单据编号");
        FieldValidator.requireNonNull(param.getBillId(), "单据ID");
        FieldValidator.requireNonBlank(param.getOpinion(), "审核意见");
    }
}
