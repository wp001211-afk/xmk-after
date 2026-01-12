package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.budget.dto.HbgYsjxzbDTO;
import com.gg.grp.budget.vo.HbgYsjxzbVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/07 11:26
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface HbgYsjxzbDVMapStruct extends DtoMapper<HbgYsjxzbDTO, HbgYsjxzbVO> {

    @Override
    HbgYsjxzbVO toVO(HbgYsjxzbDTO dto);

    @Override
    HbgYsjxzbDTO toDTO(HbgYsjxzbVO vo);

    @Override
    List<HbgYsjxzbVO> toVO(List<HbgYsjxzbDTO> dtos);

    @Override
    List<HbgYsjxzbDTO> toDTO(List<HbgYsjxzbVO> vos);
}

