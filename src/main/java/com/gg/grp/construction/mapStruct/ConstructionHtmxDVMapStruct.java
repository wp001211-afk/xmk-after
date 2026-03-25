package com.gg.grp.construction.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.construction.dto.ConstructionHtmxDTO;
import com.gg.grp.construction.model.ConstructionHtmxEntity;
import com.gg.grp.construction.vo.ConstructionHtmxVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/03/24 9:00
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ConstructionHtmxDVMapStruct extends DtoMapper<ConstructionHtmxDTO, ConstructionHtmxVO> {

    @Override
    ConstructionHtmxVO toVO(ConstructionHtmxDTO dto);

    @Override
    ConstructionHtmxDTO toDTO(ConstructionHtmxVO vo);

    @Override
    List<ConstructionHtmxVO> toVO(List<ConstructionHtmxDTO> dtos);

    @Override
    List<ConstructionHtmxDTO> toDTO(List<ConstructionHtmxVO> vos);
}

