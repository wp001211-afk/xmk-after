package com.gg.grp.projectTag.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.projectTag.dto.TagProjectDTO;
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
public interface TagProjectDVMapStruct extends DtoMapper<TagProjectDTO, TagProjectVO> {

    @Override
    TagProjectDTO toDTO(TagProjectVO vo);

    @Override
    List<TagProjectDTO> toDTO(List<TagProjectVO> vos);

    @Override
    TagProjectVO toVO(TagProjectDTO dto);

    @Override
    List<TagProjectVO> toVO(List<TagProjectDTO> dtos);

}

