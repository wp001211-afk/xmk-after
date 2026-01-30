// PerformanceIndicatorController.java
package com.gg.grp.performance.controller;

import com.gg.grp.performance.model.dto.IndicatorResponseDTO;
import com.gg.grp.performance.service.PerformanceIndicatorService;
import com.gg.grp.base.common.consts.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.gg.grp.performance.model.dto.QueryDTO;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Tag(name = "PerformanceIndicatorController", description = "绩效指标管理控制器")
@RestController
@RequestMapping("/performance/indicators")
public class PerformanceIndicatorController {
    
    @Autowired
    private PerformanceIndicatorService performanceIndicatorService;
    
    /**
     * 根据二级指标名称查询三级指标
     * GET /api/performance-indicators/by-second?name=成本指标
     */
    @Operation(summary = "根据二级指标名称查询三级指标", description = "根据提供的二级指标名称查询对应的三级指标信息")
    @GetMapping("/bySecond")
    public Result<IndicatorResponseDTO> getIndicatorsBySecondIndicator(
            @Parameter(description = "二级指标名称", required = true) @RequestParam String name) {
        
        IndicatorResponseDTO response = 
            performanceIndicatorService.getIndicatorsBySecondIndicator(name);
        
        return Result.success(response!=null?response:new IndicatorResponseDTO());
    }
    
    /**
     * 根据条件查询三级指标
     * POST /api/performance-indicators/query
     */
    @Operation(summary = "根据条件查询三级指标", description = "根据请求体中的查询条件获取匹配的三级指标信息")
    @ApiResponse(responseCode = "200", description = "查询成功", 
                 content = @Content(schema = @Schema(implementation = Result.class)))
    @PostMapping("/query")
    public Result<IndicatorResponseDTO> queryIndicators(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "查询条件") @RequestBody QueryDTO queryDTO) {
        
        IndicatorResponseDTO response = 
            performanceIndicatorService.getIndicatorsByCondition(queryDTO);
        
        return Result.success(response);
    }
    
    /**
     * 获取所有二级指标列表
     * GET /api/performance-indicators/second-list
     */
    @Operation(summary = "获取所有二级指标列表", description = "获取系统中存在的所有二级指标列表")
    @ApiResponse(responseCode = "200", description = "查询成功", 
                 content = @Content(schema = @Schema(implementation = Result.class)))
    @GetMapping("/secondList")
    public Result<Map<String, Object>> getAllSecondIndicators() {
        List<String> secondIndicators = 
            performanceIndicatorService.getAllSecondIndicators();
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("count", secondIndicators.size());
        response.put("data", secondIndicators);
        
        return Result.success(response);
    }
    
    /**
     * 健康检查接口
     */
    @Operation(summary = "健康检查", description = "检查性能指标服务的运行状态")
    @ApiResponse(responseCode = "200", description = "服务正常运行", 
                 content = @Content(schema = @Schema(implementation = Result.class)))
    @GetMapping("/health")
    public Result<Map<String, Object>> healthCheck() {
        long count = performanceIndicatorService.count();
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("totalIndicators", count);
        response.put("message", "Performance Indicator Service is running");
        return Result.success(response);
    }
}