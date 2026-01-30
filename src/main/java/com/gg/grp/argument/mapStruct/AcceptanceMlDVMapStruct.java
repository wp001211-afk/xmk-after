// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\mapStruct\AcceptanceMlDVMapStruct.java
package com.gg.grp.argument.mapStruct;

import com.gg.grp.argument.dto.AcceptanceMlDTO;
import com.gg.grp.argument.vo.AcceptanceMlVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 10:27
 * @description: 验收论证管理目录表 DTO与VO映射
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface AcceptanceMlDVMapStruct {
    AcceptanceMlDVMapStruct INSTANCE = Mappers.getMapper(AcceptanceMlDVMapStruct.class);

    @Mapping(target = "state",source = "shzt")
    AcceptanceMlVO toVO(AcceptanceMlDTO acceptanceMlDTO);

    List<AcceptanceMlVO> toVO(List<AcceptanceMlDTO> acceptanceMlDTOList);

    AcceptanceMlDTO toDTO(AcceptanceMlVO acceptanceMlVO);

    List<AcceptanceMlDTO> toDTO(List<AcceptanceMlVO> acceptanceMlVOList);
}
