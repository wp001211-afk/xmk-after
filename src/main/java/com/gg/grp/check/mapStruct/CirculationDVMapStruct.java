package com.gg.grp.check.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.check.dto.CirculationDTO;
import com.gg.grp.check.model.CirculationEntity;
import com.gg.grp.check.vo.CirculationVO;
import com.gg.grp.construction.dto.ConstructionContentDTO;
import com.gg.grp.construction.vo.ConstructionContentVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/03/06 11:16
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface CirculationDVMapStruct extends DtoMapper<CirculationDTO, CirculationVO> {

    @Override
    CirculationVO toVO(CirculationDTO dto);

    @Override
    CirculationDTO toDTO(CirculationVO vo);

    @Override
    List<CirculationVO> toVO(List<CirculationDTO> dtos);

    @Override
    List<CirculationDTO> toDTO(List<CirculationVO> vos);

}

