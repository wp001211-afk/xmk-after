// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\mapStruct\AcceptanceZjxxDVMapStruct.java
package com.gg.grp.argument.mapStruct;

import com.gg.grp.argument.dto.AcceptanceZjxxDTO;
import com.gg.grp.argument.vo.AcceptanceZjxxVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 验收论证专家信息 DTO与VO映射
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceZjxxDVMapStruct {
    AcceptanceZjxxDVMapStruct INSTANCE = Mappers.getMapper(AcceptanceZjxxDVMapStruct.class);

    AcceptanceZjxxVO toVO(AcceptanceZjxxDTO acceptanceZjxxDTO);

    List<AcceptanceZjxxVO> toVO(List<AcceptanceZjxxDTO> acceptanceZjxxDTOList);

    AcceptanceZjxxDTO toDTO(AcceptanceZjxxVO acceptanceZjxxVO);

    List<AcceptanceZjxxDTO> toDTO(List<AcceptanceZjxxVO> acceptanceZjxxVOList);
}
