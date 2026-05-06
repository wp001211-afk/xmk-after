package com.gg.grp.acceptance.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.acceptance.model.AcceptanceAdvanceApplyHtmxEntity;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author: WangPeng
 * @createTime: 2026/04/17 17:50
 * @description:
 * @version: v1.0
 */
@Mapper
public interface AcceptanceAdvanceApplyHtmxEntityMapper extends BaseMapper<AcceptanceAdvanceApplyHtmxEntity> {
    int updateBatch(@Param("list") List<AcceptanceAdvanceApplyHtmxEntity> list);

    int updateBatchSelective(@Param("list") List<AcceptanceAdvanceApplyHtmxEntity> list);

    int batchInsert(@Param("list") List<AcceptanceAdvanceApplyHtmxEntity> list);
}