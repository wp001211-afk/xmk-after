package com.gg.grp.acceptance.mapStruct;

import com.gg.grp.acceptance.dto.AcceptanceAdvanceApplyHtmxDTO;
import com.gg.grp.acceptance.model.AcceptanceAdvanceApplyHtmxEntity;
import com.gg.grp.base.common.mapStruct.EntityMapper;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/04/17 18:30
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceAdvanceApplyHtmxEDMapStruct extends EntityMapper<AcceptanceAdvanceApplyHtmxEntity, AcceptanceAdvanceApplyHtmxDTO> {

    @Override
    AcceptanceAdvanceApplyHtmxEntity toEntity(AcceptanceAdvanceApplyHtmxDTO dto);

    @Override
    AcceptanceAdvanceApplyHtmxDTO toDTO(AcceptanceAdvanceApplyHtmxEntity entity);

    @Override
    List<AcceptanceAdvanceApplyHtmxEntity> toEntity(List<AcceptanceAdvanceApplyHtmxDTO> dtos);

    @Override
    List<AcceptanceAdvanceApplyHtmxDTO> toDTO(List<AcceptanceAdvanceApplyHtmxEntity> entities);
}
