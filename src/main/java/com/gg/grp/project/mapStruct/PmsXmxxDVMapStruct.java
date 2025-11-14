package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.expert.dto.ZjGrxxDTO;
import com.gg.grp.expert.vo.ZjGrxxVO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.vo.PmsXmxxVO;
import org.mapstruct.MapMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.lang.annotation.Target;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 14:21
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PmsXmxxDVMapStruct extends DtoMapper<PmsXmxxDTO, PmsXmxxVO> {
    @Override
    PmsXmxxDTO toDTO(PmsXmxxVO vo);

    @Override
    List<PmsXmxxDTO> toDTO(List<PmsXmxxVO> vos);

    @Override
    @Mapping(target = "state",source = "shzt")
    @Mapping(target = "lcState",source = "lczt")
    PmsXmxxVO toVO(PmsXmxxDTO dto);

    @Override
    List<PmsXmxxVO> toVO(List<PmsXmxxDTO> dtos);
}

