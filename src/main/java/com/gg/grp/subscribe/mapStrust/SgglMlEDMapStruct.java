package com.gg.grp.subscribe.mapStrust;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.subscribe.dto.SgglMlDTO;
import com.gg.grp.subscribe.model.SgglMlEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/10 8:41
 * @description:
 * @version: v1.0
 */

@Mapper(componentModel = "spring")
public interface SgglMlEDMapStruct extends EntityMapper<SgglMlEntity,SgglMlDTO> {

    @Override
    SgglMlDTO toDTO(SgglMlEntity entity);

    @Override
    SgglMlEntity toEntity(SgglMlDTO dto);

    @Override
    List<SgglMlDTO> toDTO(List<SgglMlEntity> entities);

    @Override
    List<SgglMlEntity> toEntity(List<SgglMlDTO> dtos);

}

