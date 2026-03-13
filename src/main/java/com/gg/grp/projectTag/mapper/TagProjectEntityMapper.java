package com.gg.grp.projectTag.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.projectTag.model.TagProjectEntity;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author: WangPeng
 * @createTime: 2026/02/25 9:29
 * @description:
 * @version: v1.0
 */
@Mapper
public interface TagProjectEntityMapper extends BaseMapper<TagProjectEntity> {
    int updateBatch(@Param("list") List<TagProjectEntity> list);

    int updateBatchSelective(@Param("list") List<TagProjectEntity> list);

    int batchInsert(@Param("list") List<TagProjectEntity> list);
}