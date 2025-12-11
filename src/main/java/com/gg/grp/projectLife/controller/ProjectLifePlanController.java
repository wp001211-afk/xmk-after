package com.gg.grp.projectLife.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.projectLife.model.vo.ProjectLifeNode;
import com.gg.grp.projectLife.model.vo.ProjectLifePlanVO;
import com.gg.grp.projectLife.service.IProjectLifePlanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 给每个项目阶段添加安排事情
 * 事件可以为这个阶段安排的的事情，也可以为已经做了的事情进行记录一下
 * @author cmr
 * @description 项目生命周期计划
 * @date 2025/12/09
 */
@RestController
@RequestMapping("/api/projectLife/plan")
@RequiredArgsConstructor
@Tag(name = "项目生命周期计划管理")
public class ProjectLifePlanController {

    private final IProjectLifePlanService projectLifePlanService;
    //针对项目计划的增删改查

    @Operation(summary = "保存项目生命周期计划")
    @PostMapping("/saveProPlan")
    public Result saveProPlan(@RequestBody ProjectLifePlanVO vo){
        projectLifePlanService.save(vo);
        return Result.success("添加成功");
    }

    @Operation(summary = "修改项目生命周期计划")
    @PostMapping("/updateProPlan")
    public Result updateProPlan(@RequestBody ProjectLifePlanVO vo){
        projectLifePlanService.update(vo);
        return Result.success("修改成功");
    }

    @Operation(summary = "删除项目生命周期计划")
    @PostMapping("/deleteProPlan")
    public Result updateProPlan(@RequestParam Long id){
        projectLifePlanService.removeById(id);
        return Result.success("删除成功");
    }
}
