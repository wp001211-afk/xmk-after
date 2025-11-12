package com.gg.grp.projectBaseConfig.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.projectBaseConfig.model.dto.PmsProjectSwitchDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsProjectSwitch;
import com.gg.grp.projectBaseConfig.model.vo.PmsProjectSwitchVO;

/**
 * 项目库开关配置Service接口
 * 
 * @author shan
 * @date 2025-11-11
 */
public interface IPmsProjectSwitchService extends IService<PmsProjectSwitch>
{
    /**
     * 分页查询项目库开关配置列表
     * 
     * @param dto 查询条件
     * @return 分页结果
     */
    IPage<PmsProjectSwitchVO> selectPmsProjectSwitchPage(PmsProjectSwitchDTO dto);

    /**
     * 查询项目库开关配置详情
     * 
     * @param id 项目库开关配置主键
     * @return 项目库开关配置VO
     */
    PmsProjectSwitchVO selectPmsProjectSwitchById(Long id);

    /**
     * 新增项目库开关配置
     * 
     * @param pmsProjectSwitch 项目库开关配置
     * @return 结果
     */
    boolean insertPmsProjectSwitch(PmsProjectSwitch pmsProjectSwitch);

    /**
     * 修改项目库开关配置
     * 
     * @param pmsProjectSwitch 项目库开关配置
     * @return 结果
     */
    boolean updatePmsProjectSwitch(PmsProjectSwitch pmsProjectSwitch);

    /**
     * 批量删除项目库开关配置（逻辑删除）
     * 
     * @param ids 需要删除的项目库开关配置主键集合
     * @return 结果
     */
    boolean deletePmsProjectSwitchByIds(Long[] ids);

    /**
     * 删除项目库开关配置信息（逻辑删除）
     * 
     * @param id 项目库开关配置主键
     * @return 结果
     */
    boolean deletePmsProjectSwitchById(Long id);
}
