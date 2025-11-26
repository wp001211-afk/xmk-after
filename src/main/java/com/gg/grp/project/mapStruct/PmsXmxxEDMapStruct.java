package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.expert.dto.ZjGrxxDTO;
import com.gg.grp.expert.model.ZjGrxxEntity;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.model.PmsXmxxEntity;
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
 * @createTime: 2025/11/12 14:21
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PmsXmxxEDMapStruct extends EntityMapper<PmsXmxxEntity, PmsXmxxDTO> {
    @Override
    @Mapping(target = "xmxzmc", source = "xmxzmc", qualifiedByName = "stringToList")
    PmsXmxxEntity toEntity(PmsXmxxDTO dto);

    @Override
    List<PmsXmxxEntity> toEntity(List<PmsXmxxDTO> dtos);

    @Override
    @Mapping(target = "xmxzmc", source = "xmxzmc", qualifiedByName = "listToString")
    PmsXmxxDTO toDTO(PmsXmxxEntity entity);

    @Override
    List<PmsXmxxDTO> toDTO(List<PmsXmxxEntity> entitys);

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
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}

