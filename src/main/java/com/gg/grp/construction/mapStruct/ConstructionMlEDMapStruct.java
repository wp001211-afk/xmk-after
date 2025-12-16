package com.gg.grp.construction.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.construction.dto.ConstructionMlDTO;
import com.gg.grp.construction.model.ConstructionMlEntity;
import com.gg.grp.construction.vo.ConstructionMlVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 11:08
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ConstructionMlEDMapStruct extends EntityMapper<ConstructionMlEntity, ConstructionMlDTO> {

    @Override
    @Mapping(target = "zjjhys",source = "xmzxys")
    ConstructionMlDTO toDTO(ConstructionMlEntity entity);

    @Override
    @Mapping(target = "xmzxys",source = "zjjhys")
    ConstructionMlEntity toEntity(ConstructionMlDTO dto);

    @Override
    List<ConstructionMlDTO> toDTO(List<ConstructionMlEntity> entities);

    @Override
    List<ConstructionMlEntity> toEntity(List<ConstructionMlDTO> dtos);

}

