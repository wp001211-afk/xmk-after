// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\mapStruct\AcceptanceZjxxEDMapStruct.java
package com.gg.grp.argument.mapStruct;

import com.gg.grp.argument.dto.AcceptanceZjxxDTO;
import com.gg.grp.argument.model.AcceptanceZjxxEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 验收论证专家信息 Entity与DTO映射
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceZjxxEDMapStruct {
    AcceptanceZjxxEDMapStruct INSTANCE = Mappers.getMapper(AcceptanceZjxxEDMapStruct.class);

    AcceptanceZjxxDTO toDTO(AcceptanceZjxxEntity acceptanceZjxxEntity);

    List<AcceptanceZjxxDTO> toDTO(List<AcceptanceZjxxEntity> acceptanceZjxxEntityList);

    AcceptanceZjxxEntity toEntity(AcceptanceZjxxDTO acceptanceZjxxDTO);

    List<AcceptanceZjxxEntity> toEntity(List<AcceptanceZjxxDTO> acceptanceZjxxDTOList);
}
