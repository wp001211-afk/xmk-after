package com.gg.grp.subscribe.mapStrust;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.subscribe.dto.SgglMlDTO;
import com.gg.grp.subscribe.vo.SgglMlVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/10 8:41
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface SgglMlDVMapStruct extends DtoMapper<SgglMlDTO, SgglMlVO> {

    @Override
    SgglMlVO toVO(SgglMlDTO dto);

    @Override
    SgglMlDTO toDTO(SgglMlVO vo);

    @Override
    List<SgglMlVO> toVO(List<SgglMlDTO> dtos);

    @Override
    List<SgglMlDTO> toDTO(List<SgglMlVO> vos);

}

