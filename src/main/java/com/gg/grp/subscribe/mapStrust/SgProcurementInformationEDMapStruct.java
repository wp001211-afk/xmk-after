package com.gg.grp.subscribe.mapStrust;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.subscribe.dto.SgProcurementInformationDTO;
import com.gg.grp.subscribe.model.SgProcurementInformationEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/10 8:42
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface SgProcurementInformationEDMapStruct extends EntityMapper<SgProcurementInformationEntity, SgProcurementInformationDTO> {

    @Override
    SgProcurementInformationDTO toDTO(SgProcurementInformationEntity entity);

    @Override
    SgProcurementInformationEntity toEntity(SgProcurementInformationDTO dto);

    @Override
    List<SgProcurementInformationDTO> toDTO(List<SgProcurementInformationEntity> entityList);

    @Override
    List<SgProcurementInformationEntity> toEntity(List<SgProcurementInformationDTO> dtoList);

}

