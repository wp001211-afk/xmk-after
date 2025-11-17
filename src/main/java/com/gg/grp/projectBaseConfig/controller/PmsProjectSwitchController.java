package com.gg.grp.projectBaseConfig.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.projectBaseConfig.model.dto.PmsProjectSwitchDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsProjectSwitch;
import com.gg.grp.projectBaseConfig.model.vo.PmsProjectSwitchVO;
import com.gg.grp.projectBaseConfig.service.IPmsProjectSwitchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 项目库开关配置Controller
 *
 * @author shan
 * @date 2025-11-11
 */
@Tag(name = "项目库开关配置管理")
@RestController
@RequestMapping("/projectBaseConfig/switch")
public class PmsProjectSwitchController {

    @Autowired
    private IPmsProjectSwitchService pmsProjectSwitchService;

    /**
     * 分页查询项目库开关配置列表
     */
    @Operation(summary = "分页查询项目库开关配置列表")
    @PostMapping("/page")
    public Result<IPage<PmsProjectSwitchVO>> page(@RequestBody PmsProjectSwitchDTO dto) {
        IPage<PmsProjectSwitchVO> page = pmsProjectSwitchService.selectPmsProjectSwitchPage(dto);
        return Result.success(page);
    }

    /**
     * 获取项目库开关配置详细信息
     */
    @Operation(summary = "获取项目库开关配置详情")
    @GetMapping("/{projectSwitchId}")
    public Result<PmsProjectSwitchVO> getInfo(
            @Parameter(description = "项目库开关配置ID") @PathVariable("projectSwitchId") Long projectSwitchId) {
        PmsProjectSwitchVO vo = pmsProjectSwitchService.selectPmsProjectSwitchById(projectSwitchId);
        if (vo == null) {
            return Result.error("项目库开关配置不存在");
        }
        return Result.success(vo);
    }

    /**
     * 新增项目库开关配置
     */
    @Operation(summary = "新增项目库开关配置")
    @PostMapping
    public Result<String> add(@Validated @RequestBody PmsProjectSwitchDTO requestDTO) {
        // DTO转Entity
        PmsProjectSwitch entity = new PmsProjectSwitch();
        BeanUtils.copyProperties(requestDTO, entity);

        boolean result = pmsProjectSwitchService.insertPmsProjectSwitch(entity);
        if (result) {
            return Result.success("新增成功");
        }
        return Result.error("新增失败");
    }

    /**
     * 修改项目库开关配置
     */
    @Operation(summary = "修改项目库开关配置")
    @PostMapping("/edit")
    public Result<String> edit(@Validated @RequestBody PmsProjectSwitchDTO requestDTO) {
        if (requestDTO.getProjectSwitchId() == null) {
            return Result.error("ID不能为空");
        }

        // DTO转Entity
        PmsProjectSwitch entity = new PmsProjectSwitch();
        BeanUtils.copyProperties(requestDTO, entity);

        boolean result = pmsProjectSwitchService.updatePmsProjectSwitch(entity);
        if (result) {
            return Result.success("修改成功");
        }
        return Result.error("修改失败");
    }

    /**
     * 删除项目库开关配置
     */
    @Operation(summary = "批量删除项目库开关配置")
    @PostMapping("/delete")
    public Result<String> remove(@RequestBody Long[] ids) {
        if (ids == null || ids.length == 0) {
            return Result.error("请选择要删除的数据");
        }
        boolean result = pmsProjectSwitchService.deletePmsProjectSwitchByIds(ids);
        if (result) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 删除单个项目库开关配置
     */
    @Operation(summary = "删除单个项目库开关配置")
    @PostMapping("/delete/{id}")
    public Result<String> removeOne(
            @Parameter(description = "项目库开关配置ID") @PathVariable Long id) {
        boolean result = pmsProjectSwitchService.deletePmsProjectSwitchById(id);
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
            @Parameter(description = "项目库开关配置ID") @PathVariable Long id,
            @Parameter(description = "操作状态（开启/关闭）") @RequestParam String operation) {
        PmsProjectSwitch entity = new PmsProjectSwitch();
        entity.setProjectSwitchId(id);
        entity.setOperation(operation);
        boolean result = pmsProjectSwitchService.updatePmsProjectSwitch(entity);
        if (result) {
            return Result.success("状态切换成功");
        }
        return Result.error("状态切换失败");
    }
}
