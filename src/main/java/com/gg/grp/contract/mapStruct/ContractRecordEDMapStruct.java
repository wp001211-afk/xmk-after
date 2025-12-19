package com.gg.grp.contract.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.contract.dto.ContractRecordMlDTO;
import com.gg.grp.contract.dto.ContractRecordQrsxxDTO;
import com.gg.grp.contract.model.ContractRecordMlEntity;
import com.gg.grp.contract.model.ContractRecordQrsxxEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/18 19:37
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ContractRecordEDMapStruct extends EntityMapper<ContractRecordMlEntity,ContractRecordMlDTO> {

    @Override
    ContractRecordMlEntity toEntity(ContractRecordMlDTO dto);

    @Override
    ContractRecordMlDTO toDTO(ContractRecordMlEntity entity);

    @Override
    List<ContractRecordMlEntity> toEntity(List<ContractRecordMlDTO> dtos);

    @Override
    List<ContractRecordMlDTO> toDTO(List<ContractRecordMlEntity> entities);
}

