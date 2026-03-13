package com.gg.grp.openDataRest.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.openDataRest.model.HrInfoGrtxfsEntity;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author: WangPeng
 * @createTime: 2026/02/24 11:01
 * @description:
 * @version: v1.0
 */
@Mapper
public interface HrInfoGrtxfsEntityMapper extends BaseMapper<HrInfoGrtxfsEntity> {
    int updateBatch(@Param("list") List<HrInfoGrtxfsEntity> list);

    int updateBatchSelective(@Param("list") List<HrInfoGrtxfsEntity> list);

    int batchInsert(@Param("list") List<HrInfoGrtxfsEntity> list);
}