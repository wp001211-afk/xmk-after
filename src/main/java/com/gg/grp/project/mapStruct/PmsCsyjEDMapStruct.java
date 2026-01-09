package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.project.dto.PmsCsyjDTO;
import com.gg.grp.project.model.PmsCsyjmxEntity;
import com.gg.grp.project.vo.PmsCsyjVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/08 19:43
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PmsCsyjEDMapStruct extends EntityMapper<PmsCsyjmxEntity, PmsCsyjDTO> {

    @Override
    PmsCsyjmxEntity toEntity(PmsCsyjDTO dto );

    @Override
    PmsCsyjDTO toDTO(PmsCsyjmxEntity entity);

    @Override
    List<PmsCsyjmxEntity> toEntity(List<PmsCsyjDTO> dtos);

    @Override
    List<PmsCsyjDTO> toDTO(List<PmsCsyjmxEntity> entities);


}

