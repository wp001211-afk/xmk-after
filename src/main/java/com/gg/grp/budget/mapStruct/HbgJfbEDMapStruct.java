package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.budget.dto.HbgJfbDTO;
import com.gg.grp.budget.model.HbgJfbEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/07 11:24
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface HbgJfbEDMapStruct extends EntityMapper<HbgJfbEntity, HbgJfbDTO> {

    @Override
    HbgJfbDTO toDTO(HbgJfbEntity entity);

    @Override
    HbgJfbEntity toEntity(HbgJfbDTO dto);

    @Override
    List<HbgJfbDTO> toDTO(List<HbgJfbEntity> entityList);

    @Override
    List<HbgJfbEntity> toEntity(List<HbgJfbDTO> dtoList);


}

