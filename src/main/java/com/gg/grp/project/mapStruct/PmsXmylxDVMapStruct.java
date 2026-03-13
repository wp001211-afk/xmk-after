package com.gg.grp.project.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.project.dto.PmsXmylxDTO;
import com.gg.grp.project.vo.PmsXmylxVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 项目预立项DTO-VO转换器
 * @author: shan
 * @createTime: 2025/11/14
 * @description: 项目预立项DTO和VO之间的转换
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PmsXmylxDVMapStruct extends DtoMapper<PmsXmylxDTO, PmsXmylxVO> {
    @Override
    @Mapping(target = "gsdm", ignore = true)
    @Mapping(target = "kjnd", ignore = true)
    @Mapping(target = "createPeopleId", ignore = true)
    @Mapping(target = "createPeopleName", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "updatePeopleId", ignore = true)
    @Mapping(target = "updatePeopleName", ignore = true)
    @Mapping(target = "updateTime", ignore = true)
    @Mapping(target = "delPeopleId", ignore = true)
    @Mapping(target = "delPeopleName", ignore = true)
    @Mapping(target = "delTime", ignore = true)
    @Mapping(target = "del", ignore = true)
    @Mapping(target = "xmxzdm", source = "xmxzdm", qualifiedByName = "listToString")
    @Mapping(target = "xmxzmc", source = "xmxzmc", qualifiedByName = "listToString")
    @Mapping(target = "xmfzrdm", source = "xmfzrdm", qualifiedByName = "listToString")
    @Mapping(target = "xmfzrmc", source = "xmfzrmc", qualifiedByName = "listToString")
    PmsXmylxDTO toDTO(PmsXmylxVO vo);

    @Override
    List<PmsXmylxDTO> toDTO(List<PmsXmylxVO> vos);

    @Override
    @Mapping(target = "xmxzdm", source = "xmxzdm", qualifiedByName = "stringToList")
    @Mapping(target = "xmxzmc", source = "xmxzmc", qualifiedByName = "stringToList")
    @Mapping(target = "xmfzrdm", source = "xmfzrdm", qualifiedByName = "stringToList")
    @Mapping(target = "xmfzrmc", source = "xmfzrmc", qualifiedByName = "stringToList")
    @Mapping(target = "state",source = "shzt")
    PmsXmylxVO toVO(PmsXmylxDTO dto);

    @Override
    List<PmsXmylxVO> toVO(List<PmsXmylxDTO> dtos);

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







