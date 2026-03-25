package com.gg.grp.openDataRest.controller;

import com.gg.grp.base.common.consts.LoginInfo;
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
import com.gg.grp.openDataRest.param.OpenApiAuditParam;
import com.gg.grp.openDataRest.param.OpenApiDetailedIndicatorParam;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * @author: WangPeng
 * @createTime: 2025/11/14 17:14
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping(value = "/open/audit")
@RequiredArgsConstructor
@Schema(description = "开放正方调用——审核接口管理")
@Tag(name = "开放正方调用——审核接口管理", description = "开放正方调用——审核相关管理接口")
public class OpenAuditController {


    @Autowired
    private CheckBillFactory checkBillFactory;

    @Value("${project.gsdm:}")
    private String gsdm;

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

    public static void main(String[] args) {
        System.out.println(UUID.randomUUID().toString());
        System.out.println(LocalDate.now().toString().substring(0, 4));
    }
    /**
     * 单据审核查询
     */
    @PostMapping(value = "queryCheckBill")
    public Result<Object> queryCheckBill(@RequestBody OpenApiAuditParam param) {
        Result<Object> tResult = validateDeptParams(param);
        if (tResult != null) {
            return tResult;
        }
        try {
            param.setCorpCode(gsdm);
            param.setAccountantYear(LocalDate.now().toString().substring(0, 4));
            //设置登录信息到ThreadLocal
            setLoginInfo(param);
            long total;

            if (param.getBillType() != null) {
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
        }finally {
            //清空 ThreadLocal
            LoginInfo.loginOut();
        }
    }
    /**
     * 单据审核日志查询
     */
    @PostMapping(value = "queryCheckedBill")
    public Result<Object> queryCheckedBill(@RequestBody OpenApiAuditParam param) {

        Result<Object> tResult = validateDeptParams(param);
        if (tResult != null) {
            return tResult;
        }
        try {
            param.setCorpCode(gsdm);
            param.setAccountantYear(LocalDate.now().toString().substring(0, 4));
            //设置登录信息到 ThreadLocal
            setLoginInfo(param);
            long total;

            if (param.getBillType() != null) {
                CheckBillMet billMet = checkBillFactory.createBill(param.getBillType());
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
        }finally {
            LoginInfo.loginOut();
        }
    }

    /**
     * 查询我的申请列表
     */
    @PostMapping(value = "queryMyApplications")
    public Result<Object> queryMyApplications(@RequestBody OpenApiAuditParam param) {
        Result<Object> tResult = validateDeptParams(param);
        if (tResult != null) {
            return tResult;
        }
        try {
            param.setCorpCode(gsdm);
            param.setAccountantYear(LocalDate.now().toString().substring(0, 4));
            //设置登录信息到ThreadLocal
            setLoginInfo(param);
            long total;

            if (param.getBillType() != null) {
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
        }finally {
            LoginInfo.loginOut();
        }

    }


    /**
     * 查询我的代办列表
     */
    @PostMapping(value = "queryMyPendingTasks")
    public Result<Object> queryMyPendingTasks(@RequestBody OpenApiAuditParam param) {
        Result<Object> tResult = validateDeptParams(param);
        if (tResult != null) {
            return tResult;
        }
        try {
            param.setCorpCode(gsdm);
            param.setAccountantYear(LocalDate.now().toString().substring(0, 4));
            //设置登录信息到ThreadLocal
            setLoginInfo(param);
            long total;
            if (param.getBillType() != null) {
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
        }finally {
            LoginInfo.loginOut();
        }

    }


    /**
     * 查询回收库列表
     */
    @PostMapping(value = "queryRecyclingLibrary")
    public Result<Object> queryRecyclingLibrary(@RequestBody OpenApiAuditParam param) {
        Result<Object> tResult = validateDeptParams(param);
        if (tResult != null) {
            return tResult;
        }
        try {
            param.setCorpCode(gsdm);
            param.setAccountantYear(LocalDate.now().toString().substring(0, 4));
            //设置登录信息到ThreadLocal
            setLoginInfo(param);
            long total;
            //设置状态为退回状态 回收库查询退回阶段的单子
            param.setStatus(BillCheckStatusEnum.RETURN.getStatus());
            if (param.getBillType() != null) {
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
            String baseUrl = "http://localhost:8090/login#/aspt/purchase/verify/remind?billNO=";
            for (CheckBillVO item : result) {
                item.setUrl(baseUrl + item.getBillNo());
            }
            PageInfo<CheckBillVO> pageInfo = new PageInfo<>(result);
            pageInfo.setTotal(total);
            return Result.success(pageInfo);
        }finally {
            LoginInfo.loginOut();
        }
    
    }
    /**
     * 设置登录信息到 ThreadLocal
     * 业务时间：与登录一致，自动取当前日期（yyyy-MM-dd）
     */
    private void setLoginInfo(OpenApiAuditParam param) {
        LoginInfo loginInfo = new LoginInfo();
        loginInfo.setCorpCode(param.getCorpCode());
        loginInfo.setAccountantYear(param.getAccountantYear());
        loginInfo.setEmployeeCode(param.getEmployeeCode());
        loginInfo.setDeptCode(param.getDeptCode());
        loginInfo.setEmployeeName(param.getEmployeeName());
        loginInfo.setDeptName(param.getDeptName());
        loginInfo.setBusiDate(LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE));
        LoginInfo.setLoginInfo(loginInfo);
    }

    /**
     * 校验个人与部门必填参数
     * 部门查询需传 employeeCode，用于查询该职员负责的部门列表
     */
    private Result<Object> validateDeptParams(OpenApiAuditParam param) {
        if (!StringUtils.hasText(param.getEmployeeCode())) {
            return Result.error("employeeCode(职员工号)不能为空！");
        }
        if (!StringUtils.hasText(param.getEmployeeName())) {
            return Result.error("employeeName(职员姓名)不能为空！");
        }
        if (!StringUtils.hasText(param.getDeptCode())) {
            return Result.error("deptCode(部门代码)不能为空！");
        }
        if (!StringUtils.hasText(param.getDeptName())) {
            return Result.error("deptName(部门名称)不能为空！");
        }
        return null;
    }

}
