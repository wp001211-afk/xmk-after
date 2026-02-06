package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.budget.dto.YssqMlDTO;
import com.gg.grp.budget.model.YssqMlEntity;
import com.gg.grp.budget.vo.YssqMlVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/02/05 9:17
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface YssqMlEDMapStruct extends EntityMapper<YssqMlEntity, YssqMlDTO> {


    @Override
    YssqMlDTO toDTO(YssqMlEntity entity);

    @Override
    YssqMlEntity toEntity(YssqMlDTO dto);

    @Override
    List<YssqMlDTO> toDTO(List<YssqMlEntity> entities);

    @Override
    List<YssqMlEntity> toEntity(List<YssqMlDTO> dtos);

}
