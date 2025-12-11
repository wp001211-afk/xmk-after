package com.gg.grp.projectLife.mapStruct;

import com.gg.grp.projectLife.model.pojo.ProjectNodeConfig;
import com.gg.grp.projectLife.model.dto.ProjectNodeConfigDTO;
import com.gg.grp.projectLife.model.vo.ProjectNodeConfigVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectNodeConfigMapStruct {
    
    ProjectNodeConfigMapStruct INSTANCE = Mappers.getMapper(ProjectNodeConfigMapStruct.class);
    
    // Entity to DTO
    ProjectNodeConfigDTO toDTO(ProjectNodeConfig projectNodeConfig);
    
    // DTO to Entity
    ProjectNodeConfig toEntity(ProjectNodeConfigDTO projectNodeConfigDTO);
    
    // Entity to VO
    ProjectNodeConfigVO toVO(ProjectNodeConfig projectNodeConfig);
    
    // VO to Entity
    ProjectNodeConfig toEntity(ProjectNodeConfigVO projectNodeConfigVO);
    
    // DTO to VO
    ProjectNodeConfigVO toVO(ProjectNodeConfigDTO projectNodeConfigDTO);
    
    // VO to DTO
    ProjectNodeConfigDTO toDTO(ProjectNodeConfigVO projectNodeConfigVO);
    
    // List conversions
    List<ProjectNodeConfigDTO> toDTOList(List<ProjectNodeConfig> projectNodeConfigList);
    List<ProjectNodeConfig> toEntityList(List<ProjectNodeConfigDTO> projectNodeConfigDTOList);
    List<ProjectNodeConfigVO> toVOList(List<ProjectNodeConfig> projectNodeConfigList);
    List<ProjectNodeConfig> toEntityListFromVO(List<ProjectNodeConfigVO> projectNodeConfigVOList);
    List<ProjectNodeConfigVO> toVOListFromDTO(List<ProjectNodeConfigDTO> projectNodeConfigDTOList);
    List<ProjectNodeConfigDTO> toDTOListFromVO(List<ProjectNodeConfigVO> projectNodeConfigVOList);
}
