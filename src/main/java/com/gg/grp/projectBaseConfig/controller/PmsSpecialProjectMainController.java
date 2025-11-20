package com.gg.grp.projectBaseConfig.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.projectBaseConfig.model.dto.PmsSpecialProjectMainDTO;
import com.gg.grp.projectBaseConfig.model.vo.PmsSpecialProjectMainVO;
import com.gg.grp.projectBaseConfig.service.IPmsSpecialProjectMainService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 专项维护Controller
 *
 * @author shan
 * @date 2025-11-12
 */
@Tag(name = "专项维护管理")
@RestController
@RequestMapping("/specialProjectMain")
public class PmsSpecialProjectMainController {

    @Autowired
    private IPmsSpecialProjectMainService pmsSpecialProjectMainService;

    /**
     * 分页查询专项维护列表
     */
    @Operation(summary = "分页查询专项维护列表")
    @PostMapping("/page")
    public Result<IPage<PmsSpecialProjectMainVO>> page(@RequestBody PmsSpecialProjectMainDTO dto) {
        IPage<PmsSpecialProjectMainVO> page = pmsSpecialProjectMainService.selectPmsSpecialProjectMainPage(dto);
        return Result.success(page);
    }

    /**
     * 获取专项维护详细信息
     */
    @Operation(summary = "获取专项维护详情")
    @GetMapping("/{specialProjectMainId}")
    public Result<PmsSpecialProjectMainVO> getInfo(
            @Parameter(description = "专项维护ID") @PathVariable("specialProjectMainId") String specialProjectMainId) {
        PmsSpecialProjectMainVO vo = pmsSpecialProjectMainService.selectPmsSpecialProjectMainById(specialProjectMainId);
        if (vo == null) {
            return Result.error("专项维护不存在");
        }
        return Result.success(vo);
    }

    /**
     * 新增专项维护
     */
    @Operation(summary = "新增专项维护")
    @PostMapping
    public Result<String> add(@Validated @RequestBody PmsSpecialProjectMainDTO requestDTO) {
        boolean result = pmsSpecialProjectMainService.insertPmsSpecialProjectMain(requestDTO);
        if (result) {
            return Result.success("新增成功");
        }
        return Result.error("新增失败");
    }

    /**
     * 修改专项维护
     */
    @Operation(summary = "修改专项维护")
    @PostMapping("/edit")
    public Result<String> edit(@Validated @RequestBody PmsSpecialProjectMainDTO requestDTO) {
        if (requestDTO.getSpecialProjectMainId() == null) {
            return Result.error("ID不能为空");
        }

        boolean result = pmsSpecialProjectMainService.updatePmsSpecialProjectMain(requestDTO);
        if (result) {
            return Result.success("修改成功");
        }
        return Result.error("修改失败");
    }

    /**
     * 删除专项维护
     */
    @Operation(summary = "批量删除专项维护")
    @PostMapping("/delete")
    public Result<String> remove(@RequestBody String[] ids) {
        if (ids == null || ids.length == 0) {
            return Result.error("请选择要删除的数据");
        }
        boolean result = pmsSpecialProjectMainService.deletePmsSpecialProjectMainByIds(ids);
        if (result) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 删除单个专项维护
     */
    @Operation(summary = "删除单个专项维护")
    @PostMapping("/delete/{id}")
    public Result<String> removeOne(
            @Parameter(description = "专项维护ID") @PathVariable String id) {
        boolean result = pmsSpecialProjectMainService.deletePmsSpecialProjectMainById(id);
        if (result) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}

