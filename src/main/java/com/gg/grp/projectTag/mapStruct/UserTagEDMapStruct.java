package com.gg.grp.projectTag.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.projectTag.dto.UserTagDTO;
import com.gg.grp.projectTag.model.UserTagEntity;
import com.gg.grp.projectTag.vo.UserTagVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/02/25 14:06
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface UserTagEDMapStruct extends EntityMapper<UserTagEntity, UserTagDTO> {


    @Override
    UserTagEntity toEntity(UserTagDTO dto);

    @Override
    List<UserTagEntity> toEntity(List<UserTagDTO> dtos);

    @Override
    UserTagDTO toDTO(UserTagEntity entity);

    @Override
    List<UserTagDTO> toDTO(List<UserTagEntity> entitys);

}

