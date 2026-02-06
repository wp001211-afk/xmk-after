package com.gg.grp.subscribe.mapStrust;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.budget.dto.YssqZjysmxDTO;
import com.gg.grp.subscribe.dto.SgZjysmxDTO;
import com.gg.grp.subscribe.vo.SgZjysmxVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/02/06 13:49
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface YssqZjysmxDToSgZjysmxVMapStruct extends DtoMapper<YssqZjysmxDTO, SgZjysmxVO> {

    @Override
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "djbh", ignore = true)
    @Mapping(target = "xh", ignore = true)
    SgZjysmxVO toVO(YssqZjysmxDTO dto);

    @Override
    YssqZjysmxDTO toDTO(SgZjysmxVO vo);

    @Override
    List<SgZjysmxVO> toVO(List<YssqZjysmxDTO> dtos);

    @Override
    List<YssqZjysmxDTO> toDTO(List<SgZjysmxVO> vos);


}

