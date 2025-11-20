package com.gg.grp.projectBaseConfig.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.projectBaseConfig.model.dto.PmsSpecialProjectTypeDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsSpecialProjectType;
import com.gg.grp.projectBaseConfig.model.vo.PmsSpecialProjectTypeVO;
import com.gg.grp.projectBaseConfig.service.IPmsSpecialProjectTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 专项类型配置Controller
 *
 * @author shan
 * @date 2025-11-12
 */
@Tag(name = "专项类型配置管理")
@RestController
@RequestMapping("/specialProjectType")
public class PmsSpecialProjectTypeController {

    @Autowired
    private IPmsSpecialProjectTypeService pmsSpecialProjectTypeService;

    /**
     * 分页查询专项类型配置列表
     */
    @Operation(summary = "分页查询专项类型配置列表")
    @PostMapping("/page")
    public Result<IPage<PmsSpecialProjectTypeVO>> page(@RequestBody PmsSpecialProjectTypeDTO dto) {
        IPage<PmsSpecialProjectTypeVO> page = pmsSpecialProjectTypeService.selectPmsSpecialProjectTypePage(dto);
        return Result.success(page);
    }

    /**
     * 获取专项类型配置详细信息
     */
    @Operation(summary = "获取专项类型配置详情")
    @GetMapping("/{specialProjectTypeId}")
    public Result<PmsSpecialProjectTypeVO> getInfo(
            @Parameter(description = "专项类型配置ID") @PathVariable("specialProjectTypeId") String specialProjectTypeId) {
        PmsSpecialProjectTypeVO vo = pmsSpecialProjectTypeService.selectPmsSpecialProjectTypeById(specialProjectTypeId);
        if (vo == null) {
            return Result.error("专项类型配置不存在");
        }
        return Result.success(vo);
    }

    /**
     * 新增专项类型配置
     */
    @Operation(summary = "新增专项类型配置")
    @PostMapping
    public Result<String> add(@Validated @RequestBody PmsSpecialProjectTypeDTO requestDTO) {
        // DTO转Entity
        PmsSpecialProjectType entity = new PmsSpecialProjectType();
        BeanUtils.copyProperties(requestDTO, entity);

        boolean result = pmsSpecialProjectTypeService.insertPmsSpecialProjectType(entity);
        if (result) {
            return Result.success("新增成功");
        }
        return Result.error("新增失败");
    }

    /**
     * 修改专项类型配置
     */
    @Operation(summary = "修改专项类型配置")
    @PostMapping("/edit")
    public Result<String> edit(@Validated @RequestBody PmsSpecialProjectTypeDTO requestDTO) {
        if (requestDTO.getSpecialProjectTypeId() == null) {
            return Result.error("ID不能为空");
        }

        // DTO转Entity
        PmsSpecialProjectType entity = new PmsSpecialProjectType();
        BeanUtils.copyProperties(requestDTO, entity);

        boolean result = pmsSpecialProjectTypeService.updatePmsSpecialProjectType(entity);
        if (result) {
            return Result.success("修改成功");
        }
        return Result.error("修改失败");
    }

    /**
     * 删除专项类型配置
     */
    @Operation(summary = "批量删除专项类型配置")
    @PostMapping("/delete")
    public Result<String> remove(@RequestBody String[] ids) {
        if (ids == null || ids.length == 0) {
            return Result.error("请选择要删除的数据");
        }
        boolean result = pmsSpecialProjectTypeService.deletePmsSpecialProjectTypeByIds(ids);
        if (result) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 删除单个专项类型配置
     */
    @Operation(summary = "删除单个专项类型配置")
    @PostMapping("/delete/{id}")
    public Result<String> removeOne(
            @Parameter(description = "专项类型配置ID") @PathVariable String id) {
        boolean result = pmsSpecialProjectTypeService.deletePmsSpecialProjectTypeById(id);
        if (result) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}

