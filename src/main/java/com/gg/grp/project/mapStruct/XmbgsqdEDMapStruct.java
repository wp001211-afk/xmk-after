package com.gg.grp.project.mapStruct;

import com.gg.grp.project.dto.PmsXmbgsqdDTO;
import com.gg.grp.project.model.PmsXmbgsqdEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * 项目变更申请单 Entity-DTO MapStruct
 */
@Mapper(componentModel = "spring")
public interface XmbgsqdEDMapStruct {
    PmsXmbgsqdDTO toDTO(PmsXmbgsqdEntity entity);
    
    PmsXmbgsqdEntity toEntity(PmsXmbgsqdDTO dto);
    
    List<PmsXmbgsqdDTO> toDTO(List<PmsXmbgsqdEntity> entities);
    
    List<PmsXmbgsqdEntity> toEntity(List<PmsXmbgsqdDTO> dtos);
}

