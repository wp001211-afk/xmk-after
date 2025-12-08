package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.project.dto.ProjectFileChangeDTO;
import com.gg.grp.project.vo.ProjectFileChangeVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/06 9:56
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ProjectFileChangeDVMapStruct extends DtoMapper<ProjectFileChangeDTO, ProjectFileChangeVO> {

    @Override
    ProjectFileChangeDTO toDTO(ProjectFileChangeVO vo);

    @Override
    List<ProjectFileChangeDTO> toDTO(List<ProjectFileChangeVO> vos);

    @Override
    ProjectFileChangeVO toVO(ProjectFileChangeDTO dto);

    @Override
    List<ProjectFileChangeVO> toVO(List<ProjectFileChangeDTO> dtos);

}

