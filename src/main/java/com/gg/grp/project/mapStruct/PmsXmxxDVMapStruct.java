package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.expert.dto.ZjGrxxDTO;
import com.gg.grp.expert.vo.ZjGrxxVO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.vo.PmsXmxxVO;
import org.mapstruct.MapMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.lang.annotation.Target;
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
public interface PmsXmxxDVMapStruct extends DtoMapper<PmsXmxxDTO, PmsXmxxVO> {
    @Override
    @Mapping(target = "xmfzrdm", source = "xmfzrdm", qualifiedByName = "stringToList")
    @Mapping(target = "xmfzrmc", source = "xmfzrmc", qualifiedByName = "stringToList")
    PmsXmxxDTO toDTO(PmsXmxxVO vo);

    @Override
    List<PmsXmxxDTO> toDTO(List<PmsXmxxVO> vos);

    @Override
    @Mapping(target = "state",source = "shzt")
    @Mapping(target = "lcState",source = "lczt")
    @Mapping(target = "yxmys",source = "zjjhys")
    @Mapping(target = "yxmfzrdm",source = "xmfzrdm")
    @Mapping(target = "yxmfzrmc",source = "xmfzrmc")
    @Mapping(target = "xmfzrdm", source = "xmfzrdm", qualifiedByName = "listToString")
    @Mapping(target = "xmfzrmc", source = "xmfzrmc", qualifiedByName = "listToString")
    PmsXmxxVO toVO(PmsXmxxDTO dto);

    @Override
    List<PmsXmxxVO> toVO(List<PmsXmxxDTO> dtos);

//    @Named("stringToList")
//    default List<String> stringToList(String value) {
//        if (value == null || value.trim().isEmpty()) {
//            return new ArrayList<>();
//        }
//        // 如果是JSON数组格式，去除方括号并按逗号分割
//        String cleanedValue = value.trim();
//        if (cleanedValue.startsWith("[") && cleanedValue.endsWith("]")) {
//            String content = cleanedValue.substring(1, cleanedValue.length() - 1);
//            return Arrays.stream(content.split(","))
//                    .map(String::trim)
//                    .collect(Collectors.toList());
//        }
//        // 如果不是JSON数组格式，按原逻辑处理
//        return Collections.singletonList(value);
//    }
//
//    @Named("listToString")
//    default String listToString(List<String> list) {
//        return StringTool.listToString( list);
//    }

    /**
     * 将字符串转换为字符串列表
     * 支持逗号分隔的字符串
     */
    @Named("stringToList")
    default List<String> stringToList(String value) {
        if (value == null || value.trim().isEmpty()) {
            return new ArrayList<>();
        }
        // 按逗号分割字符串
        return Arrays.stream(value.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }

    /**
     * 将字符串列表转换为字符串
     * 使用逗号连接
     */
    @Named("listToString")
    default String listToString(List<String> value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        return value.stream()
                .filter(s -> s != null && !s.trim().isEmpty())
                .collect(Collectors.joining(","));
    }
}

