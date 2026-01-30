// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\mapStruct\AcceptanceXmxxDVMapStruct.java
package com.gg.grp.argument.mapStruct;

import com.gg.grp.argument.dto.AcceptanceXmxxDTO;
import com.gg.grp.argument.vo.AcceptanceXmxxVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 验收论证项目信息 DTO与VO映射
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceXmxxDVMapStruct {
    AcceptanceXmxxDVMapStruct INSTANCE = Mappers.getMapper(AcceptanceXmxxDVMapStruct.class);

    AcceptanceXmxxVO toVO(AcceptanceXmxxDTO acceptanceXmxxDTO);

    List<AcceptanceXmxxVO> toVO(List<AcceptanceXmxxDTO> acceptanceXmxxDTOList);

    AcceptanceXmxxDTO toDTO(AcceptanceXmxxVO acceptanceXmxxVO);

    List<AcceptanceXmxxDTO> toDTO(List<AcceptanceXmxxVO> acceptanceXmxxVOList);
}
