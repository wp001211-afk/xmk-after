package com.gg.grp.contract.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.contract.dto.ContractRecordQrsxxDTO;
import com.gg.grp.contract.vo.ContractRecordQrsxxVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/18 19:37
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ContractRecordQrsxxDVMapStruct extends DtoMapper<ContractRecordQrsxxDTO, ContractRecordQrsxxVO> {

    @Override
    ContractRecordQrsxxVO toVO(ContractRecordQrsxxDTO dto);

    @Override
    ContractRecordQrsxxDTO toDTO(ContractRecordQrsxxVO vo);

    @Override
    List<ContractRecordQrsxxVO> toVO(List<ContractRecordQrsxxDTO> dtos);

    @Override
    List<ContractRecordQrsxxDTO> toDTO(List<ContractRecordQrsxxVO> vos);
}

