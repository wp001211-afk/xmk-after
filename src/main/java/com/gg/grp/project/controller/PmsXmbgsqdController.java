package com.gg.grp.project.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.project.dto.PmsXmbgsqdDTO;
import com.gg.grp.project.mapStruct.XmbgsqdDVMapStruct;
import com.gg.grp.project.param.XmbgsqdBillParam;
import com.gg.grp.project.param.XmbgsqdQueryParams;
import com.gg.grp.project.service.PmsXmbgsqdEntityService;
import com.gg.grp.project.service.PmsXmbgxzEntityService;
import com.gg.grp.project.vo.PmsXmbgsqdVO;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 项目变更申请单管理
 * @author: shan
 * @createTime: 2025/12/17
 * @description: 项目变更申请单Controller
 * @version: v1.0
 */
@RestController
@RequestMapping("/xmbgsqd")
@Tag(name = "项目变更申请单管理", description = "项目变更申请单管理接口")
public class PmsXmbgsqdController {

    @Autowired
    private PmsXmbgsqdEntityService xmbgsqdEntityService;
    @Autowired
    private PmsXmbgxzEntityService xmbgxzEntityService;
    @Autowired
    private XmbgsqdDVMapStruct xmbgsqdDVMapStruct;

    /**
     * 保存项目变更申请单
     * @param param 项目变更申请单参数
     * @return 保存结果
     */
    @Operation(summary = "保存项目变更申请单")
    @RequestMapping(value = "/save", method = {RequestMethod.POST})
    public Result<XmbgsqdBillParam> saveOne(@RequestBody XmbgsqdBillParam param) {
        try {
            XmbgsqdBillParam resultParam = xmbgsqdEntityService.saveBill(param);
            return Result.success(resultParam);
        } catch (Exception e) {
            throw new GlobalException("保存失败: " + e.getMessage());
        }
    }

    /**
     * 修改项目变更申请单
     * @param param 项目变更申请单参数
     * @return 修改结果
     */
    @Operation(summary = "修改项目变更申请单")
    @RequestMapping(value = "/update", method = {RequestMethod.POST})
    public Result<XmbgsqdBillParam> updateOne(@RequestBody XmbgsqdBillParam param) {
        try {
            XmbgsqdBillParam resultParam = xmbgsqdEntityService.updateBill(param);
            return Result.success(resultParam);
        } catch (Exception e) {
            throw new GlobalException("修改失败: " + e.getMessage());
        }
    }

    /**
     * 根据单据编号查询项目变更申请单
     * @param djbh 单据编号
     * @return 项目变更申请单信息
     */
    @Operation(summary = "根据单据编号查询项目变更申请单")
    @RequestMapping(value = "/findByDjbh", method = {RequestMethod.POST})
    public Result<XmbgsqdBillParam> findByDjbh(String djbh) {
        try {
            XmbgsqdBillParam param = xmbgsqdEntityService.findBillByDjbh(djbh);
            return Result.success(param);
        } catch (Exception e) {
            throw new GlobalException("查询失败: " + e.getMessage());
        }
    }

    /**
     * 分页查询项目变更申请单列表
     * @param queryParams 查询参数
     * @return 分页结果
     */
    @Operation(summary = "分页查询项目变更申请单列表", description = "根据查询条件分页查询项目变更申请单列表")
    @RequestMapping(value = "/list", method = {RequestMethod.POST})
    public Result<PageInfo<PmsXmbgsqdVO>> queryList(@RequestBody XmbgsqdQueryParams queryParams) {
        try {
            PageInfo<PmsXmbgsqdDTO> pageInfo = xmbgsqdEntityService.queryList(queryParams);
            
            // 转换为VO
            PageInfo<PmsXmbgsqdVO> result = new PageInfo<>();
            result.setTotal(pageInfo.getTotal());
            result.setPageNum(pageInfo.getPageNum());
            result.setPageSize(pageInfo.getPageSize());
            result.setPages(pageInfo.getPages());
            result.setList(xmbgsqdDVMapStruct.toVO(pageInfo.getList()));
            
            return Result.success(result);
        } catch (Exception e) {
            throw new GlobalException("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据项目编号查询变更申请单集合
     * @param xmbh 项目编号
     * @return 变更申请单集合
     */
    @Operation(summary = "根据项目编号查询变更申请单集合", description = "根据项目编号查询该项目的所有变更申请单")
    @RequestMapping(value = "/findByXmbh", method = {RequestMethod.POST})
    public Result<List<PmsXmbgsqdVO>> findByXmbh(@RequestParam String xmbh) {
        try {
            List<PmsXmbgsqdDTO> dtoList = xmbgsqdEntityService.findByXmbh(xmbh);
            List<PmsXmbgsqdVO> voList = xmbgsqdDVMapStruct.toVO(dtoList);
            return Result.success(voList);
        } catch (Exception e) {
            throw new GlobalException("查询失败: " + e.getMessage());
        }
    }

    /**
     * 删除项目变更申请单
     * @param djbh 单据编号
     * @return 删除结果
     */
    @Operation(summary = "删除项目变更申请单")
    @RequestMapping(value = "/delete", method = {RequestMethod.POST})
    public Result<String> deleteOne(String djbh) {
        try {
            xmbgsqdEntityService.deleteByDjbh(djbh);
            xmbgxzEntityService.deleteByDjbh(djbh);
            return Result.success("删除成功");
        } catch (Exception e) {
            throw new GlobalException("系统异常，删除失败!");
        }
    }

}

