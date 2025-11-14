package com.gg.grp.expert.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.expert.dto.ZjGrxxDTO;
import com.gg.grp.expert.vo.ZjGrxxVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/11 10:18
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ZjGrxxDVMapStruct extends DtoMapper<ZjGrxxDTO, ZjGrxxVO> {
    @Override
    ZjGrxxDTO toDTO(ZjGrxxVO vo);

    @Override
    List<ZjGrxxDTO> toDTO(List<ZjGrxxVO> vos);

    @Override
    ZjGrxxVO toVO(ZjGrxxDTO dto);

    @Override
    List<ZjGrxxVO> toVO(List<ZjGrxxDTO> dtos);
}

