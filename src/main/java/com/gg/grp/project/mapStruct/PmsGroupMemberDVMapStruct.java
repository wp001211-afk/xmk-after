package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.vo.PmsFundsSourceVO;
import com.gg.grp.project.vo.PmsGroupMemberVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 14:27
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PmsGroupMemberDVMapStruct extends DtoMapper<PmsGroupMemberDTO, PmsGroupMemberVO> {
    @Override
    PmsGroupMemberDTO toDTO(PmsGroupMemberVO vo);

    @Override
    List<PmsGroupMemberDTO> toDTO(List<PmsGroupMemberVO> vos);

    @Override
    PmsGroupMemberVO toVO(PmsGroupMemberDTO dto);

    @Override
    List<PmsGroupMemberVO> toVO(List<PmsGroupMemberDTO> dtos);
}

