package com.gg.grp.projectBaseConfig.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.projectBaseConfig.model.dto.PmsProjectSwitchDTO;
import com.gg.grp.projectBaseConfig.model.pojo.PmsProjectSwitch;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目库开关配置Mapper接口
 * 
 * @author shan
 * @date 2025-11-11
 */
public interface PmsProjectSwitchMapper extends BaseMapper<PmsProjectSwitch>
{
    /**
     * 查询项目库开关配置
     *
     * @param id 项目库开关配置主键
     * @return 项目库开关配置
     */
    PmsProjectSwitch selectPmsProjectSwitchById(@Param("id") Long id);

    /**
     * 查询项目库开关配置列表
     * 
     * @param pmsProjectSwitchDTO 项目库开关配置
     * @return 项目库开关配置集合
     */
    List<PmsProjectSwitch> selectPmsProjectSwitchList(PmsProjectSwitchDTO pmsProjectSwitchDTO);

    /**
     * 新增项目库开关配置
     * 
     * @param pmsProjectSwitch 项目库开关配置
     * @return 结果
     */
    int insertPmsProjectSwitch(PmsProjectSwitch pmsProjectSwitch);

    /**
     * 修改项目库开关配置
     * 
     * @param pmsProjectSwitch 项目库开关配置
     * @return 结果
     */
    int updatePmsProjectSwitch(PmsProjectSwitch pmsProjectSwitch);

    /**
     * 删除项目库开关配置
     * 
     * @param id 项目库开关配置主键
     * @return 结果
     */
    int deletePmsProjectSwitchById(Long id);

    /**
     * 批量删除项目库开关配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deletePmsProjectSwitchByIds(Long[] ids);
}
