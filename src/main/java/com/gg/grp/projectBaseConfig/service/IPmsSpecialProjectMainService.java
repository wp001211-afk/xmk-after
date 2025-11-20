package com.gg.grp.projectBaseConfig.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.projectBaseConfig.model.dto.PmsSpecialProjectMainDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsSpecialProjectMain;
import com.gg.grp.projectBaseConfig.model.vo.PmsSpecialProjectMainVO;

/**
 * 专项维护Service接口
 * 
 * @author shan
 * @date 2025-11-12
 */
public interface IPmsSpecialProjectMainService extends IService<PmsSpecialProjectMain> {
    
    /**
     * 分页查询专项维护列表
     * 
     * @param dto 查询条件
     * @return 分页结果
     */
    IPage<PmsSpecialProjectMainVO> selectPmsSpecialProjectMainPage(PmsSpecialProjectMainDTO dto);

    /**
     * 查询专项维护详情
     * 
     * @param id 专项维护主键
     * @return 专项维护VO
     */
    PmsSpecialProjectMainVO selectPmsSpecialProjectMainById(String id);

    /**
     * 新增专项维护
     * 
     * @param dto 专项维护DTO
     * @return 结果
     */
    boolean insertPmsSpecialProjectMain(PmsSpecialProjectMainDTO dto);

    /**
     * 修改专项维护
     * 
     * @param dto 专项维护DTO
     * @return 结果
     */
    boolean updatePmsSpecialProjectMain(PmsSpecialProjectMainDTO dto);

    /**
     * 批量删除专项维护（逻辑删除）
     * 
     * @param ids 需要删除的专项维护主键集合
     * @return 结果
     */
    boolean deletePmsSpecialProjectMainByIds(String[] ids);

    /**
     * 删除专项维护信息（逻辑删除）
     * 
     * @param id 专项维护主键
     * @return 结果
     */
    boolean deletePmsSpecialProjectMainById(String id);
}

