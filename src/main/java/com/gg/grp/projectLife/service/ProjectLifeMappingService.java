package com.gg.grp.projectLife.service;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.projectLife.model.vo.ProjectLifeNode;
import com.gg.grp.projectLife.model.vo.ProjectProcessVO;

import java.util.List;

/**
 * 业务层，项目生命周期映射
 */
public interface ProjectLifeMappingService {
    List<ProjectLifeNode> getProLife(String projectBh);

    List<ProjectProcessVO> getProProcess(String projectBh);
}
