package com.gg.grp.base.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.base.model.pojo.GpmData;
import org.apache.ibatis.annotations.Mapper;

/**
 * GPM_DATA表Mapper接口
 */
@Mapper
public interface GpmDataMapper extends BaseMapper<GpmData> {
    // 可以在这里添加自定义的查询方法
} 