package com.gg.grp.argument.controller;
import com.gg.grp.argument.dto.LzglXmZjyjDTO;
import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.mapStruct.LzglXmZjyjDVMapStruct;
import com.gg.grp.argument.mapStruct.LzglXmxxDVMapStruct;
import com.gg.grp.argument.model.LzglXmZjyjEntity;
import com.gg.grp.argument.param.LzglBillParam;
import com.gg.grp.argument.param.LzglXmZjyjParam;
import com.gg.grp.argument.service.LzglXmZjyjEntityService;
import com.gg.grp.argument.service.LzglXmxxEntityService;
import com.gg.grp.argument.vo.LzglXmZjyjVO;
import com.gg.grp.argument.vo.LzglXmxxVO;
import com.gg.grp.base.common.consts.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
* 论证项目专家意见管理
*
* @author WangPeng
*/
@RestController
@RequestMapping("/lzgl/zjyj")
@RequiredArgsConstructor
public class LzglXmZjyjEntityController {

    
    private final LzglXmZjyjEntityService lzglXmZjyjEntityService;
    private final LzglXmZjyjDVMapStruct mapStruct;
    private final LzglXmxxEntityService lzglXmxxEntityService;
    private final LzglXmxxDVMapStruct xmxxMapStruct;


    /**
     * 保存专家意见
     * @param param
     * @return
     */
    @RequestMapping(value = "save",method = {RequestMethod.POST})
    public Result<LzglXmZjyjParam> save(@RequestBody LzglXmZjyjParam param) {
        LzglXmxxVO xmxx = param.getXmxx();
        List<LzglXmZjyjVO> zjyjList = param.getZjyjList();
        zjyjList.forEach(zjyj -> {
            zjyj.setDjbh(xmxx.getDjbh());
            zjyj.setXmbh(xmxx.getXmbh());
            zjyj.setXmmc(xmxx.getXmmc());
            zjyj.setDjlx(Long.valueOf(xmxx.getDjlx()));
            zjyj.setLzfs(xmxx.getLzfs());
        });
        List<LzglXmZjyjDTO> dto = mapStruct.toDTO(param.getZjyjList());
        List<LzglXmZjyjDTO> lzglXmZjyjDTOS = lzglXmZjyjEntityService.saveList(dto, xmxx.getDjbh(), xmxx.getXmbh());
        List<LzglXmZjyjVO> lzglXmZjyjVO = mapStruct.toVO(lzglXmZjyjDTOS);
        param.setZjyjList(lzglXmZjyjVO);
        param.setXmbh(param.getXmbh());
        param.setDjbh(xmxx.getDjbh());
        return Result.success(param);
    }

    /**
     * 修改专家意见
     * @param param
     * @return
     */
    @RequestMapping(value = "update",method = {RequestMethod.POST})
    public Result<LzglXmZjyjParam> update(@RequestBody LzglXmZjyjParam param) {
        LzglXmxxVO xmxx = param.getXmxx();
        List<LzglXmZjyjVO> zjyjList = param.getZjyjList();
        zjyjList.forEach(zjyj -> {
            zjyj.setDjbh(xmxx.getDjbh());
            zjyj.setXmbh(xmxx.getXmbh());
            zjyj.setXmmc(xmxx.getXmmc());
            zjyj.setDjlx(Long.valueOf(xmxx.getDjlx()));
        });
        List<LzglXmZjyjDTO> dto = mapStruct.toDTO(param.getZjyjList());
        List<LzglXmZjyjDTO> lzglXmZjyjDTOS = lzglXmZjyjEntityService.updateList(dto, xmxx.getDjbh(), xmxx.getXmbh());
        List<LzglXmZjyjVO> lzglXmZjyjVO = mapStruct.toVO(lzglXmZjyjDTOS);
        param.setZjyjList(lzglXmZjyjVO);
        return Result.success(param);
    }

    /**
     * 根据项目编号查询专家意见
     * @param param
     * @return
     */
    @RequestMapping(value = "findByDjbh",method = {RequestMethod.POST})
    public Result<LzglXmZjyjParam> findByDjbh(@RequestBody LzglXmZjyjParam param) {

        List<LzglXmZjyjDTO> lzglXmZjyjDTOS = lzglXmZjyjEntityService.findByDjbh(param.getDjbh(), param.getXmbh());
        List<LzglXmZjyjVO> lzglXmZjyjVO = mapStruct.toVO(lzglXmZjyjDTOS);

        LzglXmxxDTO xmxxDTOS = lzglXmxxEntityService.findByXmbh(param.getDjbh(), param.getXmbh());
        LzglXmxxVO vo = xmxxMapStruct.toVO(xmxxDTOS);

        param.setZjyjList(lzglXmZjyjVO);
        param.setXmxx(vo);

        return Result.success(param);
    }

    /**
     * 删除专家意见
     * @param param
     * @return
     */
    @RequestMapping(value = "del",method = {RequestMethod.POST})
    public Result<String> del(@RequestBody LzglXmZjyjParam param) {
        lzglXmZjyjEntityService.del(param.getDjbh(), param.getXmbh());
        return Result.success("删除成功");
    }
}
