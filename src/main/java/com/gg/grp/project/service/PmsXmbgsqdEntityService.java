package com.gg.grp.project.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.github.pagehelper.PageInfo;
import com.gg.grp.project.dto.PmsXmbgsqdDTO;
import com.gg.grp.project.model.PmsXmbgsqdEntity;
import com.gg.grp.project.param.XmbgsqdQueryParams;

import java.util.List;

/**
 * 项目变更申请单 Service
 */
public interface PmsXmbgsqdEntityService extends IService<PmsXmbgsqdEntity> {
    
    /**
     * 插入项目变更申请单
     * @param xmbgsqdDTO 参数
     * @return 项目变更申请单DTO
     */
    PmsXmbgsqdDTO insert(PmsXmbgsqdDTO xmbgsqdDTO);
    
    /**
     * 更新项目变更申请单
     * @param xmbgsqdDTO 参数
     * @return 项目变更申请单DTO
     */
    PmsXmbgsqdDTO update(PmsXmbgsqdDTO xmbgsqdDTO);
    
    /**
     * 根据单据编号查询
     * @param djbh 单据编号
     * @return 项目变更申请单DTO
     */
    PmsXmbgsqdDTO selectByDjbh(String djbh);
    
    /**
     * 根据单据编号删除
     * @param djbh 单据编号
     */
    void deleteByDjbh(String djbh);
    
    /**
     * 分页查询项目变更申请单列表
     * @param queryParams 查询参数
     * @return 分页结果
     */
    PageInfo<PmsXmbgsqdDTO> queryList(XmbgsqdQueryParams queryParams);
    
    /**
     * 根据项目编号查询变更申请单集合
     * @param xmbh 项目编号
     * @return 变更申请单DTO列表
     */
    List<PmsXmbgsqdDTO> findByXmbh(String xmbh);
}

