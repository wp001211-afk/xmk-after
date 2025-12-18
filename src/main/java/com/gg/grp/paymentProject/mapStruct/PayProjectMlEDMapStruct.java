package com.gg.grp.paymentProject.mapStruct;

import com.gg.grp.base.common.mapStruct.EntityMapper;
import com.gg.grp.paymentProject.dto.PayProjectMlDTO;
import com.gg.grp.paymentProject.model.PayProjectMlEntity;
import com.gg.grp.paymentProject.vo.PayProjectMlVO;
import org.mapstruct.Mapper;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/18 11:32
 * @description:
 * @version: v1.0
 */
@Mapper(componentModel = "spring")
public interface PayProjectMlEDMapStruct extends EntityMapper<PayProjectMlEntity, PayProjectMlDTO> {


    @Override
    PayProjectMlDTO toDTO(PayProjectMlEntity entity);

    @Override
    PayProjectMlEntity toEntity(PayProjectMlDTO dto);

    @Override
    List<PayProjectMlDTO> toDTO(List<PayProjectMlEntity> entities);

    @Override
    List<PayProjectMlEntity> toEntity(List<PayProjectMlDTO> dtos);

}

