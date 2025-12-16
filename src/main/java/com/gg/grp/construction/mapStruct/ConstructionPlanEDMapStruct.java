package com.gg.grp.construction.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.construction.dto.ConstructionPlanDTO;
import com.gg.grp.construction.model.ConstructionPlanEntity;
import com.gg.grp.construction.vo.ConstructionPlanVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 11:16
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ConstructionPlanEDMapStruct extends EntityMapper<ConstructionPlanEntity, ConstructionPlanDTO> {

    @Override
    ConstructionPlanDTO toDTO(ConstructionPlanEntity entity);

    @Override
    ConstructionPlanEntity toEntity(ConstructionPlanDTO dto);

    @Override
    List<ConstructionPlanDTO> toDTO(List<ConstructionPlanEntity> entities);

    @Override
    List<ConstructionPlanEntity> toEntity(List<ConstructionPlanDTO> dtos);
}

