package com.gg.grp.project.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.project.dto.PmsXmbgxzDTO;
import com.gg.grp.project.model.PmsXmbgxzEntity;

import java.util.List;

/**
 * 项目变更小组 Service
 */
public interface PmsXmbgxzEntityService extends IService<PmsXmbgxzEntity> {
    
    /**
     * 保存项目变更小组列表
     * @param xmbgxzDTOList 项目变更小组列表
     * @param djbh 单据编号
     * @param xmbh 项目编号
     * @return 项目变更小组列表
     */
    List<PmsXmbgxzDTO> saveList(List<PmsXmbgxzDTO> xmbgxzDTOList, String djbh, String xmbh);
    
    /**
     * 更新项目变更小组列表
     * @param xmbgxzDTOList 项目变更小组列表
     * @param djbh 单据编号
     * @param xmbh 项目编号
     * @return 项目变更小组列表
     */
    List<PmsXmbgxzDTO> updateList(List<PmsXmbgxzDTO> xmbgxzDTOList, String djbh, String xmbh);
    
    /**
     * 根据单据编号查询
     * @param djbh 单据编号
     * @return 项目变更小组列表
     */
    List<PmsXmbgxzDTO> findByDjbh(String djbh);
    
    /**
     * 根据单据编号删除
     * @param djbh 单据编号
     */
    void deleteByDjbh(String djbh);
}

