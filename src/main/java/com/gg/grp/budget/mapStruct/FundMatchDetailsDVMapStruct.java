package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.budget.dto.FundMatchDetailsDTO;
import com.gg.grp.budget.vo.FundMatchDetailsVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/03/27 14:46
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface FundMatchDetailsDVMapStruct extends DtoMapper<FundMatchDetailsDTO, FundMatchDetailsVO> {

    @Override
    FundMatchDetailsVO toVO(FundMatchDetailsDTO dto);

    @Override
    FundMatchDetailsDTO toDTO(FundMatchDetailsVO vo);

    @Override
    List<FundMatchDetailsVO> toVO(List<FundMatchDetailsDTO> dtos);

    @Override
    List<FundMatchDetailsDTO> toDTO(List<FundMatchDetailsVO> vos);

}

