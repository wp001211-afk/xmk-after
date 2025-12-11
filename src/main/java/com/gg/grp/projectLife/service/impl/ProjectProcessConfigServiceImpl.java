package com.gg.grp.projectLife.service.impl;

import com.gg.grp.projectLife.mapStruct.ProjectConfigMapStruct;
import com.gg.grp.projectLife.mapStruct.ProjectNodeConfigMapStruct;
import com.gg.grp.projectLife.model.dto.ProjectConfigDTO;
import com.gg.grp.projectLife.model.dto.ProjectNodeConfigDTO;
import com.gg.grp.projectLife.model.pojo.ProjectConfig;
import com.gg.grp.projectLife.model.pojo.ProjectNodeConfig;
import com.gg.grp.projectLife.service.IProjectConfigService;
import com.gg.grp.projectLife.service.IProjectNodeConfigService;
import com.gg.grp.projectLife.service.ProjectProcessConfigService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProjectProcessConfigServiceImpl implements ProjectProcessConfigService {
    private final IProjectConfigService projectConfigService ;
    private final IProjectNodeConfigService projectNodeConfigService;
    private final ProjectConfigMapStruct configMapStruct;
    private final ProjectNodeConfigMapStruct nodeConfigMapStruct;
    @Override
    public ProjectConfigDTO getConfigById(Long configId) {
        ProjectConfig config = Optional.ofNullable(projectConfigService.getById(configId))
                .orElseThrow(()->new RuntimeException("当前项目过程配置不存在"));
        //查询配置节点
        List<ProjectNodeConfig> nodeList = projectNodeConfigService.getbyConfigId(config);
        List<ProjectNodeConfigDTO> dtoList = nodeConfigMapStruct.toDTOList(nodeList);
        ProjectConfigDTO dto = configMapStruct.toDTO(config);
        dto.setProjectNodeConfigDTOS(dtoList);
        return dto;
    }
}
