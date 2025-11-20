package com.gg.grp.projectBaseConfig.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.projectBaseConfig.model.dto.PmsMilestoneDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsMilestone;
import com.gg.grp.projectBaseConfig.model.vo.PmsMilestoneVO;

/**
 * 里程碑信息Service接口
 *
 * @author shan
 * @date 2025-11-18
 */
public interface IPmsMilestoneService extends IService<PmsMilestone> {

    /**
     * 分页查询里程碑信息列表
     *
     * @param dto 查询条件
     * @return 分页结果
     */
    IPage<PmsMilestoneVO> selectPmsMilestonePage(PmsMilestoneDTO dto);

    /**
     * 查询里程碑详细信息
     *
     * @param id 主键ID
     * @return 里程碑VO
     */
    PmsMilestoneVO selectPmsMilestoneById(Long id);

    /**
     * 新增里程碑
     *
     * @param entity 实体
     * @return 结果
     */
    boolean insertPmsMilestone(PmsMilestone entity);

    /**
     * 修改里程碑
     *
     * @param entity 实体
     * @return 结果
     */
    boolean updatePmsMilestone(PmsMilestone entity);

    /**
     * 批量删除（逻辑删除）
     *
     * @param ids 主键集合
     * @return 结果
     */
    boolean deletePmsMilestoneByIds(Long[] ids);

    /**
     * 删除单个（逻辑删除）
     *
     * @param id 主键
     * @return 结果
     */
    boolean deletePmsMilestoneById(Long id);
}




