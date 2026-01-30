// PerformanceIndicatorMapper.java
package com.gg.grp.performance.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.performance.model.dto.ThirdIndicatorDTO;
import com.gg.grp.performance.model.pojo.PerformanceIndicator;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface PerformanceIndicatorMapper extends BaseMapper<PerformanceIndicator> {
    
    /**
     * 根据二级指标名称查询所有三级指标
     */
    List<ThirdIndicatorDTO> findBySecondIndicator(@Param("secondIndicator") String secondIndicator);
    
    /**
     * 根据二级指标名称查询（可筛选标星指标）
     */
    List<ThirdIndicatorDTO> findBySecondIndicatorWithFilter(
            @Param("secondIndicator") String secondIndicator,
            @Param("onlyStar") Boolean onlyStar);
    
    /**
     * 获取所有二级指标名称（去重）
     */
    List<String> findAllSecondIndicators();
}