package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.project.dto.ProjectChangeDTO;
import com.gg.grp.project.vo.ProjectChangeVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/05 10:34
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ProjectChangeDVMapStruct extends DtoMapper<ProjectChangeDTO, ProjectChangeVO> {
    @Override
    ProjectChangeDTO toDTO(ProjectChangeVO vo);

    @Override
    List<ProjectChangeDTO> toDTO(List<ProjectChangeVO> vos);

    @Override
    @Mapping(target = "state",source = "shzt")
    ProjectChangeVO toVO(ProjectChangeDTO dto);

    @Override
    List<ProjectChangeVO> toVO(List<ProjectChangeDTO> dtos);
}

