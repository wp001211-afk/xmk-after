package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.budget.dto.YssqMlDTO;
import com.gg.grp.budget.vo.YssqMlVO;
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
 * @createTime: 2026/02/05 9:16
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface YssqMlDVMapStruct extends DtoMapper< YssqMlDTO,YssqMlVO> {


    @Override
    @Mapping(target = "state",source = "shzt")
    @Mapping(target = "xmfzrdm", source = "xmfzrdm", qualifiedByName = "listToString")
    @Mapping(target = "xmfzrmc", source = "xmfzrmc", qualifiedByName = "listToString")
    @Mapping(target = "xmxzmc", source = "xmxzmc", qualifiedByName = "listToString")
    @Mapping(target = "xmxzdm", source = "xmxzdm", qualifiedByName = "listToString")
    YssqMlVO toVO(YssqMlDTO dto);

    @Override
    @Mapping(target = "xmfzrdm", source = "xmfzrdm", qualifiedByName = "stringToList")
    @Mapping(target = "xmfzrmc", source = "xmfzrmc", qualifiedByName = "stringToList")
    @Mapping(target = "xmxzmc", source = "xmxzmc", qualifiedByName = "stringToList")
    @Mapping(target = "xmxzdm", source = "xmxzdm", qualifiedByName = "stringToList")
    YssqMlDTO toDTO(YssqMlVO vo);

    @Override
    List<YssqMlVO> toVO(List<YssqMlDTO> dtos);

    @Override
    List<YssqMlDTO> toDTO(List<YssqMlVO> vos);

    @Named("stringToList")
    default List<String> stringToList(String value) {
        if (value == null || value.trim().isEmpty()) {
            return new ArrayList<>();
        }
        // 如果是JSON数组格式，去除方括号并按逗号分割
        String cleanedValue = value.trim();
        if (cleanedValue.startsWith("[") && cleanedValue.endsWith("]")) {
            String content = cleanedValue.substring(1, cleanedValue.length() - 1);
            return Arrays.stream(content.split(","))
                    .map(String::trim)
                    .collect(Collectors.toList());
        }
        // 如果不是JSON数组格式，按原逻辑处理
        return Collections.singletonList(value);
    }

    @Named("listToString")
    default String listToString(List<String> list) {
        return StringTool.listToString( list);
    }
}

