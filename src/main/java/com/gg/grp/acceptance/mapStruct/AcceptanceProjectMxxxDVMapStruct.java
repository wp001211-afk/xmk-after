package com.gg.grp.acceptance.mapStruct;

import com.gg.grp.acceptance.dto.AcceptanceProjectMxxxDTO;
import com.gg.grp.acceptance.vo.AcceptanceProjectMxxxVO;
import com.gg.grp.base.common.mapStruct.DtoMapper;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/30 11:48
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceProjectMxxxDVMapStruct extends DtoMapper<AcceptanceProjectMxxxDTO, AcceptanceProjectMxxxVO> {

    @Override
    AcceptanceProjectMxxxVO toVO(AcceptanceProjectMxxxDTO dto);

    @Override
    AcceptanceProjectMxxxDTO toDTO(AcceptanceProjectMxxxVO vo);

    @Override
    List<AcceptanceProjectMxxxVO> toVO(List<AcceptanceProjectMxxxDTO> dtos);

    @Override
    List<AcceptanceProjectMxxxDTO> toDTO(List<AcceptanceProjectMxxxVO> vos);



}

