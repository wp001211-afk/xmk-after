package com.gg.grp.openDataRest.controller;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.openDataRest.model.HrInfoGrtxfsEntity;
import com.gg.grp.openDataRest.service.HrInfoGrtxfsEntityService;
import com.gg.grp.openDataRest.service.impl.HrInfoGrtxfsEntityServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import org.apache.http.HttpException;
import org.springframework.web.bind.annotation.*;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.Map;

/**
* 人事信息中间表——教职工个人通讯方式数据(JSXMK.HR_INFO_GRTXFS)表控制层
*
* @author xxxxx
*/
@RestController
@RequestMapping("/grtxfsInfo")
public class HrInfoGrtxfsEntityController {

    @Autowired
    private HrInfoGrtxfsEntityService hrInfoGrtxfsEntityService;

    @Operation(summary = "增量更新人事信息接口数据", method = "POST")
    @RequestMapping(value = "/incrementalUpdateHrInfoGrtxfs")
    public Result<Object> incrementalUpdateHrInfo(@RequestParam Map<String, String> params) throws HttpException {
        int count = hrInfoGrtxfsEntityService.incrementalUpdate(params);
        return Result.success("增量更新完成", count);
    }

    @Operation(summary = "全量更新人事信息接口数据", method = "POST")
    @RequestMapping(value = "/fullUpdateHrInfoGrtxfs")
    public Result<Object> fullUpdateHrInfo(@RequestParam Map<String, String> params) throws HttpException {
        int count = hrInfoGrtxfsEntityService.fullUpdate(params);
        return Result.success("全量更新完成", count);
    }

}
