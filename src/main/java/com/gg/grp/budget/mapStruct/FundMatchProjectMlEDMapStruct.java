package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.budget.dto.FundMatchProjectMlDTO;
import com.gg.grp.budget.model.FundMatchProjectMlEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/03/27 14:46
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface FundMatchProjectMlEDMapStruct extends EntityMapper<FundMatchProjectMlEntity, FundMatchProjectMlDTO> {

    @Override
    FundMatchProjectMlDTO toDTO(FundMatchProjectMlEntity entity);

    @Override
    FundMatchProjectMlEntity toEntity(FundMatchProjectMlDTO dto);

    @Override
    List<FundMatchProjectMlDTO> toDTO(List<FundMatchProjectMlEntity> entityList);

    @Override
    List<FundMatchProjectMlEntity> toEntity(List<FundMatchProjectMlDTO> dtoList);

}

