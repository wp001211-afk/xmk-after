package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.budget.dto.HbgJxmbDTO;
import com.gg.grp.budget.model.HbgJxmbEntity;
import com.gg.grp.budget.vo.HbgJxmbVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/07 11:25
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface HbgJxmbEDMapStruct extends EntityMapper<HbgJxmbEntity, HbgJxmbDTO> {

    @Override
    HbgJxmbDTO toDTO(HbgJxmbEntity entity);

    @Override
    HbgJxmbEntity toEntity(HbgJxmbDTO dto);

    @Override
    List<HbgJxmbDTO> toDTO(List<HbgJxmbEntity> entities);

    @Override
    List<HbgJxmbEntity> toEntity(List<HbgJxmbDTO> dtos);

}

