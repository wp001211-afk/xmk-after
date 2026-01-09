package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.project.dto.PmsXmjxzbDTO;
import com.gg.grp.project.model.PmsXmjxzbEntity;
import com.gg.grp.project.vo.PmsXmjxzbVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/08 19:44
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PmsXmjxzbEDMapStruct extends EntityMapper<PmsXmjxzbEntity,PmsXmjxzbDTO> {

    @Override
    PmsXmjxzbEntity toEntity(PmsXmjxzbDTO dto);

    @Override
    PmsXmjxzbDTO toDTO(PmsXmjxzbEntity entity);

    @Override
    List<PmsXmjxzbEntity> toEntity(List<PmsXmjxzbDTO> dtos);

    @Override
    List<PmsXmjxzbDTO> toDTO(List<PmsXmjxzbEntity> entities);

}

