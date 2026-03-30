package com.gg.grp.budget.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.budget.model.FundMatchDetailsEntity;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author: WangPeng
 * @createTime: 2026/03/27 14:33
 * @description:
 * @version: v1.0
 */
@Mapper
public interface FundMatchDetailsEntityMapper extends BaseMapper<FundMatchDetailsEntity> {
    int updateBatch(@Param("list") List<FundMatchDetailsEntity> list);

    int updateBatchSelective(@Param("list") List<FundMatchDetailsEntity> list);

    int batchInsert(@Param("list") List<FundMatchDetailsEntity> list);
}