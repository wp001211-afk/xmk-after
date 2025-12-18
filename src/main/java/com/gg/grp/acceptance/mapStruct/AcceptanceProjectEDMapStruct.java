package com.gg.grp.acceptance.mapStruct;

import com.gg.grp.acceptance.dto.AcceptanceProjectDTO;
import com.gg.grp.acceptance.model.AcceptanceProjectEntity;
import com.gg.grp.base.common.mapStruct.EntityMapper;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 17:48
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceProjectEDMapStruct extends EntityMapper<AcceptanceProjectEntity, AcceptanceProjectDTO> {

    @Override
    AcceptanceProjectEntity toEntity(AcceptanceProjectDTO dto);

    @Override
    AcceptanceProjectDTO toDTO(AcceptanceProjectEntity entity);

    @Override
    List<AcceptanceProjectEntity> toEntity(List<AcceptanceProjectDTO> dtos);

    @Override
    List<AcceptanceProjectDTO> toDTO(List<AcceptanceProjectEntity> entities);

}

