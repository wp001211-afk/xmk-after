package com.gg.grp.subscribe.mapStrust;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.subscribe.dto.SgZjysmxDTO;
import com.gg.grp.subscribe.model.SgZjysmxEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/10 8:43
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface SgZjysmxEDMapStrcut extends EntityMapper<SgZjysmxEntity, SgZjysmxDTO> {

    @Override
    SgZjysmxEntity toEntity(SgZjysmxDTO dto);

    @Override
    SgZjysmxDTO toDTO(SgZjysmxEntity entity);

    @Override
    List<SgZjysmxEntity> toEntity(List<SgZjysmxDTO> dtos);

    @Override
    List<SgZjysmxDTO> toDTO(List<SgZjysmxEntity> entities);

}

