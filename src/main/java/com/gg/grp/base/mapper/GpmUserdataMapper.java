package com.gg.grp.base.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.base.model.pojo.GpmUserData;
import org.apache.ibatis.annotations.Mapper;

/**
 * GPM_USERDATA表Mapper接口
 */
@Mapper
public interface GpmUserdataMapper extends BaseMapper<GpmUserData> {
    // 可以在这里添加自定义的查询方法
} 