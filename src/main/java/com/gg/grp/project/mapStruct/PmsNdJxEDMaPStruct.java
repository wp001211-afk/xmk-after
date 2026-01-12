package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.budget.dto.HbgJxmbDTO;
import com.gg.grp.budget.vo.HbgJxmbVO;
import com.gg.grp.project.dto.PmsNdJxDTO;
import com.gg.grp.project.model.PmsNdjxEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/08 19:44
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PmsNdJxEDMaPStruct extends EntityMapper<PmsNdjxEntity, PmsNdJxDTO> {

    @Override
    PmsNdjxEntity toEntity(PmsNdJxDTO dto);

    @Override
    List<PmsNdjxEntity> toEntity(List<PmsNdJxDTO> dtos);

    @Override
    PmsNdJxDTO toDTO(PmsNdjxEntity dto);

    @Override
    List<PmsNdJxDTO> toDTO(List<PmsNdjxEntity> dtos);

}

