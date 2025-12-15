package com.gg.grp.contract.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.contract.dto.ContractProjectMlDTO;
import com.gg.grp.contract.vo.ContractProjectMlVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/14 14:56
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ContractProjectMlDVMapStruct extends DtoMapper<ContractProjectMlDTO, ContractProjectMlVO> {

    @Override
    ContractProjectMlVO toVO(ContractProjectMlDTO dto);

    @Override
    ContractProjectMlDTO toDTO(ContractProjectMlVO vo);

    @Override
    List<ContractProjectMlVO> toVO(List<ContractProjectMlDTO> dtos);

    @Override
    List<ContractProjectMlDTO> toDTO(List<ContractProjectMlVO> vos);


}

