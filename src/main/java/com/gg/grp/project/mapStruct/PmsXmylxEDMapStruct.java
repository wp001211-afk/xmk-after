package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.project.dto.PmsXmylxDTO;
import com.gg.grp.project.model.PmsXmylxEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * 项目预立项Entity-DTO转换器
 * @author: shan
 * @createTime: 2025/11/14
 * @description: 项目预立项Entity和DTO之间的转换
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PmsXmylxEDMapStruct extends EntityMapper<PmsXmylxEntity, PmsXmylxDTO> {
    @Override
    PmsXmylxEntity toEntity(PmsXmylxDTO dto);

    @Override
    List<PmsXmylxEntity> toEntity(List<PmsXmylxDTO> dtos);

    @Override
    PmsXmylxDTO toDTO(PmsXmylxEntity entity);

    @Override
    List<PmsXmylxDTO> toDTO(List<PmsXmylxEntity> entitys);
}










