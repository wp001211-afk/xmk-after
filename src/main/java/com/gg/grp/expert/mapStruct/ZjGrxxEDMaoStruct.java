package com.gg.grp.expert.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.expert.dto.ZjGrxxDTO;
import com.gg.grp.expert.model.ZjGrxxEntity;
import com.gg.grp.expert.vo.ZjGrxxVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/11 10:19
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ZjGrxxEDMaoStruct  extends EntityMapper<ZjGrxxEntity, ZjGrxxDTO> {
    @Override
    ZjGrxxEntity toEntity(ZjGrxxDTO dto);

    @Override
    List<ZjGrxxEntity> toEntity(List<ZjGrxxDTO> dtos);

    @Override
    ZjGrxxDTO toDTO(ZjGrxxEntity entity);

    @Override
    List<ZjGrxxDTO> toDTO(List<ZjGrxxEntity> entitys);


}

