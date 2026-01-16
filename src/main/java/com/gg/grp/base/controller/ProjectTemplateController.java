package com.gg.grp.base.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.model.vo.ProjectTemplateVO;
import com.gg.grp.base.page.ProjectTemplateQuery;
import com.gg.grp.base.service.IProjectTemplateService;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Tag(name = "项目模板管理")
@RestController
@RequestMapping("/project/template")
@RequiredArgsConstructor
public class ProjectTemplateController {
    
    private final IProjectTemplateService projectTemplateService;

    @Operation(description = "新增项目模板")
    @PostMapping("/saveTem")
    public Result addProjectTemplate(@Valid @RequestBody ProjectTemplateVO projectTemplateVO) {
        ProjectTemplateVO vo = projectTemplateService.addProjectTemplate(projectTemplateVO);
        return Result.success(vo);
    }

    @Operation(description = "删除项目模板")
    @PostMapping("/deleteTem")
    public Result deleteProjectTemplate(@RequestBody ProjectTemplateQuery query) {
         projectTemplateService.deleteProjectTemplate(query.getId());
        return Result.success("删除成功");
    }

    @Operation(description = "更新项目模板")
    @PostMapping("/updateTem")
    public Result updateProjectTemplate(@Valid @RequestBody ProjectTemplateVO projectTemplateVO) {
        ProjectTemplateVO vo =  projectTemplateService.updateProjectTemplate(projectTemplateVO);
        return Result.success(vo);
    }

    @Operation(description = "根据ID查询项目模板")
    @PostMapping("getTemDetail")
    public Result<ProjectTemplateVO> getProjectTemplateById(@RequestBody ProjectTemplateQuery query) {
        ProjectTemplateVO vo = projectTemplateService.getProjectTemplateById(query.getId());
        return Result.success(vo);
    }

    @Operation(description = "分页查询项目模板列表")
    @PostMapping("/page")
    public Result<PageInfo> getProjectTemplatePage(@RequestBody ProjectTemplateQuery query) {
        PageInfo<ProjectTemplateVO> page = projectTemplateService.getProjectTemplatePage(query);
        return Result.success(page);
    }
}