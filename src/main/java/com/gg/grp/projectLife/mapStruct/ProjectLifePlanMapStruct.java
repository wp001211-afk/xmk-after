package com.gg.grp.projectLife.mapStruct;

import com.gg.grp.projectLife.model.pojo.ProjectLifePlan;
import com.gg.grp.projectLife.model.dto.ProjectLifePlanDTO;
import com.gg.grp.projectLife.model.vo.ProjectLifePlanVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectLifePlanMapStruct {
    
    ProjectLifePlanMapStruct INSTANCE = Mappers.getMapper(ProjectLifePlanMapStruct.class);
    
    // Entity to DTO
    ProjectLifePlanDTO toDTO(ProjectLifePlan projectLifePlan);
    
    // DTO to Entity
    ProjectLifePlan toEntity(ProjectLifePlanDTO projectLifePlanDTO);
    
    // Entity to VO
    ProjectLifePlanVO toVO(ProjectLifePlan projectLifePlan);
    
    // VO to Entity
    ProjectLifePlan toEntity(ProjectLifePlanVO projectLifePlanVO);
    
    // DTO to VO
    ProjectLifePlanVO toVO(ProjectLifePlanDTO projectLifePlanDTO);
    
    // VO to DTO
    ProjectLifePlanDTO toDTO(ProjectLifePlanVO projectLifePlanVO);
    
    // List conversions
    List<ProjectLifePlanDTO> toDTOList(List<ProjectLifePlan> projectLifePlanList);
    List<ProjectLifePlan> toEntityList(List<ProjectLifePlanDTO> projectLifePlanDTOList);
    List<ProjectLifePlanVO> toVOList(List<ProjectLifePlan> projectLifePlanList);
    List<ProjectLifePlan> toEntityListFromVO(List<ProjectLifePlanVO> projectLifePlanVOList);
    List<ProjectLifePlanVO> toVOListFromDTO(List<ProjectLifePlanDTO> projectLifePlanDTOList);
    List<ProjectLifePlanDTO> toDTOListFromVO(List<ProjectLifePlanVO> projectLifePlanVOList);
}
