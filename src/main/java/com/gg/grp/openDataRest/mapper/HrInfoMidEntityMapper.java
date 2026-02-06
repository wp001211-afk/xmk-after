package com.gg.grp.openDataRest.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.openDataRest.model.HrInfoMidEntity;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author: WangPeng
 * @createTime: 2026/01/27 9:26
 * @description:
 * @version: v1.0
 */
@Mapper
public interface HrInfoMidEntityMapper extends BaseMapper<HrInfoMidEntity> {
    int updateBatch(@Param("list") List<HrInfoMidEntity> list);

    int updateBatchSelective(@Param("list") List<HrInfoMidEntity> list);

    int batchInsert(@Param("list") List<HrInfoMidEntity> list);
}