package com.gg.grp.projectBaseConfig.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.projectBaseConfig.model.dto.PmsYearlySpecialProjectDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsYearlySpecialProject;
import com.gg.grp.projectBaseConfig.model.vo.PmsYearlySpecialProjectVO;
import com.gg.grp.projectBaseConfig.service.IPmsYearlySpecialProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 年度专项信息Controller
 *
 * @author shan
 * @date 2025-11-12
 */
@Tag(name = "年度专项信息管理")
@RestController
@RequestMapping("/pmsYearlySpecialProject")
public class PmsYearlySpecialProjectController {

    @Autowired
    private IPmsYearlySpecialProjectService pmsYearlySpecialProjectService;

    /**
     * 分页查询年度专项信息列表
     */
    @Operation(summary = "分页查询年度专项信息列表")
    @PostMapping("/page")
    public Result<IPage<PmsYearlySpecialProjectVO>> page(@RequestBody PmsYearlySpecialProjectDTO dto) {
        IPage<PmsYearlySpecialProjectVO> page = pmsYearlySpecialProjectService.selectPmsYearlySpecialProjectPage(dto);
        return Result.success(page);
    }

    /**
     * 获取年度专项信息详细信息
     */
    @Operation(summary = "获取年度专项信息详情")
    @GetMapping("/{yearlySpecialProjectId}")
    public Result<PmsYearlySpecialProjectVO> getInfo(
            @Parameter(description = "年度专项信息ID") @PathVariable("yearlySpecialProjectId") Long yearlySpecialProjectId) {
        PmsYearlySpecialProjectVO vo = pmsYearlySpecialProjectService.selectPmsYearlySpecialProjectById(yearlySpecialProjectId);
        if (vo == null) {
            return Result.error("年度专项信息不存在");
        }
        return Result.success(vo);
    }

    /**
     * 新增年度专项信息
     */
    @Operation(summary = "新增年度专项信息")
    @PostMapping
    public Result<String> add(@Validated @RequestBody PmsYearlySpecialProjectDTO requestDTO) {
        // DTO转Entity
        PmsYearlySpecialProject entity = new PmsYearlySpecialProject();
        BeanUtils.copyProperties(requestDTO, entity);

        boolean result = pmsYearlySpecialProjectService.insertPmsYearlySpecialProject(entity);
        if (result) {
            return Result.success("新增成功");
        }
        return Result.error("新增失败");
    }

    /**
     * 修改年度专项信息
     */
    @Operation(summary = "修改年度专项信息")
    @PostMapping("/edit")
    public Result<String> edit(@Validated @RequestBody PmsYearlySpecialProjectDTO requestDTO) {
        if (requestDTO.getYearlySpecialProjectId() == null) {
            return Result.error("ID不能为空");
        }

        // DTO转Entity
        PmsYearlySpecialProject entity = new PmsYearlySpecialProject();
        BeanUtils.copyProperties(requestDTO, entity);

        boolean result = pmsYearlySpecialProjectService.updatePmsYearlySpecialProject(entity);
        if (result) {
            return Result.success("修改成功");
        }
        return Result.error("修改失败");
    }

    /**
     * 删除年度专项信息
     */
    @Operation(summary = "批量删除年度专项信息")
    @PostMapping("/delete")
    public Result<String> remove(@RequestBody Long[] ids) {
        if (ids == null || ids.length == 0) {
            return Result.error("请选择要删除的数据");
        }
        boolean result = pmsYearlySpecialProjectService.deletePmsYearlySpecialProjectByIds(ids);
        if (result) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 删除单个年度专项信息
     */
    @Operation(summary = "删除单个年度专项信息")
    @PostMapping("/delete/{id}")
    public Result<String> removeOne(
            @Parameter(description = "年度专项信息ID") @PathVariable Long id) {
        boolean result = pmsYearlySpecialProjectService.deletePmsYearlySpecialProjectById(id);
        if (result) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 切换操作状态（开启/关闭）
     */
    @Operation(summary = "切换操作状态")
    @PostMapping("/toggleStatus/{id}")
    public Result<String> toggleStatus(
            @Parameter(description = "年度专项信息ID") @PathVariable Long id,
            @Parameter(description = "操作状态（开启/关闭）") @RequestParam String operation) {
        PmsYearlySpecialProject entity = new PmsYearlySpecialProject();
        entity.setYearlySpecialProjectId(id);
        entity.setOperation(operation);
        boolean result = pmsYearlySpecialProjectService.updateOperation(entity);
        if (result) {
            return Result.success("状态切换成功");
        }
        return Result.error("状态切换失败");
    }
}

