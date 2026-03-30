package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.budget.dto.FundMatchDetailsDTO;
import com.gg.grp.budget.model.FundMatchDetailsEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/03/27 14:46
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface FundMatchDetailsEDMapStruct extends EntityMapper<FundMatchDetailsEntity, FundMatchDetailsDTO> {



    @Override
    FundMatchDetailsDTO toDTO(FundMatchDetailsEntity entity);

    @Override
    FundMatchDetailsEntity toEntity(FundMatchDetailsDTO dto);

    @Override
    List<FundMatchDetailsDTO> toDTO(List<FundMatchDetailsEntity> entityList);

    @Override
    List<FundMatchDetailsEntity> toEntity(List<FundMatchDetailsDTO> dtoList);

}

