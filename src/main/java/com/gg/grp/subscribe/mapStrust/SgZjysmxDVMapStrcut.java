package com.gg.grp.subscribe.mapStrust;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.subscribe.dto.SgZjysmxDTO;
import com.gg.grp.subscribe.vo.SgZjysmxVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/10 8:43
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface SgZjysmxDVMapStrcut extends DtoMapper<SgZjysmxDTO, SgZjysmxVO> {

    @Override
    SgZjysmxVO toVO(SgZjysmxDTO dto);

    @Override
    SgZjysmxDTO toDTO(SgZjysmxVO vo);

    @Override
    List<SgZjysmxVO> toVO(List<SgZjysmxDTO> dtos);

    @Override
    List<SgZjysmxDTO> toDTO(List<SgZjysmxVO> vos);

}

