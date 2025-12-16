package com.gg.grp.construction.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.construction.dto.ConstructionContentDTO;
import com.gg.grp.construction.model.ConstructionContentEntity;
import com.gg.grp.construction.vo.ConstructionContentVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 11:09
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ConstructionContentEDMapStruct extends EntityMapper<ConstructionContentEntity, ConstructionContentDTO> {

    @Override
    ConstructionContentDTO toDTO(ConstructionContentEntity entity);

    @Override
    ConstructionContentEntity toEntity(ConstructionContentDTO dto);

    @Override
    List<ConstructionContentDTO> toDTO(List<ConstructionContentEntity> entities);

    @Override
    List<ConstructionContentEntity> toEntity(List<ConstructionContentDTO> dtos);


}

