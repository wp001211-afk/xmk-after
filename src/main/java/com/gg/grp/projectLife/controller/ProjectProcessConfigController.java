package com.gg.grp.projectLife.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.projectLife.mapStruct.ProjectConfigMapStruct;
import com.gg.grp.projectLife.mapStruct.ProjectNodeConfigMapStruct;
import com.gg.grp.projectLife.model.dto.ProjectConfigDTO;
import com.gg.grp.projectLife.model.vo.ProjectConfigVO;
import com.gg.grp.projectLife.model.vo.ProjectNodeConfigVO;
import com.gg.grp.projectLife.service.ProjectProcessConfigService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/projectLife/config")
@RequiredArgsConstructor
@Tag(name = "项目生命周期配置")
public class ProjectProcessConfigController {
    private final ProjectProcessConfigService projectProcessConfigService;
    private final ProjectConfigMapStruct configMapStruct;
    private final ProjectNodeConfigMapStruct nodeConfigMapStruct;

    @PostMapping("/getProcessById")
    public Result getProcessById(Long configId) {
        ProjectConfigDTO dto = projectProcessConfigService.getConfigById(configId);
        return Result.success(toVo(dto));
    }

    private ProjectConfigVO toVo(ProjectConfigDTO dto){
        List<ProjectNodeConfigVO> voList = nodeConfigMapStruct.toVOListFromDTO(dto.getProjectNodeConfigDTOS());
        ProjectConfigVO vo = configMapStruct.toVO(dto);
        vo.setProjectNodeConfigVOList(voList);
        return vo;
    }
}
