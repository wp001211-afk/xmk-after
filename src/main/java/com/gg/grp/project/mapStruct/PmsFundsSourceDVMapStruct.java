package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.vo.PmsFundsSourceVO;
import com.gg.grp.project.vo.PmsXmxxVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 14:24
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PmsFundsSourceDVMapStruct extends DtoMapper<PmsFundsSourceDTO, PmsFundsSourceVO> {
    @Override
    PmsFundsSourceDTO toDTO(PmsFundsSourceVO vo);

    @Override
    List<PmsFundsSourceDTO> toDTO(List<PmsFundsSourceVO> vos);

    @Override
    PmsFundsSourceVO toVO(PmsFundsSourceDTO dto);

    @Override
    List<PmsFundsSourceVO> toVO(List<PmsFundsSourceDTO> dtos);
}

