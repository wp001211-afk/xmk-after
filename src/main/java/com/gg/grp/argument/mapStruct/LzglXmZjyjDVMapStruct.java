package com.gg.grp.argument.mapStruct;

import com.gg.grp.argument.dto.LzglXmZjyjDTO;
import com.gg.grp.argument.vo.LzglXmZjyjVO;
import com.gg.grp.base.common.mapStruct.DtoMapper;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/04/13 15:51
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface LzglXmZjyjDVMapStruct extends DtoMapper<LzglXmZjyjDTO, LzglXmZjyjVO> {

    @Override
    LzglXmZjyjDTO toDTO(LzglXmZjyjVO vo);

    @Override
    List<LzglXmZjyjDTO> toDTO(List<LzglXmZjyjVO> vos);

    @Override
    LzglXmZjyjVO toVO(LzglXmZjyjDTO dto);

    @Override
    List<LzglXmZjyjVO> toVO(List<LzglXmZjyjDTO> dtos);


}

