package com.gg.grp.acceptance.mapStruct;

import com.gg.grp.acceptance.dto.AcceptanceAdvanceApplyDTO;
import com.gg.grp.acceptance.model.AcceptanceAdvanceApplyMlEntity;
import com.gg.grp.base.common.mapStruct.EntityMapper;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/17 16:53
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceAdvanceEDMapStruct extends EntityMapper<AcceptanceAdvanceApplyMlEntity, AcceptanceAdvanceApplyDTO> {

    @Override
    AcceptanceAdvanceApplyMlEntity toEntity(AcceptanceAdvanceApplyDTO dto);

    @Override
    AcceptanceAdvanceApplyDTO toDTO(AcceptanceAdvanceApplyMlEntity entity);

    @Override
    List<AcceptanceAdvanceApplyMlEntity> toEntity(List<AcceptanceAdvanceApplyDTO> dtos);

    @Override
    List<AcceptanceAdvanceApplyDTO> toDTO(List<AcceptanceAdvanceApplyMlEntity> entities);


}

