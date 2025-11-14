package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.model.PmsFundsSourceEntity;
import com.gg.grp.project.model.PmsGroupMemberEntity;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 14:27
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PmsGroupMemberEDMapStruct extends EntityMapper<PmsGroupMemberEntity, PmsGroupMemberDTO> {
    @Override
    PmsGroupMemberEntity toEntity(PmsGroupMemberDTO dto);

    @Override
    List<PmsGroupMemberEntity> toEntity(List<PmsGroupMemberDTO> dtos);

    @Override
    PmsGroupMemberDTO toDTO(PmsGroupMemberEntity entity);

    @Override
    List<PmsGroupMemberDTO> toDTO(List<PmsGroupMemberEntity> entitys);
}

