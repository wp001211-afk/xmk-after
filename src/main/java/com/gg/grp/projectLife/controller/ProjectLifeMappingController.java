package com.gg.grp.projectLife.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.mapStruct.PmsGroupMemberDVMapStruct;
import com.gg.grp.project.service.PmsGroupMemberEntityService;
import com.gg.grp.project.vo.PmsGroupMemberVO;
import com.gg.grp.projectLife.model.vo.*;
import com.gg.grp.projectLife.service.ProjectLifeMappingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/projectLife/mapping")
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
        if (projectBh == null || projectBh.trim().isEmpty()) {
            return Result.success(new ArrayList<>());
        }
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
        if (projectBh == null || projectBh.trim().isEmpty()) {
            return Result.success(new ArrayList<>());
        }
        List<ProjectProcessVO> list =  projectLifeService.getProProcess(projectBh);
        return Result.success(list);
    }

    @Operation(summary = "获取建设小组成员")
        @PostMapping("/ConstructionMember")
    public Result ConstructionMember(
            @Parameter(description="项目编号", required = true)
            @RequestParam(name = "projectBh",required = true)
            String projectBh)
    {
        if (projectBh == null || projectBh.trim().isEmpty()) {
            return Result.success(new ArrayList<>());
        }
        List<PmsGroupMemberDTO> groupMemberDTOS = pmsGroupMemberEntityService.findByBid(projectBh);
        List<PmsGroupMemberVO> vo = pmsGroupMemberDVMapStruct.toVO(groupMemberDTOS);
        return Result.success(vo);
    }

    @Operation(summary = "获取项目的采购方案")
    @PostMapping("/procurementPlan")
    public Result getProcurementPlan(
            @Parameter(description="项目编号", required = true)
            @RequestParam(name = "projectBh",required = true)
            @NotBlank(message = "项目编号不能为空")
            String projectBh)
    {
        if (projectBh == null || projectBh.trim().isEmpty()) {
            return Result.success(new ArrayList<>());
        }
        //从待申购中获取采购方案信息
        List<ProjectProcurementPlanVO> list = projectLifeService.getProcurementPlan(projectBh);
        return Result.success( list);
    }
    @Operation(summary = "获取项目确认书信息")
    @PostMapping("/confirmations")
    public Result confirmations(
            @Parameter(description="项目编号", required = true)
            @RequestParam(name = "projectBh",required = true)
            @NotBlank(message = "项目编号不能为空")
            String projectBh)
    {
        if (projectBh == null || projectBh.trim().isEmpty()) {
            return Result.success(new ArrayList<>());
        }
        List<ProjectConfitmationsVO> list = projectLifeService.getConfirmations(projectBh);
        return Result.success(list);
    }

    @Operation(summary = "获取项目招标信息")
    @PostMapping("/tenders")
    public Result tenders(
            @Parameter(description="项目编号", required = true)
            @RequestParam(name = "projectBh",required = true)
            @NotBlank(message = "项目编号不能为空")
            String projectBh)
    {
        if (projectBh == null || projectBh.trim().isEmpty()) {
            return Result.success(new ArrayList<>());
        }
        //查询项目中标信息
        List<ProjectTendersVO> list = projectLifeService.getTenders(projectBh);
        return Result.success(list);
    }

    @Operation(summary = "获取项目部分合同信息")
    @PostMapping("/contracts")
    public Result contracts(
            @Parameter(description="项目编号", required = true)
            @RequestParam(name = "projectBh",required = true)
            @NotBlank(message = "项目编号不能为空")
            String projectBh)
    {
        if (projectBh == null || projectBh.trim().isEmpty()) {
            return Result.success(new ArrayList<>());
        }
        List<ProjectContractVO> list = projectLifeService.getContracts(projectBh);
        return Result.success(list);
    }

    @Operation(summary = "获取项目付款记录")
    @PostMapping("/payments")
    public Result payments(
            @Parameter(description="项目编号", required = true)
            @RequestParam(name = "projectBh",required = true)
            @NotBlank(message = "项目编号不能为空")
            String projectBh)
    {
        if (projectBh == null || projectBh.trim().isEmpty()) {
            return Result.success("");
        }
        //付款模块暂定
        return null;
    }

    //Project Files
    @Operation(summary = "获取项目文档")
    @PostMapping("/getProjectFiles")
    public Result projectFiles(
            @Parameter(description="项目编号", required = true)
            @RequestParam(name = "projectBh",required = true)
            @NotBlank(message = "项目编号不能为空")
            String projectBh)
    {
        if (projectBh == null || projectBh.trim().isEmpty()) {
            return Result.success(new ArrayList<>());
        }
        List<ProjectFildVO> list = projectLifeService.getProjectFiles(projectBh);
        return Result.success(list);
    }

    @Operation(summary = "下载项目压缩文档")
    @PostMapping("/downloadProjectFilesZip")
    public void downloadProjectFilesZip(
            @Parameter(description="项目编号", required = true)
            @RequestParam(name = "projectBh",required = true)
            @NotBlank(message = "项目编号不能为空")
            String projectBh, HttpServletResponse response)
    {

         projectLifeService.downloadProjectFilesAsZip(projectBh,response);
    }
}