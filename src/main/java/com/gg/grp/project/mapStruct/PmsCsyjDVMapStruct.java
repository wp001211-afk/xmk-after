package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.project.dto.PmsCsyjDTO;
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
public interface PmsCsyjDVMapStruct extends DtoMapper<PmsCsyjDTO, PmsCsyjVO> {


    @Override
    PmsCsyjDTO toDTO(PmsCsyjVO vo);

    @Override
    List<PmsCsyjDTO> toDTO(List<PmsCsyjVO> vos);

    @Override
    PmsCsyjVO toVO(PmsCsyjDTO dto);

    @Override
    List<PmsCsyjVO> toVO(List<PmsCsyjDTO> dtos);

}

