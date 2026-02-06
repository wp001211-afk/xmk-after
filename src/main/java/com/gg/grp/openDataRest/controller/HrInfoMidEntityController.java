package com.gg.grp.openDataRest.controller;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.openDataRest.model.HrInfoMidEntity;
import com.gg.grp.openDataRest.service.HrInfoMidEntityService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.apache.http.HttpException;
import org.springframework.web.bind.annotation.*;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.Map;

/**
* 人事信息中间表 - 用于存储从接口同步的人事数据(JSXMK.HR_INFO_MID)表控制层
*
* @author xxxxx
*/
@RestController
@RequestMapping("/hrInfo")
@RequiredArgsConstructor
public class HrInfoMidEntityController {

    private final HrInfoMidEntityService hrInfoMidEntityService;

    @Operation(summary = "增量更新人事信息接口数据", method = "POST")
    @RequestMapping(value = "/incrementalUpdateHrInfo")
    public Result<Object> incrementalUpdateHrInfo(@RequestParam Map<String, String> params) throws HttpException {
        int count = hrInfoMidEntityService.incrementalUpdate(params);
        return Result.success("增量更新完成", count);
    }

    @Operation(summary = "全量更新人事信息接口数据", method = "POST")
    @RequestMapping(value = "/fullUpdateHrInfo")
    public Result<Object> fullUpdateHrInfo(@RequestParam Map<String, String> params) throws HttpException {
        int count = hrInfoMidEntityService.fullUpdate(params);
        return Result.success("全量更新完成", count);
    }

}
