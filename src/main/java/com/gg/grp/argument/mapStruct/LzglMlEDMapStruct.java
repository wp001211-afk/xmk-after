package com.gg.grp.argument.mapStruct;

import com.gg.grp.argument.dto.LzglMlDTO;
import com.gg.grp.argument.model.LzglMlEntity;
import com.gg.grp.base.common.mapStruct.EntityMapper;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 11:25
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface LzglMlEDMapStruct extends EntityMapper<LzglMlEntity, LzglMlDTO> {

    @Override
    LzglMlEntity toEntity(LzglMlDTO dto);

    @Override
    LzglMlDTO toDTO(LzglMlEntity entity);

    @Override
    List<LzglMlEntity> toEntity(List<LzglMlDTO> dtos);

    @Override
    List<LzglMlDTO> toDTO(List<LzglMlEntity> entities);
}

