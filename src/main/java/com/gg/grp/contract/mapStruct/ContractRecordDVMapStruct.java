package com.gg.grp.contract.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.contract.dto.ContractRecordMlDTO;
import com.gg.grp.contract.dto.ContractRecordQrsxxDTO;
import com.gg.grp.contract.vo.ContractRecordMlVO;
import com.gg.grp.contract.vo.ContractRecordQrsxxVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/18 19:37
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ContractRecordDVMapStruct extends DtoMapper<ContractRecordMlDTO, ContractRecordMlVO> {

    @Override
    @Mapping(target = "state",source = "shzt")
    @Mapping(target = "htsfbacg", source = "htsfbacg", qualifiedByName = "boolToString")
    ContractRecordMlVO toVO(ContractRecordMlDTO dto);

    @Override
    @Mapping(target = "htsfbacg", source = "htsfbacg", qualifiedByName = "stringToBool")
    ContractRecordMlDTO toDTO(ContractRecordMlVO vo);

    @Override
    List<ContractRecordMlVO> toVO(List<ContractRecordMlDTO> dtos);

    @Override
    List<ContractRecordMlDTO> toDTO(List<ContractRecordMlVO> vos);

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

