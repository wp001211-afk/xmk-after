package com.gg.grp.construction.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.construction.model.ConstructionHtmxEntity;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author: WangPeng
 * @createTime: 2026/03/24 8:45
 * @description:
 * @version: v1.0
 */
@Mapper
public interface ConstructionHtmxEntityMapper extends BaseMapper<ConstructionHtmxEntity> {
    int updateBatch(@Param("list") List<ConstructionHtmxEntity> list);

    int updateBatchSelective(@Param("list") List<ConstructionHtmxEntity> list);

    int batchInsert(@Param("list") List<ConstructionHtmxEntity> list);
}