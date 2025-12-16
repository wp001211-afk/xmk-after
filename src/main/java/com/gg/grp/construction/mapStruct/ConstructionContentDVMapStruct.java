package com.gg.grp.construction.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.construction.dto.ConstructionContentDTO;
import com.gg.grp.construction.model.ConstructionContentEntity;
import com.gg.grp.construction.vo.ConstructionContentVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 11:09
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ConstructionContentDVMapStruct extends DtoMapper<ConstructionContentDTO, ConstructionContentVO> {

    @Override
    ConstructionContentVO toVO(ConstructionContentDTO dto);

    @Override
    ConstructionContentDTO toDTO(ConstructionContentVO vo);

    @Override
    List<ConstructionContentVO> toVO(List<ConstructionContentDTO> dtos);

    @Override
    List<ConstructionContentDTO> toDTO(List<ConstructionContentVO> vos);

}

