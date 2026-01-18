package com.gg.grp.acceptance.mapStruct;

import com.gg.grp.acceptance.dto.AcceptanceAdvanceApplyDTO;
import com.gg.grp.acceptance.dto.AcceptanceApplyDTO;
import com.gg.grp.acceptance.vo.AcceptanceAdvanceApplyMlVO;
import com.gg.grp.acceptance.vo.AcceptanceApplyVO;
import com.gg.grp.base.common.mapStruct.DtoMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/17 16:53
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceAdvanceDVMapStruct extends DtoMapper<AcceptanceAdvanceApplyDTO, AcceptanceAdvanceApplyMlVO> {


    @Override
    @Mapping(target = "state",source = "shzt")
    @Mapping(target = "isEncryptionDog", source = "isEncryptionDog", qualifiedByName = "boolToString")
    AcceptanceAdvanceApplyMlVO toVO(AcceptanceAdvanceApplyDTO dto);

    @Override
    @Mapping(target = "isEncryptionDog", source = "isEncryptionDog", qualifiedByName = "stringToBool")
    AcceptanceAdvanceApplyDTO toDTO(AcceptanceAdvanceApplyMlVO vo);

    @Override
    List<AcceptanceAdvanceApplyMlVO> toVO(List<AcceptanceAdvanceApplyDTO> dtos);

    @Override
    List<AcceptanceAdvanceApplyDTO> toDTO(List<AcceptanceAdvanceApplyMlVO> vos);
    @Named("boolToString")
    default String convertBooleanToString(Boolean value) {
        if (value == null) {
            return "否";
        }
        return value ? "是" : "否";
    }

    @Named("stringToBool")
    default Boolean convertStringToBoolean(String value) {
        if (value == null) {
            return false;
        }
        return "是".equals(value);
    }
}

