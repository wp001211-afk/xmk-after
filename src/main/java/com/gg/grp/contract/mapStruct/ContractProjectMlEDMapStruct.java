package com.gg.grp.contract.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.contract.dto.ContractProjectMlDTO;
import com.gg.grp.contract.model.ContractProjectMlEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/14 14:57
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ContractProjectMlEDMapStruct extends EntityMapper<ContractProjectMlEntity, ContractProjectMlDTO> {


    @Override
    ContractProjectMlEntity toEntity(ContractProjectMlDTO dto);

    @Override
    ContractProjectMlDTO toDTO(ContractProjectMlEntity entity);

    @Override
    List<ContractProjectMlEntity> toEntity(List<ContractProjectMlDTO> dtos);

    @Override
    List<ContractProjectMlDTO> toDTO(List<ContractProjectMlEntity> entities);


}


