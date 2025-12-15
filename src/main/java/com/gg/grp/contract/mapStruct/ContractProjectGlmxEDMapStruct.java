package com.gg.grp.contract.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.contract.dto.ContractProjectGlmxDTO;
import com.gg.grp.contract.model.ContractProjectGlmxEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/14 14:57
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ContractProjectGlmxEDMapStruct extends EntityMapper<ContractProjectGlmxEntity, ContractProjectGlmxDTO> {


    @Override
    ContractProjectGlmxEntity toEntity(ContractProjectGlmxDTO dto);

    @Override
    ContractProjectGlmxDTO toDTO(ContractProjectGlmxEntity entity);

    @Override
    List<ContractProjectGlmxEntity> toEntity(List<ContractProjectGlmxDTO> dtos);

    @Override
    List<ContractProjectGlmxDTO> toDTO(List<ContractProjectGlmxEntity> entities);

}

