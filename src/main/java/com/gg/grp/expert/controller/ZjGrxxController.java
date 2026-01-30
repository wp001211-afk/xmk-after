package com.gg.grp.expert.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.expert.dto.ZjGrxxDTO;
import com.gg.grp.expert.mapStruct.ZjGrxxDVMapStruct;
import com.gg.grp.expert.mapStruct.ZjGrxxEDMaoStruct;
import com.gg.grp.expert.param.ZjParam;
import com.gg.grp.expert.service.ZjGrxxEntityService;
import com.gg.grp.expert.vo.ZjGrxxVO;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/11 11:18
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping(value = "/zj/grxx")
public class ZjGrxxController {

    @Autowired
    private ZjGrxxEntityService zjGrxxEntityService;
    @Autowired
    private ZjGrxxDVMapStruct zjGrxxDVMapStruct;
    @RequestMapping(value = "save", method = RequestMethod.POST)
    public Result<String> save(@RequestBody ZjGrxxVO zjGrxxVO) {
        ZjGrxxDTO dto = zjGrxxDVMapStruct.toDTO(zjGrxxVO);
        boolean save = zjGrxxEntityService.save(dto);
        if (!save) {
            return Result.error("新增保存失败！");
        }else {
            return Result.success("新增保存成功。");
        }
    }
    @RequestMapping(value = "delete/{zjId}", method = RequestMethod.POST)
    public Result<String> delete(@PathVariable String zjId) {
        boolean delete = zjGrxxEntityService.delete(zjId);
        if (!delete) {
            return Result.error("删除成功！");
        }else {
            return Result.success("删除成功。");
        }
    }

    @RequestMapping(value = "update", method = RequestMethod.POST)
    public Result<String> update(@RequestBody ZjGrxxVO zjGrxxVO) {
        ZjGrxxDTO dto = zjGrxxDVMapStruct.toDTO(zjGrxxVO);
        boolean update = zjGrxxEntityService.update(dto);
        if (!update) {
            return Result.error("修改成功！");
        }else {
            return Result.success("修改成功。");
        }
    }
    @RequestMapping(value = "selectByZjId/{zjId}", method = RequestMethod.GET)
    public Result<ZjGrxxVO> selectByZjId(@PathVariable String zjId) {
        ZjGrxxDTO dto = zjGrxxEntityService.selectByZjId(zjId);
        if (dto != null){
            return Result.success(zjGrxxDVMapStruct.toVO(dto));
        }else {
            return Result.error("查询失败！");
        }
    }
    @PostMapping(value = "selectAll")
//    @PreAuthorize("hasAuthority('QUERY') or hasAuthority('ADMIN')")
    public Result<PageInfo> selectAll(@RequestBody ZjParam zjParam) {
        PageInfo pageInfo = zjGrxxEntityService.selectAll(zjParam);
        if (pageInfo.getList() != null){
            List<ZjGrxxVO> zjGrxxVOList = zjGrxxDVMapStruct.toVO(pageInfo.getList());
            pageInfo.setList(zjGrxxVOList);
            return Result.success(pageInfo);
        }else {
            return Result.error("查询失败！");
        }
    }

    @PostMapping(value = "randomSelectExperts")
    public Result randomSelectExperts(@RequestBody ZjParam zjParam) {
        List<ZjGrxxDTO> dtoList = zjGrxxEntityService.randomSelectExperts(zjParam);
        List<ZjGrxxVO> zjGrxxVOList = zjGrxxDVMapStruct.toVO(dtoList);
        return Result.success(zjGrxxVOList);
    }

}
