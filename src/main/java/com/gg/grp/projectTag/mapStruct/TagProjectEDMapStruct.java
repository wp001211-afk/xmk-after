package com.gg.grp.projectTag.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.projectTag.dto.TagProjectDTO;
import com.gg.grp.projectTag.model.TagProjectEntity;
import com.gg.grp.projectTag.vo.TagProjectVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/02/25 14:05
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface TagProjectEDMapStruct extends EntityMapper<TagProjectEntity, TagProjectDTO> {


    @Override
    TagProjectEntity toEntity(TagProjectDTO dto);

    @Override
    List<TagProjectEntity> toEntity(List<TagProjectDTO> dtos);

    @Override
    TagProjectDTO toDTO(TagProjectEntity entity);

    @Override
    List<TagProjectDTO> toDTO(List<TagProjectEntity> entitys);
}

