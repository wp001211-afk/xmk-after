package com.gg.grp.projectLife.service;

import com.gg.grp.projectLife.model.pojo.ProjectConfig;
import com.gg.grp.projectLife.model.pojo.ProjectNodeConfig;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 项目节点配置表 服务类
 * </p>
 *
 * @author cmr
 * @since 2025-12-09
 */
public interface IProjectNodeConfigService extends IService<ProjectNodeConfig> {

    List<ProjectNodeConfig> getbyConfigId(ProjectConfig config);
}
