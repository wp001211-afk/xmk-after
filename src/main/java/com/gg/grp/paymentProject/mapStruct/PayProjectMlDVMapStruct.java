package com.gg.grp.paymentProject.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.paymentProject.dto.PayProjectMlDTO;
import com.gg.grp.paymentProject.vo.PayProjectMlVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/18 11:32
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PayProjectMlDVMapStruct extends DtoMapper<PayProjectMlDTO, PayProjectMlVO> {

    @Override
    @Mapping(target = "state",source = "shzt")
    @Mapping(target = "isBeian", source = "isBeian", qualifiedByName = "boolToString")
    PayProjectMlVO toVO(PayProjectMlDTO dto);

    @Override
    @Mapping(target = "isBeian", source = "isBeian", qualifiedByName = "stringToBool")
    PayProjectMlDTO toDTO(PayProjectMlVO vo);

    @Override
    List<PayProjectMlVO> toVO(List<PayProjectMlDTO> dtos);

    @Override
    List<PayProjectMlDTO> toDTO(List<PayProjectMlVO> vos);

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

