package com.gg.grp.argument.mapStruct;

import com.gg.grp.argument.dto.LzglXmZjyjDTO;
import com.gg.grp.argument.model.LzglXmZjyjEntity;
import com.gg.grp.base.common.mapStruct.EntityMapper;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/04/13 15:55
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface LzglXmZjyjEDMapStruct extends EntityMapper< LzglXmZjyjEntity,LzglXmZjyjDTO> {

    @Override
    LzglXmZjyjDTO toDTO(LzglXmZjyjEntity entity);

    @Override
    LzglXmZjyjEntity toEntity(LzglXmZjyjDTO dto);

    @Override
    List<LzglXmZjyjDTO> toDTO(List<LzglXmZjyjEntity> entities);

    @Override
    List<LzglXmZjyjEntity> toEntity(List<LzglXmZjyjDTO> dtos);
}

