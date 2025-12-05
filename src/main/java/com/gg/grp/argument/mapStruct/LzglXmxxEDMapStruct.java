package com.gg.grp.argument.mapStruct;

import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.model.LzglXmxxEntity;
import com.gg.grp.argument.vo.LzglXmxxVO;
import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.base.common.tool.StringTool;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 11:26
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface LzglXmxxEDMapStruct extends EntityMapper<LzglXmxxEntity, LzglXmxxDTO> {

    @Override
    LzglXmxxDTO toDTO(LzglXmxxEntity entity);

    @Override
    LzglXmxxEntity toEntity(LzglXmxxDTO dto);

    @Override
    List<LzglXmxxDTO> toDTO(List<LzglXmxxEntity> entities);

    @Override
    List<LzglXmxxEntity> toEntity(List<LzglXmxxDTO> dtos);

    public static void main(String[] args) {
        LzglXmxxVO lzglXmxxVO = new LzglXmxxVO();
//        StringTool.listToString(lzglXmxxVO.getJslz());
        LzglXmxxDTO lzglXmxxDTO = new LzglXmxxDTO();
        StringTool.stringToList(lzglXmxxDTO.getJslz());
    }
}

