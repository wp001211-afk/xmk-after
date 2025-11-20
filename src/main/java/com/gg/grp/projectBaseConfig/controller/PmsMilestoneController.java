package com.gg.grp.projectBaseConfig.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.projectBaseConfig.model.dto.PmsMilestoneDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsMilestone;
import com.gg.grp.projectBaseConfig.model.vo.PmsMilestoneVO;
import com.gg.grp.projectBaseConfig.service.IPmsMilestoneService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 里程碑信息Controller
 *
 * @author shan
 * @date 2025-11-18
 */
@Tag(name = "里程碑信息管理")
@RestController
@RequestMapping("/pmsMilestone")
public class PmsMilestoneController {

    @Autowired
    private IPmsMilestoneService pmsMilestoneService;

    /**
     * 分页查询里程碑信息列表
     */
    @Operation(summary = "分页查询里程碑信息列表")
    @PostMapping("/page")
    public Result<IPage<PmsMilestoneVO>> page(@RequestBody PmsMilestoneDTO dto) {
        IPage<PmsMilestoneVO> page = pmsMilestoneService.selectPmsMilestonePage(dto);
        return Result.success(page);
    }

    /**
     * 获取里程碑信息详情
     */
    @Operation(summary = "获取里程碑信息详情")
    @GetMapping("/{milestoneId}")
    public Result<PmsMilestoneVO> getInfo(
            @Parameter(description = "里程碑ID") @PathVariable("milestoneId") Long milestoneId) {
        PmsMilestoneVO vo = pmsMilestoneService.selectPmsMilestoneById(milestoneId);
        if (vo == null) {
            return Result.error("里程碑信息不存在");
        }
        return Result.success(vo);
    }

    /**
     * 新增里程碑信息
     */
    @Operation(summary = "新增里程碑信息")
    @PostMapping
    public Result<String> add(@Validated @RequestBody PmsMilestoneDTO requestDTO) {
        PmsMilestone entity = new PmsMilestone();
        BeanUtils.copyProperties(requestDTO, entity);
        boolean result = pmsMilestoneService.insertPmsMilestone(entity);
        return result ? Result.success("新增成功") : Result.error("新增失败");
    }

    /**
     * 修改里程碑信息
     */
    @Operation(summary = "修改里程碑信息")
    @PostMapping("/edit")
    public Result<String> edit(@Validated @RequestBody PmsMilestoneDTO requestDTO) {
        if (requestDTO.getMilestoneId() == null) {
            return Result.error("ID不能为空");
        }
        PmsMilestone entity = new PmsMilestone();
        BeanUtils.copyProperties(requestDTO, entity);
        boolean result = pmsMilestoneService.updatePmsMilestone(entity);
        return result ? Result.success("修改成功") : Result.error("修改失败");
    }

    /**
     * 批量删除里程碑信息
     */
    @Operation(summary = "批量删除里程碑信息")
    @PostMapping("/delete")
    public Result<String> remove(@RequestBody Long[] ids) {
        if (ids == null || ids.length == 0) {
            return Result.error("请选择要删除的数据");
        }
        boolean result = pmsMilestoneService.deletePmsMilestoneByIds(ids);
        return result ? Result.success("删除成功") : Result.error("删除失败");
    }

    /**
     * 删除单个里程碑信息
     */
    @Operation(summary = "删除单个里程碑信息")
    @PostMapping("/delete/{id}")
    public Result<String> removeOne(@Parameter(description = "里程碑ID") @PathVariable Long id) {
        boolean result = pmsMilestoneService.deletePmsMilestoneById(id);
        return result ? Result.success("删除成功") : Result.error("删除失败");
    }
}




