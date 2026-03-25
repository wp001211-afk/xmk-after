package com.gg.grp.construction.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.construction.dto.ConstructionHtmxDTO;
import com.gg.grp.construction.model.ConstructionHtmxEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/03/24 9:00
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ConstructionHtmxEDMapStruct extends EntityMapper<ConstructionHtmxEntity, ConstructionHtmxDTO> {

    @Override
    ConstructionHtmxDTO toDTO(ConstructionHtmxEntity entity);

    @Override
    ConstructionHtmxEntity toEntity(ConstructionHtmxDTO dto);

    @Override
    List<ConstructionHtmxDTO> toDTO(List<ConstructionHtmxEntity> entities);

    @Override
    List<ConstructionHtmxEntity> toEntity(List<ConstructionHtmxDTO> dtos);

}

