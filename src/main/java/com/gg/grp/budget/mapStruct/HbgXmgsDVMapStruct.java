package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.budget.dto.HbgXmgsDTO;
import com.gg.grp.budget.vo.HbgXmgsVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/07 11:25
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface HbgXmgsDVMapStruct extends DtoMapper<HbgXmgsDTO, HbgXmgsVO> {

    @Override
    HbgXmgsVO toVO(HbgXmgsDTO dto);

    @Override
    HbgXmgsDTO toDTO(HbgXmgsVO vo);

    @Override
    List<HbgXmgsVO> toVO(List<HbgXmgsDTO> dtos);

    @Override
    List<HbgXmgsDTO> toDTO(List<HbgXmgsVO> vos);

}

