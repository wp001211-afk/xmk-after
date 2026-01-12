package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.budget.dto.HbgJxmbDTO;
import com.gg.grp.budget.vo.HbgJxmbVO;
import com.gg.grp.project.dto.PmsNdJxDTO;
import com.gg.grp.project.vo.PmsNdjxVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/08 19:43
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PmsNdJxDVMaPStruct extends DtoMapper<PmsNdJxDTO, PmsNdjxVO> {


    @Override
    PmsNdJxDTO toDTO(PmsNdjxVO vo);

    @Override
    List<PmsNdJxDTO> toDTO(List<PmsNdjxVO> vos);

    @Override
    PmsNdjxVO toVO(PmsNdJxDTO dto);

    @Override
    List<PmsNdjxVO> toVO(List<PmsNdJxDTO> dtos);

}

