package com.gg.grp.openDataRest.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.openDataRest.model.HrInfoDeptEntity;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author: WangPeng
 * @createTime: 2026/02/27 9:05
 * @description:
 * @version: v1.0
 */
@Mapper
public interface HrInfoDeptEntityMapper extends BaseMapper<HrInfoDeptEntity> {
    int updateBatch(@Param("list") List<HrInfoDeptEntity> list);

    int updateBatchSelective(@Param("list") List<HrInfoDeptEntity> list);

    int batchInsert(@Param("list") List<HrInfoDeptEntity> list);
}