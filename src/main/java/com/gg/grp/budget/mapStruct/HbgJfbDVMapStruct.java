package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.budget.dto.HbgJfbDTO;
import com.gg.grp.budget.vo.HbgJfbVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/07 11:24
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface HbgJfbDVMapStruct extends DtoMapper<HbgJfbDTO, HbgJfbVO> {

    @Override
    HbgJfbVO toVO(HbgJfbDTO dto);

    @Override
    HbgJfbDTO toDTO(HbgJfbVO vo);

    @Override
    List<HbgJfbVO> toVO(List<HbgJfbDTO> dtos);

    @Override
    List<HbgJfbDTO> toDTO(List<HbgJfbVO> vos);

}

