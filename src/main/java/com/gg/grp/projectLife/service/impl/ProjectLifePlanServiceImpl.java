package com.gg.grp.projectLife.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.utils.BeanConvertUtils;
import com.gg.grp.projectLife.mapStruct.ProjectLifePlanMapStruct;
import com.gg.grp.projectLife.model.dto.ProjectLifePlanDTO;
import com.gg.grp.projectLife.model.pojo.ProjectLifePlan;
import com.gg.grp.projectLife.mapper.ProjectLifePlanMapper;
import com.gg.grp.projectLife.model.pojo.ProjectLifecycleMapping;
import com.gg.grp.projectLife.model.vo.ProjectLifePlanVO;
import com.gg.grp.projectLife.service.IProjectLifePlanService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.projectLife.service.IProjectLifecycleMappingService;
import com.gg.grp.projectLife.service.ProjectLifeMappingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * <p>
 * 项目生命周期计划表 服务实现类
 * </p>
 *
 * @author cmr
 * @since 2025-12-08
 */
@Service
@RequiredArgsConstructor
public class ProjectLifePlanServiceImpl extends ServiceImpl<ProjectLifePlanMapper, ProjectLifePlan> implements IProjectLifePlanService {
    private final ProjectLifePlanMapStruct mapStruct;
    private final IProjectLifecycleMappingService projectLifecycleMappingService;
    @Override
    public List<ProjectLifePlanVO> getBatchByProjectId(List<Long> idList) {
        List<ProjectLifePlan> lifePlans = list(Wrappers.<ProjectLifePlan>lambdaQuery().in(ProjectLifePlan::getProjectLifeId, idList));
        List<ProjectLifePlanVO> projectLifePlanVOS = BeanConvertUtils.convertList(lifePlans, ProjectLifePlanVO.class);
        return projectLifePlanVOS;
    }

    @Override
    public void save(ProjectLifePlanVO vo) {
        ProjectLifecycleMapping mapping =
                Optional.ofNullable(projectLifecycleMappingService.getById(vo.getProjectLifeId()))
                        .orElseThrow(()->new RuntimeException("项目生命周期不存在"));
        ProjectLifePlanDTO dto = mapStruct.toDTO(vo);
        ProjectLifePlan entity = mapStruct.toEntity(dto);
        entity.setTbrdm(LoginInfo.getCurrEmployeeCode());
        entity.setTbrmc(LoginInfo.getCurrEmployeeName());
        save(entity);
    }

    @Override
    public void update(ProjectLifePlanVO vo) {
        ProjectLifecycleMapping mapping =
                Optional.ofNullable(projectLifecycleMappingService.getById(vo.getProjectLifeId()))
                        .orElseThrow(()->new RuntimeException("项目生命周期不存在"));
        ProjectLifePlanDTO dto = mapStruct.toDTO(vo);
        ProjectLifePlan entity = mapStruct.toEntity(dto);
        entity.setTbrdm(LoginInfo.getCurrEmployeeCode());
        entity.setTbrmc(LoginInfo.getCurrEmployeeName());
        updateById(entity);
    }
}
