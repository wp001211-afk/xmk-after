package com.gg.grp.projectTag.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.projectTag.dto.UserTagDTO;
import com.gg.grp.projectTag.vo.UserTagVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/02/25 14:05
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface UserTagDVMapStruct extends DtoMapper<UserTagDTO,UserTagVO> {

    @Override
    UserTagDTO toDTO(UserTagVO vo);

    @Override
    List<UserTagDTO> toDTO(List<UserTagVO> vos);

    @Override
    UserTagVO toVO(UserTagDTO dto);

    @Override
    List<UserTagVO> toVO(List<UserTagDTO> dtos);

}

