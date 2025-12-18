package com.gg.grp.acceptance.mapStruct;

import com.gg.grp.acceptance.dto.AcceptanceApplyDTO;
import com.gg.grp.acceptance.vo.AcceptanceApplyVO;
import com.gg.grp.base.common.mapStruct.DtoMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 17:47
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceApplyDVMapStruct extends DtoMapper<AcceptanceApplyDTO, AcceptanceApplyVO> {


    @Override
    @Mapping(target = "state",source = "shzt")
    @Mapping(target = "xmysState",source = "xmysShzt")
    @Mapping(target = "isEncryptionDog", source = "isEncryptionDog", qualifiedByName = "boolToString")
    AcceptanceApplyVO toVO(AcceptanceApplyDTO dto);

    @Override
    @Mapping(target = "isEncryptionDog", source = "isEncryptionDog", qualifiedByName = "stringToBool")
    AcceptanceApplyDTO toDTO(AcceptanceApplyVO vo);

    @Override
    List<AcceptanceApplyVO> toVO(List<AcceptanceApplyDTO> dtos);

    @Override
    List<AcceptanceApplyDTO> toDTO(List<AcceptanceApplyVO> vos);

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


