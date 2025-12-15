package com.gg.grp.contract.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.contract.dto.ContractProjectGlmxDTO;
import com.gg.grp.contract.vo.ContractProjectGlmxVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/14 14:57
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ContractProjectGlmxDVMapStruct extends DtoMapper<ContractProjectGlmxDTO, ContractProjectGlmxVO> {

    @Override
    ContractProjectGlmxVO toVO(ContractProjectGlmxDTO dto);

    @Override
    ContractProjectGlmxDTO toDTO(ContractProjectGlmxVO vo);

    @Override
    List<ContractProjectGlmxVO> toVO(List<ContractProjectGlmxDTO> dtos);

    @Override
    List<ContractProjectGlmxDTO> toDTO(List<ContractProjectGlmxVO> vos);


}


