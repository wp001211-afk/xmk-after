package com.gg.grp.projectTag.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.projectTag.model.UserTagEntity;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author: WangPeng
 * @createTime: 2026/02/25 9:30
 * @description:
 * @version: v1.0
 */
@Mapper
public interface UserTagEntityMapper extends BaseMapper<UserTagEntity> {
    int updateBatch(@Param("list") List<UserTagEntity> list);

    int updateBatchSelective(@Param("list") List<UserTagEntity> list);

    int batchInsert(@Param("list") List<UserTagEntity> list);

}