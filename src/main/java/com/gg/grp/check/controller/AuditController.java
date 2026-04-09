package com.gg.grp.check.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.CheckBillType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.tool.FieldValidator;
import com.gg.grp.check.param.AuditParam;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.AuditService;
import com.gg.grp.check.service.CheckBillFactory;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.dingTalk.util.AuditComponent;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

/**
 * @author: WangPeng
 * @createTime: 2025/11/14 17:14
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping(value = "/audit")
@RequiredArgsConstructor
@Tag(name = "审核接口管理", description = "审核相关管理接口")
public class AuditController {
    @Autowired
    private AuditService auditService;
    @Autowired
    private CheckBillFactory checkBillFactory;
    //跳转的基础地址
    @Value("${open-api.skip-base-Url}")
    private static String BASE_URL;

    //待审核跳转地址
    @Value("${open-api.DSH_URL}")
    private  static String DSH_URL ;

    //已审核跳转地址
    @Value("${open-api.YSH_URL}")
    private  static String YSH_URL ;

    //我的申请跳转地址
    @Value("${open-api.MA_URL}")
    private  static String MA_URL ;

    //我的代办（待提交）跳转地址
    @Value("${open-api.DB_URL}")
    private  static String DB_URL ;
    /**
     * 提交
     * @param djbs 单据标识
     * @param param 参数
     * @return 返回单据详细信息实体
     */
    @PostMapping("/{djbs}/commit")
    public Result<Object> commit(@PathVariable("djbs") String djbs, @RequestBody AuditParam param) {
        param.validateParam();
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
     * 拒绝
     * @param djbs 单据标识
     * @param param 参数
     * @return 单据详细信息实体
     */
    @PostMapping("/{djbs}/refused")
    public Result<Object> refused(@PathVariable("djbs") String djbs, @RequestBody AuditParam param) {
        param.validateParam();
        DocumentStatus status = DocumentStatus.findByModeCode(djbs);
        BillnoType types = BillnoType.findByModeCode(djbs);
        Object object = auditService.refused(param, status, types);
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
     *  加签
     */
    @PostMapping("/{djbs}/addSign")
    public Result<Object> addSign(@PathVariable("djbs") String djbs, @RequestBody AuditParam param) {
        param.validateParam();
        DocumentStatus status = DocumentStatus.findByModeCode(djbs);
        BillnoType types = BillnoType.findByModeCode(djbs);
        Object object = auditService.addSign(param, types, status);
        return Result.success(object);
    }

    /**
     *  知会
     */
    @PostMapping("/{djbs}/notice")
    public Result<Object> notice(@PathVariable("djbs") String djbs, @RequestBody AuditParam param) {
        param.validateParam();
        DocumentStatus status = DocumentStatus.findByModeCode(djbs);
        BillnoType types = BillnoType.findByModeCode(djbs);
        Object object = auditService.notice(param, types, status);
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

    /**
     * 销审
     * @param djbs 单据标识
     * @param param 免审核参数
     * @return 单据详细信息实体
     */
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
    /**
     * 单据审核查询
     */
    @PostMapping(value = "queryCheckBill")
    public Result<Object> queryCheckBill(@RequestBody QueryCheckParam param) {
        long total;

        if (param.getBillType() != null) {
            param.setDjlx(param.getBillType().getCode());
            CheckBillMet billMet = checkBillFactory.createBill(param.getBillType());
            List<CheckBillVO> customs = billMet.queryCheckBill(param);
            total = !customs.isEmpty() ? customs.get(0).getTotal() : 0;
            PageInfo<CheckBillVO> pageInfo = new PageInfo<>(customs);
            pageInfo.setTotal(total);
            return Result.success(pageInfo);
        }

        long rn = 0L;
        total = 0L;
        List<CheckBillVO> result = new LinkedList<>();
        for (CheckBillType billType : CheckBillType.values()) {
            CheckBillMet billMet = checkBillFactory.createBill(billType);
            param.setDjlx(billType.getCode());
            List<CheckBillVO> customs = billMet.queryCheckBill(param, rn, (long) result.size());
            if (!customs.isEmpty()) {
                rn += customs.get(0).getTotal();
                total += customs.get(0).getTotal();
            } else {
                long num = Optional.ofNullable(billMet.findCheckBillTotal(param)).orElse(0L);
                rn += num;
                total += num;
            }

            result.addAll(customs);

        }
        // 添加排序逻辑
        result.sort((a, b) -> b.getFqsj().compareTo(a.getFqsj()));
        // 为每个对象设置 URL
        for (CheckBillVO item : result) {
            item.setUrl(BASE_URL + DSH_URL + item.getBillNo());
        }
        PageInfo<CheckBillVO> pageInfo = new PageInfo<>(result);
        pageInfo.setTotal(total);
        return Result.success(pageInfo);
    }
    /**
     * 单据审核日志查询
     */
    @PostMapping(value = "queryCheckedBill")
    public Result<Object> queryCheckedBill(@RequestBody QueryCheckParam param) {
        long total;

        if (param.getBillType() != null) {
            CheckBillMet billMet = checkBillFactory.createBill(param.getBillType());
            param.setDjlx(param.getBillType().getCode());
            List<CheckBillVO> customs = billMet.queryCheckedBill(param);
            total = !customs.isEmpty() ? customs.get(0).getTotal()  : 0;
            PageInfo<CheckBillVO> pageInfo = new PageInfo<>(customs);
            pageInfo.setTotal(total);
            return Result.success(pageInfo);
        }

        long rn = 0L;
        total = 0L;
        List<CheckBillVO> result = new LinkedList<>();
        for (CheckBillType billType : CheckBillType.values()) {
            CheckBillMet billMet = checkBillFactory.createBill(billType);
            param.setDjlx(billType.getCode());
//            if (billMet!=null){
                List<CheckBillVO> customs = billMet.queryCheckedBill(param, rn, (long) result.size());
                if (!customs.isEmpty()) {
                    rn += customs.get(0).getTotal();
                    total += customs.get(0).getTotal();
                } else {
                    long num = Optional.ofNullable(billMet.findLogTotal(param)).orElse(0L);
                    rn += num;
                    total += num;
                }
                result.addAll(customs);
//            }else {
//                rn += 0;
//                total += 0;
//            }
        }
        // 添加排序逻辑
        result.sort((a, b) -> b.getFqsj().compareTo(a.getFqsj()));
        // 为每个对象设置 URL
        for (CheckBillVO item : result) {
            item.setUrl(BASE_URL + YSH_URL + item.getBillNo());
        }
        PageInfo<CheckBillVO> pageInfo = new PageInfo<>(result);
        pageInfo.setTotal(total);
        return Result.success(pageInfo);
    }

    /**
     * 查询我的申请列表
     */
    @PostMapping(value = "queryMyApplications")
    public Result<Object> queryMyApplications(@RequestBody QueryCheckParam param) {
        long total;

        if (param.getBillType() != null) {
            param.setDjlx(param.getBillType().getCode());
            CheckBillMet billMet = checkBillFactory.createBill(param.getBillType());
            List<CheckBillVO> customs = billMet.queryMyApplications(param);
            total = !customs.isEmpty() ? customs.get(0).getTotal()  : 0;
            PageInfo<CheckBillVO> pageInfo = new PageInfo<>(customs);
            pageInfo.setTotal(total);
            return Result.success(pageInfo);
        }

        long rn = 0L;
        total = 0L;
        List<CheckBillVO> result = new LinkedList<>();
        for (CheckBillType billType : CheckBillType.values()) {
            CheckBillMet billMet = checkBillFactory.createBill(billType);
            param.setDjlx(billType.getCode());
            List<CheckBillVO> customs = billMet.queryMyApplications(param, rn, (long) result.size());

            if (!customs.isEmpty()) {
                rn += customs.get(0).getTotal();
                total += customs.get(0).getTotal();
            } else {
                long num = Optional.ofNullable(billMet.findMyApplicationsTotal(param)).orElse(0L);
                rn += num;
                total += num;
            }

            result.addAll(customs);

        }
        // 添加排序逻辑
        result.sort((a, b) -> b.getSbsj().compareTo(a.getSbsj()));
        // 为每个对象设置 URL
        for (CheckBillVO item : result) {
            item.setUrl(BASE_URL + MA_URL + item.getBillNo());
        }
        PageInfo<CheckBillVO> pageInfo = new PageInfo<>(result);
        pageInfo.setTotal(total);
        return Result.success(pageInfo);
    }


    /**
     * 查询我的代办列表
     */
    @PostMapping(value = "queryMyPendingTasks")
    public Result<Object> queryMyPendingTasks(@RequestBody QueryCheckParam param) {
        long total;
        if (param.getBillType() != null) {
            param.setDjlx(param.getBillType().getCode());
            CheckBillMet billMet = checkBillFactory.createBill(param.getBillType());
            List<CheckBillVO> customs = billMet.queryMyPendingTasks(param);
            total = !customs.isEmpty() ? customs.get(0).getTotal() : 0;
            PageInfo<CheckBillVO> pageInfo = new PageInfo<>(customs);
            pageInfo.setTotal(total);
            return Result.success(pageInfo);
        }

        long rn = 0L;
        total = 0L;
        List<CheckBillVO> result = new LinkedList<>();
        for (CheckBillType billType : CheckBillType.values()) {
            CheckBillMet billMet = checkBillFactory.createBill(billType);
            param.setDjlx(billType.getCode());
            List<CheckBillVO> customs = billMet.queryMyPendingTasks(param, rn, (long) result.size());

            if (!customs.isEmpty()) {
                rn += customs.get(0).getTotal();
                total += customs.get(0).getTotal();
            } else {
                long num = Optional.ofNullable(billMet.findMyPendingTasksTotal(param)).orElse(0L);
                rn += num;
                total += num;
            }

            result.addAll(customs);

        }
        // 添加排序逻辑
        result.sort((a, b) -> b.getSbsj().compareTo(a.getSbsj()));
        // 为每个对象设置 URL
        for (CheckBillVO item : result) {
            item.setUrl(BASE_URL + DB_URL + item.getBillNo());
        }
        PageInfo<CheckBillVO> pageInfo = new PageInfo<>(result);
        pageInfo.setTotal(total);
        return Result.success(pageInfo);
    }


    /**
     * 查询回收库列表
     */
    @PostMapping(value = "queryRecyclingLibrary")
    public Result<Object> queryRecyclingLibrary(@RequestBody QueryCheckParam param) {
        long total;
        //设置状态为退回状态 回收库查询退回阶段的单子
        param.setStatus(BillCheckStatusEnum.RETURN.getStatus());
        if (param.getBillType() != null) {
            param.setDjlx(param.getBillType().getCode());
            CheckBillMet billMet = checkBillFactory.createBill(param.getBillType());
            List<CheckBillVO> customs = billMet.queryMyApplications(param);
            total = !customs.isEmpty() ? customs.size() : 0;
            PageInfo<CheckBillVO> pageInfo = new PageInfo<>(customs);
            pageInfo.setTotal(total);
            return Result.success(pageInfo);
        }

        long rn = 0L;
        total = 0L;
        List<CheckBillVO> result = new LinkedList<>();
        for (CheckBillType billType : CheckBillType.values()) {
            CheckBillMet billMet = checkBillFactory.createBill(billType);
            param.setDjlx(billType.getCode());
            List<CheckBillVO> customs = billMet.queryMyApplications(param, rn, (long) result.size());

            if (!customs.isEmpty()) {
                rn += customs.get(0).getTotal();
                total += customs.get(0).getTotal();
            } else {
                long num = Optional.ofNullable(billMet.findMyApplicationsTotal(param)).orElse(0L);
                rn += num;
                total += num;
            }

            result.addAll(customs);

        }
        // 添加排序逻辑
        result.sort((a, b) -> b.getSbsj().compareTo(a.getSbsj()));
        PageInfo<CheckBillVO> pageInfo = new PageInfo<>(result);
        pageInfo.setTotal(total);
        return Result.success(pageInfo);
    }
    private void validateParam (AuditParam param){
        FieldValidator.requireNonBlank(param.getBillNo(), "单据编号");
//        FieldValidator.requireNonNull(param.getBillId(), "单据ID");
//        FieldValidator.requireNonBlank(param.getOpinion(), "审核意见");
    }



}
