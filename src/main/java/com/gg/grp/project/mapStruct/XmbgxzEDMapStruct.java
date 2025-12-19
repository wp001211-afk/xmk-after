package com.gg.grp.project.mapStruct;

import com.gg.grp.project.dto.PmsXmbgxzDTO;
import com.gg.grp.project.model.PmsXmbgxzEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * 项目变更小组 Entity-DTO MapStruct
 */
@Mapper(componentModel = "spring")
public interface XmbgxzEDMapStruct {
    PmsXmbgxzDTO toDTO(PmsXmbgxzEntity entity);
    
    PmsXmbgxzEntity toEntity(PmsXmbgxzDTO dto);
    
    List<PmsXmbgxzDTO> toDTO(List<PmsXmbgxzEntity> entities);
    
    List<PmsXmbgxzEntity> toEntity(List<PmsXmbgxzDTO> dtos);
}

