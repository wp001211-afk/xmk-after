package com.gg.grp.projectLife.service;

import com.gg.grp.projectLife.model.pojo.ProjectLifePlan;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.projectLife.model.vo.ProjectLifePlanVO;

import java.util.List;

/**
 * <p>
 * 项目生命周期计划表 服务类
 * </p>
 *
 * @author cmr
 * @since 2025-12-08
 */
public interface IProjectLifePlanService extends IService<ProjectLifePlan> {

    List<ProjectLifePlanVO> getBatchByProjectId(List<Long> idList);

    void save(ProjectLifePlanVO vo);

    void update(ProjectLifePlanVO vo);
}
