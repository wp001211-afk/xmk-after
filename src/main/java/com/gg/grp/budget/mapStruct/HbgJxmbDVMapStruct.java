package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.budget.dto.HbgJxmbDTO;
import com.gg.grp.budget.vo.HbgJxmbVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/07 11:25
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface HbgJxmbDVMapStruct extends DtoMapper<HbgJxmbDTO, HbgJxmbVO> {

    @Override
    HbgJxmbVO toVO(HbgJxmbDTO dto);

    @Override
    HbgJxmbDTO toDTO(HbgJxmbVO vo);

    @Override
    List<HbgJxmbVO> toVO(List<HbgJxmbDTO> dtos);

    @Override
    List<HbgJxmbDTO> toDTO(List<HbgJxmbVO> vos);
}

