package com.gg.grp.projectLife.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.mapStruct.PmsGroupMemberDVMapStruct;
import com.gg.grp.project.service.PmsGroupMemberEntityService;
import com.gg.grp.project.vo.PmsGroupMemberVO;
import com.gg.grp.projectLife.model.vo.ProjectLifeNode;
import com.gg.grp.projectLife.model.vo.ProjectProcessVO;
import com.gg.grp.projectLife.service.ProjectLifeMappingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/projectLife/mapping")
@RequiredArgsConstructor
@Tag(name = "项目生命周期管理")
public class ProjectLifeMappingController {

    private final ProjectLifeMappingService projectLifeService;
    private final PmsGroupMemberEntityService pmsGroupMemberEntityService;
    private final PmsGroupMemberDVMapStruct pmsGroupMemberDVMapStruct;
    /**
     * 获取项目生命周期进度
     */
    @Operation(summary = "获取项目生命周期进度")
    @PostMapping("/getProLife")
    public Result getProLife(
            @Parameter(description="项目编号", required = true)
            @RequestParam(name = "projectBh",required = true)
            String projectBh
    ) {
        List<ProjectLifeNode> list =  projectLifeService.getProLife(projectBh);
        return Result.success(list);
    }

    //这里查询项目生命周期下的关键数据--扩展

    /**
     * 通过项目编号来获项目相关流程
     * 主要从pub_obj_flow获取审批数据
     * pubworkflow来获取审核名称
     * projectLifeMapping来获取项目所有单据号和提交时间
     * @return
     */
    @Operation(summary = "获取项目相关流程")
    @PostMapping("/getProProcess")
    public Result getProProcess(
            @Parameter(description="项目编号", required = true)
            @RequestParam(name = "projectBh",required = true)
            String projectBh)
    {
        List<ProjectProcessVO> list =  projectLifeService.getProProcess(projectBh);
        return Result.success(list);
    }

    @Operation(summary = "获取项目相关流程")
    @PostMapping("/ConstructionMember")
    public Result ConstructionMember(
            @Parameter(description="项目编号", required = true)
            @RequestParam(name = "projectBh",required = true)
            String projectBh)
    {
        List<PmsGroupMemberDTO> groupMemberDTOS = pmsGroupMemberEntityService.findByBid(projectBh);
        List<PmsGroupMemberVO> vo = pmsGroupMemberDVMapStruct.toVO(groupMemberDTOS);
        return Result.success(vo);
    }
}