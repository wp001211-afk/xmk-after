package com.gg.grp.openDataRest.controller;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.openDataRest.model.HrInfoDeptEntity;
import com.gg.grp.openDataRest.service.HrInfoDeptEntityService;
import com.gg.grp.openDataRest.service.impl.HrInfoDeptEntityServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.apache.http.HttpException;
import org.springframework.web.bind.annotation.*;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.Map;

/**
* 人事信息部门（单位）基本数据(JSXMK.HR_INFO_DEPT)表控制层
*
* @author WangPeng
*/
@RestController
@RequestMapping("/deptInfo")
@RequiredArgsConstructor
public class HrInfoDeptEntityController {

    
    private final HrInfoDeptEntityService hrInfoDeptEntityService;


    @Operation(summary = "增量更新部门信息接口数据", method = "POST")
    @RequestMapping(value = "/incrementalUpdateHrInfoDept")
    public Result<Object> incrementalUpdateHrInfo(@RequestParam Map<String, String> params) throws HttpException {
        int count = hrInfoDeptEntityService.incrementalUpdate(params);
        return Result.success("增量更新完成", count);
    }

    @Operation(summary = "全量更新部门信息接口数据", method = "POST")
    @RequestMapping(value = "/fullUpdateHrInfoDept")
    public Result<Object> fullUpdateHrInfo(@RequestParam Map<String, String> params) throws HttpException {
        int count = hrInfoDeptEntityService.fullUpdate(params);
        return Result.success("全量更新完成", count);
    }



}
