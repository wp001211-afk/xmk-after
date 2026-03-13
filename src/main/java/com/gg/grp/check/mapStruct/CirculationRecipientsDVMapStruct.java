package com.gg.grp.check.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.check.dto.CirculationRecipientsDTO;
import com.gg.grp.check.vo.CirculationRecipientsVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/03/06 11:16
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface CirculationRecipientsDVMapStruct extends DtoMapper<CirculationRecipientsDTO, CirculationRecipientsVO> {

    @Override
    CirculationRecipientsVO toVO(CirculationRecipientsDTO dto);

    @Override
    CirculationRecipientsDTO toDTO(CirculationRecipientsVO vo);

    @Override
    List<CirculationRecipientsVO> toVO(List<CirculationRecipientsDTO> dtos);

    @Override
    List<CirculationRecipientsDTO> toDTO(List<CirculationRecipientsVO> vos);
}

