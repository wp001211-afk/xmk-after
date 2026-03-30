package com.gg.grp.budget.mapStruct;

import com.gg.grp.base.common.mapStruct.DtoMapper;
import com.gg.grp.budget.dto.FundMatchProjectMlDTO;
import com.gg.grp.budget.vo.FundMatchProjectMlVO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2026/03/27 14:46
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface FundMatchProjectMlDVMapStruct extends DtoMapper<FundMatchProjectMlDTO, FundMatchProjectMlVO> {


    @Override
    @Mapping(target = "state",source = "shzt")
    @Mapping(target = "xmfzrdm", source = "xmfzrdm", qualifiedByName = "stringToList")
    @Mapping(target = "xmfzrmc", source = "xmfzrmc", qualifiedByName = "stringToList")
    @Mapping(target = "xmxz", source = "xmxz", qualifiedByName = "stringToList")
    FundMatchProjectMlVO toVO(FundMatchProjectMlDTO dto);

    @Override
    @Mapping(target = "xmfzrdm", source = "xmfzrdm", qualifiedByName = "listToString")
    @Mapping(target = "xmfzrmc", source = "xmfzrmc", qualifiedByName = "listToString")
    @Mapping(target = "xmxz", source = "xmxz", qualifiedByName = "listToString")
    FundMatchProjectMlDTO toDTO(FundMatchProjectMlVO vo);

    @Override
    List<FundMatchProjectMlVO> toVO(List<FundMatchProjectMlDTO> dtos);

    @Override
    List<FundMatchProjectMlDTO> toDTO(List<FundMatchProjectMlVO> vos);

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

