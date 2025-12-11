package com.gg.grp.projectLife.service;

import com.gg.grp.projectLife.model.dto.ProjectConfigDTO;

public interface ProjectProcessConfigService {
    ProjectConfigDTO getConfigById(Long configId);
}
