package com.gg.grp.acceptance.mapStruct;

import com.gg.grp.acceptance.dto.AcceptanceProjectMxxxDTO;
import com.gg.grp.acceptance.model.AcceptanceProjectMxxxEntity;
import com.gg.grp.base.common.mapStruct.EntityMapper;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/30 11:49
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceProjectMxxxEDMapStruct extends EntityMapper<AcceptanceProjectMxxxEntity, AcceptanceProjectMxxxDTO> {


    @Override
    AcceptanceProjectMxxxDTO toDTO(AcceptanceProjectMxxxEntity entity);

    @Override
    AcceptanceProjectMxxxEntity toEntity(AcceptanceProjectMxxxDTO dto);

    @Override
    List<AcceptanceProjectMxxxDTO> toDTO(List<AcceptanceProjectMxxxEntity> entities);

    @Override
    List<AcceptanceProjectMxxxEntity> toEntity(List<AcceptanceProjectMxxxDTO> dtos);

}

