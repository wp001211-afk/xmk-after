package com.gg.grp.check.mapper;

import com.gg.grp.check.model.PaoShFlowEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author 123
* @description 针对表【PAO_SHFLOW】的数据库操作Mapper
* @createDate 2025-11-17 15:59:57
* @Entity com.gg.grp.check.model.PaoShFlowEntity
*/
public interface PaoShFlowEntityMapper extends BaseMapper<PaoShFlowEntity> {

    int deletePAOSHFlowByMXDH(String mxdh);
}




