package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.project.dto.PmsXmylxDTO;
import com.gg.grp.project.vo.PmsXmylxVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * 项目预立项DTO-VO转换器
 * @author: shan
 * @createTime: 2025/11/14
 * @description: 项目预立项DTO和VO之间的转换
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PmsXmylxDVMapStruct extends DtoMapper<PmsXmylxDTO, PmsXmylxVO> {
    @Override
    @Mapping(target = "gsdm", ignore = true)
    @Mapping(target = "kjnd", ignore = true)
    @Mapping(target = "createPeopleId", ignore = true)
    @Mapping(target = "createPeopleName", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "updatePeopleId", ignore = true)
    @Mapping(target = "updatePeopleName", ignore = true)
    @Mapping(target = "updateTime", ignore = true)
    @Mapping(target = "delPeopleId", ignore = true)
    @Mapping(target = "delPeopleName", ignore = true)
    @Mapping(target = "delTime", ignore = true)
    @Mapping(target = "del", ignore = true)
    PmsXmylxDTO toDTO(PmsXmylxVO vo);

    @Override
    List<PmsXmylxDTO> toDTO(List<PmsXmylxVO> vos);

    @Override
    PmsXmylxVO toVO(PmsXmylxDTO dto);

    @Override
    List<PmsXmylxVO> toVO(List<PmsXmylxDTO> dtos);
}




