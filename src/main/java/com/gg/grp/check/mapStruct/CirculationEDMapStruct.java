package com.gg.grp.check.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.check.dto.CirculationDTO;
import com.gg.grp.check.model.CirculationEntity;
import com.gg.grp.check.vo.CirculationVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/03/06 11:17
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface CirculationEDMapStruct extends EntityMapper<CirculationEntity, CirculationDTO> {

    @Override
    CirculationDTO toDTO(CirculationEntity entity);

    @Override
    CirculationEntity toEntity(CirculationDTO dto);

    @Override
    List<CirculationDTO> toDTO(List<CirculationEntity> entities);

    @Override
    List<CirculationEntity> toEntity(List<CirculationDTO> dtos);
}

