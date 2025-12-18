package com.gg.grp.acceptance.mapStruct;

import com.gg.grp.acceptance.dto.AcceptanceApplyDTO;
import com.gg.grp.acceptance.model.AcceptanceApplyEntity;
import com.gg.grp.base.common.mapStruct.EntityMapper;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 17:48
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceApplyEDMapStruct extends EntityMapper<AcceptanceApplyEntity, AcceptanceApplyDTO> {


    @Override
    AcceptanceApplyEntity toEntity(AcceptanceApplyDTO dto);

    @Override
    AcceptanceApplyDTO toDTO(AcceptanceApplyEntity entity);

    @Override
    List<AcceptanceApplyEntity> toEntity(List<AcceptanceApplyDTO> dtos);

    @Override
    List<AcceptanceApplyDTO> toDTO(List<AcceptanceApplyEntity> entities);

}
