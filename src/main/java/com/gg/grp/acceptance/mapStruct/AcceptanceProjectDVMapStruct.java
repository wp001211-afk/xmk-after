package com.gg.grp.acceptance.mapStruct;

import com.gg.grp.acceptance.dto.AcceptanceProjectDTO;
import com.gg.grp.acceptance.vo.AcceptanceProjectVO;
import com.gg.grp.base.common.mapStruct.DtoMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 17:48
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceProjectDVMapStruct extends DtoMapper<AcceptanceProjectDTO, AcceptanceProjectVO> {


    @Override
    @Mapping(target = "state",source = "shzt")
//    @Mapping(target = "isEncryptionDog", source = "isEncryptionDog", qualifiedByName = "boolToString")
    AcceptanceProjectVO toVO(AcceptanceProjectDTO dto);

    @Override
//    @Mapping(target = "isEncryptionDog", source = "isEncryptionDog", qualifiedByName = "stringToBool")
    AcceptanceProjectDTO toDTO(AcceptanceProjectVO vo);

    @Override
    List<AcceptanceProjectVO> toVO(List<AcceptanceProjectDTO> dtos);

    @Override
    List<AcceptanceProjectDTO> toDTO(List<AcceptanceProjectVO> vos);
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

