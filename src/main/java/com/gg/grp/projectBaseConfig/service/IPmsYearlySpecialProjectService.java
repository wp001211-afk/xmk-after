package com.gg.grp.projectBaseConfig.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.projectBaseConfig.model.dto.PmsYearlySpecialProjectDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsYearlySpecialProject;
import com.gg.grp.projectBaseConfig.model.vo.PmsYearlySpecialProjectVO;

/**
 * 年度专项信息Service接口
 * 
 * @author shan
 * @date 2025-11-12
 */
public interface IPmsYearlySpecialProjectService extends IService<PmsYearlySpecialProject> {
    
    /**
     * 分页查询年度专项信息列表
     * 
     * @param dto 查询条件
     * @return 分页结果
     */
    IPage<PmsYearlySpecialProjectVO> selectPmsYearlySpecialProjectPage(PmsYearlySpecialProjectDTO dto);

    /**
     * 查询年度专项信息详情
     * 
     * @param id 年度专项信息主键
     * @return 年度专项信息VO
     */
    PmsYearlySpecialProjectVO selectPmsYearlySpecialProjectById(Long id);

    /**
     * 新增年度专项信息
     * 
     * @param pmsYearlySpecialProject 年度专项信息
     * @return 结果
     */
    boolean insertPmsYearlySpecialProject(PmsYearlySpecialProject pmsYearlySpecialProject);

    /**
     * 修改年度专项信息
     * 
     * @param pmsYearlySpecialProject 年度专项信息
     * @return 结果
     */
    boolean updatePmsYearlySpecialProject(PmsYearlySpecialProject pmsYearlySpecialProject);

    /**
     * 批量删除年度专项信息（逻辑删除）
     * 
     * @param ids 需要删除的年度专项信息主键集合
     * @return 结果
     */
    boolean deletePmsYearlySpecialProjectByIds(Long[] ids);

    /**
     * 删除年度专项信息信息（逻辑删除）
     * 
     * @param id 年度专项信息主键
     * @return 结果
     */
    boolean deletePmsYearlySpecialProjectById(Long id);

    /**
     * Entity转VO
     *
     * @param entity 实体对象
     * @return VO对象
     */
    boolean updateOperation(PmsYearlySpecialProject entity);
}

