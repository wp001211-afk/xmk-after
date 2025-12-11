package com.gg.grp.projectLife.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.projectLife.model.pojo.ProjectLifecycleMapping;
import com.gg.grp.projectLife.mapper.ProjectLifecycleMappingMapper;
import com.gg.grp.projectLife.service.IProjectLifecycleMappingService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.sql.Wrapper;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 项目阶段表 服务实现类
 * </p>
 *
 * @author cmr
 * @since 2025-12-08
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ProjectLifecycleMappingServiceImpl extends ServiceImpl<ProjectLifecycleMappingMapper, ProjectLifecycleMapping> implements IProjectLifecycleMappingService {

    @Override
    public ProjectLifecycleMapping addProjectLife(ProjectLifecycleMapping projectLifecycleMapping) {
        this.save(projectLifecycleMapping);
        return projectLifecycleMapping;
    }

    /**
     * 一般子阶段进行使用
     * @param status 单据描述
     * @param type  单据类型
     * @param projectBh 项目编号
     * @param projectId 项目id
     * @param moduleId 模块id
     * @param moduleBh 模块编号
     * @param parentId 父阶段id
     * @return 添加的子阶段
     */
    @Override
    public ProjectLifecycleMapping addProjectLife(DocumentStatus status, BillnoType type, String projectBh, Long projectId, Long moduleId, String moduleBh,Long parentId) {
        ProjectLifecycleMapping projectLifecycleMapping = new ProjectLifecycleMapping()
                .setProjectBh(projectBh)
                .setProjectId(projectId)
                .setModuleBh(moduleBh)
                .setModuleId(moduleId)
                .setStageCode(status.getModeCode())
                .setStageName(status.getModeName())
                .setModuleTable(status.getServiceName())
                .setParentStageId(parentId)
                .setStartTime(LocalDateTime.now())
                .setStatus("进行中")
                .setSortOrder(status.getSortOrder())
                ;
        boolean save = save(projectLifecycleMapping);
        if (save){
            return projectLifecycleMapping;
        }
        return null;
    }

    /**
     * 针对删除单个阶段的做法
     * @param projectBh 项目编号
     * @param moduleId 模块id
     * @param moduleBh 模块编号
     * @return 删除结果
     */
    @Override
    public Boolean deleteProjectLife(String projectBh, Long moduleId, String moduleBh) {
        return remove(
                Wrappers.<ProjectLifecycleMapping>lambdaQuery()
                        .eq(ProjectLifecycleMapping::getProjectBh,projectBh)
                        .eq(ProjectLifecycleMapping::getModuleId,moduleId)
                        .eq(ProjectLifecycleMapping::getModuleBh,moduleBh)

        );
    }

    /**
     * 针对删除整个阶段的做法
     * @param projectBh 项目编号
     * @return 删除结果
     */
    @Override
    public Boolean deleteProjectLife(String projectBh) {
        return remove(
                Wrappers.<ProjectLifecycleMapping>lambdaQuery()
                        .eq(ProjectLifecycleMapping::getProjectBh,projectBh)
        );
    }

    /**
     * 更新项目阶段
     * @param projectLifecycleMapping 项目阶段
     * @return 更新结果
     */
    @Override
    public ProjectLifecycleMapping updateProjectLife(ProjectLifecycleMapping projectLifecycleMapping) {
        boolean b = updateById(projectLifecycleMapping);
        if (b){
            return getById(projectLifecycleMapping.getId());
        }
        return null;
    }

    /**
     * 查询单个项目阶段
     * @param projectBh 项目编号
     * @param moduleId 模块id
     * @param moduleBh 模块编号
     * @param stageCode 阶段编码
     * @return 项目阶段
     */
    @Override
    public ProjectLifecycleMapping findProjectLife(String projectBh, Long moduleId, String moduleBh, String stageCode) {
        return getOne(
                Wrappers.<ProjectLifecycleMapping>lambdaQuery()
                        .eq(ProjectLifecycleMapping::getProjectBh,projectBh)
                        .eq(ProjectLifecycleMapping::getModuleId,moduleId)
                        .eq(ProjectLifecycleMapping::getModuleBh,moduleBh)
                        .eq(ProjectLifecycleMapping::getStageCode,stageCode)
                ,false
        );
    }

    @Override
    public List<ProjectLifecycleMapping> getListByProjectId(String projectBh) {
        return list(Wrappers.<ProjectLifecycleMapping>lambdaQuery().eq(ProjectLifecycleMapping::getProjectBh, projectBh));
    }

    @Override
    public List<ProjectLifecycleMapping> getListByProjectId(Long projectId) {
        return list(Wrappers.<ProjectLifecycleMapping>lambdaQuery().eq(ProjectLifecycleMapping::getProjectId, projectId));
    }

    /**
     * 查询项目 某一个阶段
     * @param projectBh 项目编号
     * @param stageCode 阶段编码
     * @return 项目阶段列表
     */
    @Override
    public List<ProjectLifecycleMapping> getListByProjectIdAndStageCode(String projectBh, String stageCode) {
        return list(
                Wrappers.<ProjectLifecycleMapping>lambdaQuery()
                        .eq(ProjectLifecycleMapping::getProjectBh,projectBh)
                        .eq(ProjectLifecycleMapping::getStageCode,stageCode)
        );
    }

    /**
     * 查询项目 某一个阶段
     * @param projectId 项目id
     * @param stageCode 阶段编码
     * @return 项目阶段列表
     */
    public List<ProjectLifecycleMapping> getListByProjectIdAndStageCode(Long projectId, String stageCode) {
        return list(
                Wrappers.<ProjectLifecycleMapping>lambdaQuery()
                        .eq(ProjectLifecycleMapping::getProjectId,projectId)
                        .eq(ProjectLifecycleMapping::getStageCode,stageCode)
        );
    }
}
