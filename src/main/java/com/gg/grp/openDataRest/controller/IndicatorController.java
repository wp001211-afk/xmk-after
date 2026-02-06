package com.gg.grp.openDataRest.controller;

import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.openDataRest.param.OpenApiDetailedIndicatorParam;
import com.gg.grp.openDataRest.service.IndicatorService;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

/**
 * @author: WangPeng
 * @createTime: 2026/02/06 14:59
 * @description: 指标查询接口
 * @version: v1.0
 */

@RestController
@RequestMapping("/openApi/indexQry")
@Schema(description = "指标查询接口")
//@CrossOrigin(origins = "*")
public class IndicatorController {

    @Autowired
    private IndicatorService indicatorService;

    @Value("${open-api.api-key}")
    private  String apiKey;

    /**
     * 个人指标查询接口
     * 代理调用财务内控系统的个人指标查询接口
     */
    @PostMapping("/getPersonalIndicatorList")
    public Result<Object> getPersonalIndicatorList(@RequestBody OpenApiDetailedIndicatorParam param) {
        setCommonParams( param);
        return indicatorService.getPersonalIndicatorList(param, apiKey);
    }

    /**
     * 个人指标明细查询接口
     * 代理调用财务内控系统的个人指标查询接口
     */
    @PostMapping("/getPersonalIndicatorDetailList")
    public Result<Object> getPersonalIndicatorDetailList(@RequestBody OpenApiDetailedIndicatorParam param) {
        setCommonParams( param);
        return indicatorService.getPersonalIndicatorDetailList(param, apiKey);
    }

    /**
     * 部门指标查询接口
     * 代理调用财务内控系统的个人指标查询接口
     */
    @PostMapping("/getDeptIndicatorList")
    public Result<Object> getDeptIndicatorList(@RequestBody OpenApiDetailedIndicatorParam param) {
        setCommonParams( param);
        return indicatorService.getDeptIndicatorList(param, apiKey);
    }

    /**
     * 指标使用明细查询接口
     * 代理调用财务内控系统的个人指标查询接口
     */
    @PostMapping("/getDeptIndicatorDetailList")
    public Result<Object> getDeptIndicatorDetailList(@RequestBody OpenApiDetailedIndicatorParam param) {
        setCommonParams( param);
        return indicatorService.getDeptIndicatorDetailList(param, apiKey);
    }

    /**
     * 设置通用参数
     * @param param 请求参数对象
     */
    private void setCommonParams(OpenApiDetailedIndicatorParam param) {
        param.setAccountantYear(LoginInfo.getCurrAccountantYear());
        param.setCorpCode(LoginInfo.getCurrCorpCode());
        param.setEmployeeCode(LoginInfo.getCurrEmployeeCode());
        param.setEmployeeName(LoginInfo.getCurrEmployeeName());
        param.setDeptCode(LoginInfo.getCurrDeptCode());
        param.setDeptName(LoginInfo.getCurrDeptName());
    }
}
