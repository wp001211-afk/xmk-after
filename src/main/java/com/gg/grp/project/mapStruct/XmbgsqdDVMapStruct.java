package com.gg.grp.project.mapStruct;

import com.gg.grp.project.dto.PmsXmbgsqdDTO;
import com.gg.grp.project.vo.PmsXmbgsqdVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * 项目变更申请单 DTO-VO MapStruct
 * @author 123
 */
@Mapper(componentModel = "spring")
public interface XmbgsqdDVMapStruct {

    @Mapping(target = "state", source = "shzt")
    @Mapping(target = "xmState", source = "xmzt")
    PmsXmbgsqdVO toVO(PmsXmbgsqdDTO dto);

    PmsXmbgsqdDTO toDTO(PmsXmbgsqdVO vo);

    List<PmsXmbgsqdVO> toVO(List<PmsXmbgsqdDTO> dtos);
    
    List<PmsXmbgsqdDTO> toDTO(List<PmsXmbgsqdVO> vos);
}

