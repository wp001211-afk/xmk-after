package com.gg.grp.contract.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.contract.dto.ContractRecordMlDTO;
import com.gg.grp.contract.dto.ContractRecordQrsxxDTO;
import com.gg.grp.contract.vo.ContractRecordMlVO;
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
public interface ContractRecordDVMapStruct extends DtoMapper<ContractRecordMlDTO, ContractRecordMlVO> {

    @Override
    ContractRecordMlVO toVO(ContractRecordMlDTO dto);

    @Override
    ContractRecordMlDTO toDTO(ContractRecordMlVO vo);

    @Override
    List<ContractRecordMlVO> toVO(List<ContractRecordMlDTO> dtos);

    @Override
    List<ContractRecordMlDTO> toDTO(List<ContractRecordMlVO> vos);
}

