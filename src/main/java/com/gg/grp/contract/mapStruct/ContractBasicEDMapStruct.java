package com.gg.grp.contract.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.contract.dto.ContractBasicDTO;
import com.gg.grp.contract.model.ContractBasicEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/26 10:09
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ContractBasicEDMapStruct extends EntityMapper<ContractBasicEntity, ContractBasicDTO> {

    @Override
    ContractBasicDTO toDTO(ContractBasicEntity entity);

    @Override
    ContractBasicEntity toEntity(ContractBasicDTO dto);

    @Override
    List<ContractBasicDTO> toDTO(List<ContractBasicEntity> entityList);


    @Override
    List<ContractBasicEntity> toEntity(List<ContractBasicDTO> dtoList);

}

