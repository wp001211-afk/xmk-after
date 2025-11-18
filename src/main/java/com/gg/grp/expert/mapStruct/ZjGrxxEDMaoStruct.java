package com.gg.grp.expert.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.expert.dto.ZjGrxxDTO;
import com.gg.grp.expert.model.ZjGrxxEntity;
import com.gg.grp.expert.vo.ZjGrxxVO;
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
 * @createTime: 2025/11/11 10:19
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface ZjGrxxEDMaoStruct  extends EntityMapper<ZjGrxxEntity, ZjGrxxDTO> {
    @Override
    @Mapping(target = "zjgs", source = "zjgs", qualifiedByName = "stringToList")
    ZjGrxxEntity toEntity(ZjGrxxDTO dto);

    @Override
    List<ZjGrxxEntity> toEntity(List<ZjGrxxDTO> dtos);

    @Override
    @Mapping(target = "zjgs", source = "zjgs", qualifiedByName = "listToString")
    ZjGrxxDTO toDTO(ZjGrxxEntity entity);

    @Override
    List<ZjGrxxDTO> toDTO(List<ZjGrxxEntity> entitys);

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

