package com.gg.grp.projectLife.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.gg.grp.projectLife.model.pojo.ProjectConfig;
import com.gg.grp.projectLife.model.pojo.ProjectNodeConfig;
import com.gg.grp.projectLife.mapper.ProjectNodeConfigMapper;
import com.gg.grp.projectLife.service.IProjectNodeConfigService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 项目节点配置表 服务实现类
 * </p>
 *
 * @author cmr
 * @since 2025-12-09
 */
@Service
public class ProjectNodeConfigServiceImpl extends ServiceImpl<ProjectNodeConfigMapper, ProjectNodeConfig> implements IProjectNodeConfigService {

    @Override
    public List<ProjectNodeConfig> getbyConfigId(ProjectConfig config) {
        return list(Wrappers.<ProjectNodeConfig>lambdaQuery().eq(ProjectNodeConfig::getConfigId, config.getId()));
    }
}
