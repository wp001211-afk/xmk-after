package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.budget.dto.HbgXmmlDTO;
import com.gg.grp.budget.vo.HbgXmmlVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/07 11:23
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface HbgXmmlDVMapStruct extends DtoMapper<HbgXmmlDTO, HbgXmmlVO> {

    @Override
    @Mapping(target = "state",source = "shzt")
    HbgXmmlVO toVO(HbgXmmlDTO dto);

    @Override
    HbgXmmlDTO toDTO(HbgXmmlVO vo);

    @Override
    List<HbgXmmlVO> toVO(List<HbgXmmlDTO> dtos);

    @Override
    List<HbgXmmlDTO> toDTO(List<HbgXmmlVO> vos);

}

