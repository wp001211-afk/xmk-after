package com.gg.grp.argument.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.argument.model.LzglXmZjyjEntity;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author: WangPeng
 * @createTime: 2026/04/13 15:41
 * @description:
 * @version: v1.0
 */
@Mapper
public interface LzglXmZjyjEntityMapper extends BaseMapper<LzglXmZjyjEntity> {
    int updateBatch(@Param("list") List<LzglXmZjyjEntity> list);

    int updateBatchSelective(@Param("list") List<LzglXmZjyjEntity> list);

    int batchInsert(@Param("list") List<LzglXmZjyjEntity> list);
}