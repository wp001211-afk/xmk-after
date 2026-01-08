package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.budget.dto.HbgXmgsDTO;
import com.gg.grp.budget.model.HbgXmgsEntity;
import com.gg.grp.budget.vo.HbgXmgsVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/07 11:26
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface HbgXmgsEDMapStruct extends EntityMapper<HbgXmgsEntity, HbgXmgsDTO> {


    @Override
    HbgXmgsEntity toEntity(HbgXmgsDTO vo);

    @Override
    HbgXmgsDTO toDTO(HbgXmgsEntity entity);

    @Override
    List<HbgXmgsEntity> toEntity(List<HbgXmgsDTO> vos);

    @Override
    List<HbgXmgsDTO> toDTO(List<HbgXmgsEntity> entities);
}

