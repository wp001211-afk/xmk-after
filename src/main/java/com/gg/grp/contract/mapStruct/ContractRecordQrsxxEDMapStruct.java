package com.gg.grp.contract.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.contract.dto.ContractRecordQrsxxDTO;
import com.gg.grp.contract.model.ContractRecordQrsxxEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/18 19:38
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ContractRecordQrsxxEDMapStruct extends EntityMapper< ContractRecordQrsxxEntity,ContractRecordQrsxxDTO> {

    @Override
    ContractRecordQrsxxEntity toEntity(ContractRecordQrsxxDTO dto);

    @Override
    ContractRecordQrsxxDTO toDTO(ContractRecordQrsxxEntity entity);

    @Override
    List<ContractRecordQrsxxEntity> toEntity(List<ContractRecordQrsxxDTO> dtos);

    @Override
    List<ContractRecordQrsxxDTO> toDTO(List<ContractRecordQrsxxEntity> entities);


}

