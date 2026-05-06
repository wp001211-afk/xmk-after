package com.gg.grp.acceptance.mapStruct;

import com.gg.grp.acceptance.dto.AcceptanceAdvanceApplyHtmxDTO;
import com.gg.grp.acceptance.vo.AcceptanceAdvanceApplyHtmxVO;
import com.gg.grp.base.common.mapStruct.DtoMapper;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/04/17 18:30
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceAdvanceApplyHtmxDVMapStruct extends DtoMapper<AcceptanceAdvanceApplyHtmxDTO, AcceptanceAdvanceApplyHtmxVO> {

    @Override
    AcceptanceAdvanceApplyHtmxVO toVO(AcceptanceAdvanceApplyHtmxDTO dto);

    @Override
    AcceptanceAdvanceApplyHtmxDTO toDTO(AcceptanceAdvanceApplyHtmxVO vo);

    @Override
    List<AcceptanceAdvanceApplyHtmxVO> toVO(List<AcceptanceAdvanceApplyHtmxDTO> dtos);

    @Override
    List<AcceptanceAdvanceApplyHtmxDTO> toDTO(List<AcceptanceAdvanceApplyHtmxVO> vos);
}
