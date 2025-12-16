package com.gg.grp.construction.service;

import com.gg.grp.construction.dto.ConstructionContentDTO;
import com.gg.grp.construction.model.ConstructionContentEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.contract.dto.ContractProjectGlmxDTO;

import java.util.List;

/**
* @author 123
* @description 针对表【CONSTRUCTION_PROJECT_CONTENT(建设——项目内容表)】的数据库操作Service
* @createDate 2025-12-16 09:26:36
*/
public interface ConstructionContentEntityService extends IService<ConstructionContentEntity> {


    List<ConstructionContentDTO> findByDjbh(String djbh);

    List<ConstructionContentDTO> saveList(List<ConstructionContentDTO> constructionContentDTOS, String djbh);

    List<ConstructionContentDTO> updateList(List<ConstructionContentDTO> constructionContentDTOS, String djbh);

    void del(String djbh);

}
