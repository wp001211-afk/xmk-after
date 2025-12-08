package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.project.dto.ProjectFileChangeDTO;
import com.gg.grp.project.model.ProjectFileChangeEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/06 9:56
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ProjectFileChangeEDMapStruct extends EntityMapper<ProjectFileChangeEntity, ProjectFileChangeDTO> {

    @Override
    ProjectFileChangeEntity toEntity(ProjectFileChangeDTO dto);

    @Override
    List<ProjectFileChangeEntity> toEntity(List<ProjectFileChangeDTO> dtos);

    @Override
    ProjectFileChangeDTO toDTO(ProjectFileChangeEntity entity);

    @Override
    List<ProjectFileChangeDTO> toDTO(List<ProjectFileChangeEntity> entitys);

}

