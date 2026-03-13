package com.gg.grp.check.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.check.dto.CirculationRecipientsDTO;
import com.gg.grp.check.model.CirculationRecipientsEntity;
import com.gg.grp.check.vo.CirculationRecipientsVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/03/06 11:17
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface CirculationRecipientsEDMapStruct extends EntityMapper<CirculationRecipientsEntity, CirculationRecipientsDTO> {

    @Override
    CirculationRecipientsDTO toDTO(CirculationRecipientsEntity entity);

    @Override
    CirculationRecipientsEntity toEntity(CirculationRecipientsDTO dto);

    @Override
    List<CirculationRecipientsDTO> toDTO(List<CirculationRecipientsEntity> entities);

    @Override
    List<CirculationRecipientsEntity> toEntity(List<CirculationRecipientsDTO> dtos);

}
