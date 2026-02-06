package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.budget.dto.YssqZjysmxDTO;
import com.gg.grp.budget.model.YssqZjysmxEntity;
import com.gg.grp.subscribe.dto.SgZjysmxDTO;
import com.gg.grp.subscribe.model.SgZjysmxEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/10 8:43
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface YssqZjysmxEDMapStrcut extends EntityMapper<YssqZjysmxEntity, YssqZjysmxDTO> {

    @Override
    YssqZjysmxEntity toEntity(YssqZjysmxDTO dto);

    @Override
    YssqZjysmxDTO toDTO(YssqZjysmxEntity entity);

    @Override
    List<YssqZjysmxEntity> toEntity(List<YssqZjysmxDTO> dtos);

    @Override
    List<YssqZjysmxDTO> toDTO(List<YssqZjysmxEntity> entities);

}

