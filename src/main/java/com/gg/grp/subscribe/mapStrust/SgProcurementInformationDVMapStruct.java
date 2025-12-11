package com.gg.grp.subscribe.mapStrust;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.subscribe.dto.SgProcurementInformationDTO;
import com.gg.grp.subscribe.vo.SgProcurementInformationVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/10 8:42
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface SgProcurementInformationDVMapStruct extends DtoMapper<SgProcurementInformationDTO, SgProcurementInformationVO> {

    @Override
    SgProcurementInformationVO toVO(SgProcurementInformationDTO dto);

    @Override
    SgProcurementInformationDTO toDTO(SgProcurementInformationVO vo);

    @Override
    List<SgProcurementInformationVO> toVO(List<SgProcurementInformationDTO> dtos);

    @Override
    List<SgProcurementInformationDTO> toDTO(List<SgProcurementInformationVO> vos);

}

