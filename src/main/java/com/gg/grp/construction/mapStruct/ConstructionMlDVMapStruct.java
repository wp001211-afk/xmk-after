package com.gg.grp.construction.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.construction.dto.ConstructionMlDTO;
import com.gg.grp.construction.vo.ConstructionMlVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 11:07
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ConstructionMlDVMapStruct extends DtoMapper<ConstructionMlDTO,ConstructionMlVO> {

    @Override
    @Mapping(target = "state",source = "shzt")
    ConstructionMlVO toVO(ConstructionMlDTO dto);

    @Override
    ConstructionMlDTO toDTO(ConstructionMlVO vo);

    @Override
    List<ConstructionMlVO> toVO(List<ConstructionMlDTO> dtos);

    @Override
    List<ConstructionMlDTO> toDTO(List<ConstructionMlVO> vos);

}
