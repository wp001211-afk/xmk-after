package com.gg.grp.construction.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.construction.dto.ConstructionPlanDTO;
import com.gg.grp.construction.model.ConstructionPlanEntity;
import com.gg.grp.construction.vo.ConstructionPlanVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 11:15
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ConstructionPlanDVMapStruct extends DtoMapper<ConstructionPlanDTO, ConstructionPlanVO>{

    @Override
    ConstructionPlanVO toVO(ConstructionPlanDTO dto);

    @Override
    ConstructionPlanDTO toDTO(ConstructionPlanVO vo);

    @Override
    List<ConstructionPlanVO> toVO(List<ConstructionPlanDTO> dtos);

    @Override
    List<ConstructionPlanDTO> toDTO(List<ConstructionPlanVO> vos);

}

