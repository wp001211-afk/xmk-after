package com.gg.grp.projectLife.mapStruct;

import com.gg.grp.projectLife.model.pojo.ProjectConfig;
import com.gg.grp.projectLife.model.dto.ProjectConfigDTO;
import com.gg.grp.projectLife.model.vo.ProjectConfigVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectConfigMapStruct {
    
    ProjectConfigMapStruct INSTANCE = Mappers.getMapper(ProjectConfigMapStruct.class);
    
    // Entity to DTO
    ProjectConfigDTO toDTO(ProjectConfig projectConfig);
    
    // DTO to Entity
    ProjectConfig toEntity(ProjectConfigDTO projectConfigDTO);
    
    // Entity to VO
    ProjectConfigVO toVO(ProjectConfig projectConfig);
    
    // VO to Entity
    ProjectConfig toEntity(ProjectConfigVO projectConfigVO);
    
    // DTO to VO
    ProjectConfigVO toVO(ProjectConfigDTO projectConfigDTO);
    
    // VO to DTO
    ProjectConfigDTO toDTO(ProjectConfigVO projectConfigVO);
    
    // List conversions
    List<ProjectConfigDTO> toDTOList(List<ProjectConfig> projectConfigList);
    List<ProjectConfig> toEntityList(List<ProjectConfigDTO> projectConfigDTOList);
    List<ProjectConfigVO> toVOList(List<ProjectConfig> projectConfigList);
    List<ProjectConfig> toEntityListFromVO(List<ProjectConfigVO> projectConfigVOList);
    List<ProjectConfigVO> toVOListFromDTO(List<ProjectConfigDTO> projectConfigDTOList);
    List<ProjectConfigDTO> toDTOListFromVO(List<ProjectConfigVO> projectConfigVOList);
}
