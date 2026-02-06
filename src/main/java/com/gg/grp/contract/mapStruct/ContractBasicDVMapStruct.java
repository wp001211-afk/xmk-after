package com.gg.grp.contract.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.contract.dto.ContractBasicDTO;
import com.gg.grp.contract.vo.ContractBasicVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/26 10:09
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ContractBasicDVMapStruct extends DtoMapper<ContractBasicDTO, ContractBasicVO> {
    @Override
    ContractBasicVO toVO(ContractBasicDTO dto);

    @Override
    ContractBasicDTO toDTO(ContractBasicVO vo);

    @Override
    List<ContractBasicVO> toVO(List<ContractBasicDTO> dtos);

    @Override
    List<ContractBasicDTO> toDTO(List<ContractBasicVO> vos);
}

