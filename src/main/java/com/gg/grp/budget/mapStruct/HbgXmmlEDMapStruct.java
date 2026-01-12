package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.budget.dto.HbgXmmlDTO;
import com.gg.grp.budget.model.HbgXmmlEntity;
import com.gg.grp.budget.vo.HbgXmmlVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/07 11:23
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface HbgXmmlEDMapStruct extends EntityMapper<HbgXmmlEntity, HbgXmmlDTO> {

    @Override
    HbgXmmlDTO toDTO(HbgXmmlEntity entity);

    @Override
    HbgXmmlEntity toEntity(HbgXmmlDTO dto);

    @Override
    List<HbgXmmlDTO> toDTO(List<HbgXmmlEntity> entities);

    @Override
    List<HbgXmmlEntity> toEntity(List<HbgXmmlDTO> dtos);
}

