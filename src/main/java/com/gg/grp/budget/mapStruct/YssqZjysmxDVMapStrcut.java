package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.budget.dto.YssqZjysmxDTO;
import com.gg.grp.budget.vo.YssqZjysmxVO;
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
public interface YssqZjysmxDVMapStrcut extends DtoMapper<YssqZjysmxDTO, YssqZjysmxVO> {

    @Override
    YssqZjysmxVO toVO(YssqZjysmxDTO dto);

    @Override
    YssqZjysmxDTO toDTO(YssqZjysmxVO vo);

    @Override
    List<YssqZjysmxVO> toVO(List<YssqZjysmxDTO> dtos);

    @Override
    List<YssqZjysmxDTO> toDTO(List<YssqZjysmxVO> vos);

}

