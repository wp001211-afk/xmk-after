// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\mapStruct\AcceptanceMlEDMapStruct.java
package com.gg.grp.argument.mapStruct;

import com.gg.grp.argument.dto.AcceptanceMlDTO;
import com.gg.grp.argument.model.AcceptanceMlEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 验收论证管理目录表 Entity与DTO映射
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceMlEDMapStruct {
    AcceptanceMlEDMapStruct INSTANCE = Mappers.getMapper(AcceptanceMlEDMapStruct.class);

    AcceptanceMlDTO toDTO(AcceptanceMlEntity acceptanceMlEntity);

    List<AcceptanceMlDTO> toDTO(List<AcceptanceMlEntity> acceptanceMlEntityList);

    AcceptanceMlEntity toEntity(AcceptanceMlDTO acceptanceMlDTO);

    List<AcceptanceMlEntity> toEntity(List<AcceptanceMlDTO> acceptanceMlDTOList);
}
