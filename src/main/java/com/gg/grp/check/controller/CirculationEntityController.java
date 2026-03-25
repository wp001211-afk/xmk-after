package com.gg.grp.check.controller;
import com.alibaba.fastjson.JSONObject;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.check.model.CirculationEntity;
import com.gg.grp.check.param.CirculationParams;
import com.gg.grp.check.service.CirculationEntityService;
import com.gg.grp.check.service.impl.CirculationEntityServiceImpl;
import com.gg.grp.check.vo.CirculationMsgVO;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.web.bind.annotation.*;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
* 知会信息记录管理
*
* @author WangPeng
*/
@RestController
@RequestMapping("/circulation")
@RequiredArgsConstructor
public class CirculationEntityController {

    
    private final CirculationEntityService circulationEntityService;


    /**
     * 保存传阅记录
     * @param params
     * @return
     */
    @RequestMapping(value = "saveCirculation", method = RequestMethod.POST)
    public Result<T> saveCirculation(@RequestBody CirculationParams params){
        circulationEntityService.saveCirculation(params);
        return Result.success("保存成功");
    }

    /**
     * 保存传阅记录-2
     * @param params
     * @return
     */
    @RequestMapping(value = "addCirculation", method = RequestMethod.POST)
    public Result<T> addCirculation(@RequestBody CirculationParams params){
        circulationEntityService.addCirculation(params);
        return Result.success("保存成功");
    }

    /**
     * 查询未读传阅消息总条数
     */

    @RequestMapping(value = "queryUnreadCirculatedMsg", method = RequestMethod.POST)
    public Result<Integer> queryUnreadCirculatedMsg( ){
        Integer total = circulationEntityService.queryUnreadCirculatedMsg();
        return Result.success(total);
    }

    /**
     * 查询传阅消息列表
     */
    @RequestMapping(value = "queryCirculatedMsg", method = RequestMethod.POST)
    public Result<PageInfo<CirculationMsgVO>> queryCirculatedMsg(@RequestBody CirculationParams params){
        PageInfo<CirculationMsgVO> pageInfo = circulationEntityService.queryCirculatedMsg(params);
        return Result.success(pageInfo);
    }

    /**
     * 修改传阅消息为已读
     */
    @RequestMapping(value = "updateCirculatedMsg", method = RequestMethod.POST)
    public Result<T> updateCirculatedMsg(String  circulationId) {
        Boolean flag = circulationEntityService.updateCirculatedMsg(circulationId);
        if (flag) {
            return Result.success("修改成功");
        } else {
            return Result.success("修改失败");
        }
    }

}
