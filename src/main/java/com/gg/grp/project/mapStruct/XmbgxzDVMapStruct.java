package com.gg.grp.project.mapStruct;

import com.gg.grp.project.dto.PmsXmbgxzDTO;
import com.gg.grp.project.vo.PmsXmbgxzVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * 项目变更小组 DTO-VO MapStruct
 */
@Mapper(componentModel = "spring")
public interface XmbgxzDVMapStruct {
    PmsXmbgxzVO toVO(PmsXmbgxzDTO dto);
    
    PmsXmbgxzDTO toDTO(PmsXmbgxzVO vo);
    
    List<PmsXmbgxzVO> toVO(List<PmsXmbgxzDTO> dtos);
    
    List<PmsXmbgxzDTO> toDTO(List<PmsXmbgxzVO> vos);
}

