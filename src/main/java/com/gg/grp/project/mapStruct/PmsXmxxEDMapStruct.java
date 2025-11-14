package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.expert.dto.ZjGrxxDTO;
import com.gg.grp.expert.model.ZjGrxxEntity;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.model.PmsXmxxEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 14:21
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PmsXmxxEDMapStruct extends EntityMapper<PmsXmxxEntity, PmsXmxxDTO> {
    @Override
    PmsXmxxEntity toEntity(PmsXmxxDTO dto);

    @Override
    List<PmsXmxxEntity> toEntity(List<PmsXmxxDTO> dtos);

    @Override
    PmsXmxxDTO toDTO(PmsXmxxEntity entity);

    @Override
    List<PmsXmxxDTO> toDTO(List<PmsXmxxEntity> entitys);
}

