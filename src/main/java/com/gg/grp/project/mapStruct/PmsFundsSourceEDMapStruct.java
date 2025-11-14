package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.model.PmsFundsSourceEntity;
import com.gg.grp.project.model.PmsXmxxEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 14:24
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PmsFundsSourceEDMapStruct extends EntityMapper<PmsFundsSourceEntity, PmsFundsSourceDTO> {
    @Override
    PmsFundsSourceEntity toEntity(PmsFundsSourceDTO dto);

    @Override
    List<PmsFundsSourceEntity> toEntity(List<PmsFundsSourceDTO> dtos);

    @Override
    PmsFundsSourceDTO toDTO(PmsFundsSourceEntity entity);

    @Override
    List<PmsFundsSourceDTO> toDTO(List<PmsFundsSourceEntity> entitys);
}

