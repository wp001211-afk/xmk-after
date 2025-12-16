package com.gg.grp.construction.service;

import com.gg.grp.construction.dto.ConstructionPlanDTO;
import com.gg.grp.construction.model.ConstructionPlanEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.contract.dto.ContractProjectGlmxDTO;

import java.util.List;

/**
* @author 123
* @description 针对表【CONSTRUCTION_PROJECT_PLAN(建设—项目主体计划)】的数据库操作Service
* @createDate 2025-12-16 09:26:36
*/
public interface ConstructionPlanEntityService extends IService<ConstructionPlanEntity> {

    List<ConstructionPlanDTO> findByDjbh(String djbh);

    List<ConstructionPlanDTO> saveList(List<ConstructionPlanDTO> contractProjectGlmxDTOS, String djbh);

    List<ConstructionPlanDTO> updateList(List<ConstructionPlanDTO> contractProjectGlmxDTOS, String djbh);

    void del(String djbh);

}
