package com.gg.grp.check.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.check.model.CirculationRecipientsEntity;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author: WangPeng
 * @createTime: 2026/03/06 11:07
 * @description:
 * @version: v1.0
 */
@Mapper
public interface CirculationRecipientsEntityMapper extends BaseMapper<CirculationRecipientsEntity> {
    int updateBatch(@Param("list") List<CirculationRecipientsEntity> list);

    int updateBatchSelective(@Param("list") List<CirculationRecipientsEntity> list);

    int batchInsert(@Param("list") List<CirculationRecipientsEntity> list);

    Integer queryUnreadCirculatedMsg(@Param("cyjsrid") String cyjsrid);
}