package com.gg.grp.projectLife.service;

import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.projectLife.model.pojo.ProjectLifecycleMapping;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 项目阶段表 服务类
 * </p>
 *
 * @author cmr
 * @since 2025-12-08
 */
public interface IProjectLifecycleMappingService extends IService<ProjectLifecycleMapping> {

    ProjectLifecycleMapping addProjectLife(ProjectLifecycleMapping projectLifecycleMapping);
    ProjectLifecycleMapping addProjectLife(DocumentStatus status, BillnoType type,
                                           String projectBh,Long projectId,Long moduleId,
                                           String moduleBh,Long parentId);

    Boolean deleteProjectLife(String projectBh,Long moduleId,String moduleBh);
    Boolean deleteProjectLife(String projectBh);

    ProjectLifecycleMapping updateProjectLife(ProjectLifecycleMapping projectLifecycleMapping);

    ProjectLifecycleMapping findProjectLife(String projectBh,Long moduleId,String moduleBh,String stageCode);

    List<ProjectLifecycleMapping> getListByProjectId(String projectBh);
    List<ProjectLifecycleMapping> getListByProjectId(Long projectId);

    List<ProjectLifecycleMapping> getListByProjectIdAndStageCode(String projectBh,String stageCode);
    List<ProjectLifecycleMapping> getListByProjectIdAndStageCode(Long projectId,String stageCode);
}
