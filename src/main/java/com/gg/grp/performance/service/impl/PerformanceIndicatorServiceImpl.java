// PerformanceIndicatorServiceImpl.java
package com.gg.grp.performance.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.performance.mapper.PerformanceIndicatorMapper;
import com.gg.grp.performance.model.dto.IndicatorResponseDTO;
import com.gg.grp.performance.model.dto.QueryDTO;
import com.gg.grp.performance.model.dto.ThirdIndicatorDTO;
import com.gg.grp.performance.model.pojo.PerformanceIndicator;
import com.gg.grp.performance.service.PerformanceIndicatorService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class PerformanceIndicatorServiceImpl 
        extends ServiceImpl<PerformanceIndicatorMapper, PerformanceIndicator>
        implements PerformanceIndicatorService {
    
    @Override
    public IndicatorResponseDTO getIndicatorsBySecondIndicator(String secondIndicator) {
        List<ThirdIndicatorDTO> thirdIndicators =
            baseMapper.findBySecondIndicator(secondIndicator);
        
        IndicatorResponseDTO response = new IndicatorResponseDTO();
        response.setSecondIndicator(secondIndicator);
        response.setCount(thirdIndicators.size());
        response.setThirdIndicators(thirdIndicators);
        
        return response;
    }
    
    @Override
    public IndicatorResponseDTO getIndicatorsByCondition(QueryDTO queryDTO) {
        if (queryDTO == null || !StringUtils.hasText(queryDTO.getSecondIndicator())) {
            throw new IllegalArgumentException("查询条件不能为空");
        }
        
        List<ThirdIndicatorDTO> thirdIndicators = 
            baseMapper.findBySecondIndicatorWithFilter(
                queryDTO.getSecondIndicator(), 
                queryDTO.getOnlyStar());
        
        IndicatorResponseDTO response = new IndicatorResponseDTO();
        response.setSecondIndicator(queryDTO.getSecondIndicator());
        response.setCount(thirdIndicators.size());
        response.setThirdIndicators(thirdIndicators);
        
        return response;
    }
    
    @Override
    public List<String> getAllSecondIndicators() {
        return baseMapper.findAllSecondIndicators();
    }
}