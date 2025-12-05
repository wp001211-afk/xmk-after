package com.gg.grp.argument.mapStruct;

import com.gg.grp.argument.dto.LzglMlDTO;
import com.gg.grp.argument.vo.LzglMlVO;
import com.gg.grp.base.common.mapStruct.DtoMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 11:24
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface LzglMlDVMapStruct extends DtoMapper<LzglMlDTO, LzglMlVO> {

    @Override
    @Mapping(target = "state",source = "shzt")
    LzglMlVO toVO(LzglMlDTO dto);

    @Override
    LzglMlDTO toDTO(LzglMlVO vo);

    @Override
    List<LzglMlVO> toVO(List<LzglMlDTO> dtos);

    @Override
    List<LzglMlDTO> toDTO(List<LzglMlVO> vos);
}

