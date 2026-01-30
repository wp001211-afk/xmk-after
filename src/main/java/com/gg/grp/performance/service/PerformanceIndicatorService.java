// PerformanceIndicatorService.java
package com.gg.grp.performance.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.performance.model.dto.IndicatorResponseDTO;
import com.gg.grp.performance.model.dto.QueryDTO;
import com.gg.grp.performance.model.pojo.PerformanceIndicator;

import java.util.List;

public interface PerformanceIndicatorService extends IService<PerformanceIndicator> {
    
    /**
     * 根据二级指标查询所有三级指标
     */
    IndicatorResponseDTO getIndicatorsBySecondIndicator(String secondIndicator);
    
    /**
     * 根据查询条件获取三级指标
     */
    IndicatorResponseDTO getIndicatorsByCondition(QueryDTO queryDTO);
    
    /**
     * 获取所有二级指标列表
     */
    List<String> getAllSecondIndicators();
}