package com.gg.grp.argument.mapStruct;

import com.gg.grp.argument.dto.LzglZjxxDTO;
import com.gg.grp.argument.model.LzglZjxxEntity;
import com.gg.grp.base.common.mapStruct.EntityMapper;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 11:27
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface LzglZjxxEDMapStruct extends EntityMapper<LzglZjxxEntity, LzglZjxxDTO> {

    @Override
    LzglZjxxDTO toDTO(LzglZjxxEntity entity);

    @Override
    LzglZjxxEntity toEntity(LzglZjxxDTO dto);

    @Override
    List<LzglZjxxDTO> toDTO(List<LzglZjxxEntity> entities);

    @Override
    List<LzglZjxxEntity> toEntity(List<LzglZjxxDTO> dtos);

}

