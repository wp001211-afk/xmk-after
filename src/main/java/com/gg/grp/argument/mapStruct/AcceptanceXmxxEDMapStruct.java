// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\mapStruct\AcceptanceXmxxEDMapStruct.java
package com.gg.grp.argument.mapStruct;

import com.gg.grp.argument.dto.AcceptanceXmxxDTO;
import com.gg.grp.argument.model.AcceptanceXmxxEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 验收论证项目信息 Entity与DTO映射
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceXmxxEDMapStruct {
    AcceptanceXmxxEDMapStruct INSTANCE = Mappers.getMapper(AcceptanceXmxxEDMapStruct.class);

    AcceptanceXmxxDTO toDTO(AcceptanceXmxxEntity acceptanceXmxxEntity);

    List<AcceptanceXmxxDTO> toDTO(List<AcceptanceXmxxEntity> acceptanceXmxxEntityList);

    AcceptanceXmxxEntity toEntity(AcceptanceXmxxDTO acceptanceXmxxDTO);

    List<AcceptanceXmxxEntity> toEntity(List<AcceptanceXmxxDTO> acceptanceXmxxDTOList);
}
