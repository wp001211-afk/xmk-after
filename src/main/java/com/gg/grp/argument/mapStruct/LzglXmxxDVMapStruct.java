package com.gg.grp.argument.mapStruct;

import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.vo.LzglXmxxVO;
import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.base.common.tool.StringTool;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 11:25
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface LzglXmxxDVMapStruct extends DtoMapper<LzglXmxxDTO, LzglXmxxVO> {

    @Override
    @Mapping(target = "jslz", source = "jslz", qualifiedByName = "listToString")
    LzglXmxxDTO toDTO(LzglXmxxVO vo);

    @Override
    List<LzglXmxxDTO> toDTO(List<LzglXmxxVO> vos);

    @Override
    @Mapping(target = "jslz", source = "jslz", qualifiedByName = "stringToList")
    LzglXmxxVO toVO(LzglXmxxDTO dto);

    @Override
    List<LzglXmxxVO> toVO(List<LzglXmxxDTO> dtos);

    @Named("stringToList")
    default List<String> stringToList(String value) {
        return StringTool.stringToList(value);
    }

    @Named("listToString")
    default String listToString(List<String> list) {
        return StringTool.listToString(list);
    }

}
