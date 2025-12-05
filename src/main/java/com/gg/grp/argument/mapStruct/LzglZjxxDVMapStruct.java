package com.gg.grp.argument.mapStruct;

import com.gg.grp.argument.dto.LzglZjxxDTO;
import com.gg.grp.argument.vo.LzglZjxxVO;
import com.gg.grp.base.common.mapStruct.DtoMapper;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 11:27
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface LzglZjxxDVMapStruct extends DtoMapper<LzglZjxxDTO, LzglZjxxVO> {

    @Override
    LzglZjxxVO toVO(LzglZjxxDTO dto);

    @Override
    LzglZjxxDTO toDTO(LzglZjxxVO vo);

    @Override
    List<LzglZjxxVO> toVO(List<LzglZjxxDTO> dtos);

    @Override
    List<LzglZjxxDTO> toDTO(List<LzglZjxxVO> vos);
}

