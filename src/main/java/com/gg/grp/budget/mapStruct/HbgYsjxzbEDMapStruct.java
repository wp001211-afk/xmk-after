package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.budget.dto.HbgYsjxzbDTO;
import com.gg.grp.budget.model.HbgYsjxzbEntity;
import com.gg.grp.budget.vo.HbgYsjxzbVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/07 11:26
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface HbgYsjxzbEDMapStruct extends EntityMapper<HbgYsjxzbEntity, HbgYsjxzbDTO> {

    @Override
    HbgYsjxzbDTO toDTO(HbgYsjxzbEntity entity);

    @Override
    HbgYsjxzbEntity toEntity(HbgYsjxzbDTO dto);

    @Override
    List<HbgYsjxzbDTO> toDTO(List<HbgYsjxzbEntity> entities);

    @Override
    List<HbgYsjxzbEntity> toEntity(List<HbgYsjxzbDTO> dtos);

}

