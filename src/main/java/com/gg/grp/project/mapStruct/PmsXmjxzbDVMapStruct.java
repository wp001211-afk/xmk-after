package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.project.dto.PmsXmjxzbDTO;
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
public interface PmsXmjxzbDVMapStruct extends DtoMapper<PmsXmjxzbDTO, PmsXmjxzbVO> {

    @Override
    PmsXmjxzbDTO toDTO(PmsXmjxzbVO vo);

    @Override
    List<PmsXmjxzbDTO> toDTO(List<PmsXmjxzbVO> vos);

    @Override
    PmsXmjxzbVO toVO(PmsXmjxzbDTO dto);

    @Override
    List<PmsXmjxzbVO> toVO(List<PmsXmjxzbDTO> dtos);

}

