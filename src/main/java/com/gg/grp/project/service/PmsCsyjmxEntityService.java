package com.gg.grp.project.service;

import com.gg.grp.budget.dto.HbgJfbDTO;
import com.gg.grp.project.dto.PmsCsyjDTO;
import com.gg.grp.project.model.PmsCsyjmxEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 123
* @description 针对表【PMS_CSYJMX(项目申报-测算依据明细表（对应预算申报时的项目明细）)】的数据库操作Service
* @createDate 2026-01-08 19:08:54
*/
public interface PmsCsyjmxEntityService extends IService<PmsCsyjmxEntity> {


    List<PmsCsyjDTO> insertList(List<PmsCsyjDTO> list, String xmbh);

    List<PmsCsyjDTO> updateList(List<PmsCsyjDTO> list, String xmbh);

    List<PmsCsyjDTO> findByDjbh(String xmbh);

    void del( String xmbh);

}
