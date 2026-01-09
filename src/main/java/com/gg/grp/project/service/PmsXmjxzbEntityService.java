package com.gg.grp.project.service;

import com.gg.grp.budget.dto.HbgYsjxzbDTO;
import com.gg.grp.project.dto.PmsXmjxzbDTO;
import com.gg.grp.project.model.PmsXmjxzbEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 123
* @description 针对表【PMS_XMJXZB(项目绩效指标表)】的数据库操作Service
* @createDate 2026-01-08 19:08:54
*/
public interface PmsXmjxzbEntityService extends IService<PmsXmjxzbEntity> {

    List<PmsXmjxzbDTO> insertList(List<PmsXmjxzbDTO> list, String xmbh);

    List<PmsXmjxzbDTO> updateList(List<PmsXmjxzbDTO> list, String xmbh);

    List<PmsXmjxzbDTO> findByDjbh(String xmbh);

    void del( String djbh);



}
