package com.gg.grp.check.mapper;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.check.model.CirculationEntity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.gg.grp.check.vo.CirculationMsgVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author: WangPeng
 * @createTime: 2026/03/06 11:05
 * @description:
 * @version: v1.0
 */
@Mapper
public interface CirculationEntityMapper extends BaseMapper<CirculationEntity> {
    int updateBatch(@Param("list") List<CirculationEntity> list);

    int updateBatchSelective(@Param("list") List<CirculationEntity> list);

    int batchInsert(@Param("list") List<CirculationEntity> list);

    List<CirculationMsgVO> queryCirculatedMsg(@Param("params") Map<String,Object> params);
}