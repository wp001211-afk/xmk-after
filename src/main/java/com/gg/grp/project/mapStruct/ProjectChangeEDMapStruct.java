package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.dto.ProjectChangeDTO;
import com.gg.grp.project.model.PmsXmxxEntity;
import com.gg.grp.project.model.ProjectChangeEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/05 10:35
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ProjectChangeEDMapStruct extends EntityMapper<ProjectChangeEntity, ProjectChangeDTO> {

    @Override
    ProjectChangeEntity toEntity(ProjectChangeDTO dto);

    @Override
    List<ProjectChangeEntity> toEntity(List<ProjectChangeDTO> dtos);

    @Override
    ProjectChangeDTO toDTO(ProjectChangeEntity entity);

    @Override
    List<ProjectChangeDTO> toDTO(List<ProjectChangeEntity> entitys);
}

