package com.gg.grp.project.service;

import com.gg.grp.budget.dto.HbgJxmbDTO;
import com.gg.grp.project.dto.PmsNdJxDTO;
import com.gg.grp.project.model.PmsNdjxEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.project.service.impl.PmsNdjxEntityServiceImpl;

/**
* @author 123
* @description 针对表【PMS_NDJX(项目申报——年度绩效表)】的数据库操作Service
* @createDate 2026-01-08 19:08:54
*/
public interface PmsNdjxEntityService extends IService<PmsNdjxEntity> {

    PmsNdJxDTO saveOne(PmsNdJxDTO dto, String xmbh);

    PmsNdJxDTO updateOne(PmsNdJxDTO dto, String xmbh);

    PmsNdJxDTO findByDjbh(String xmbh);

    void del(String djbh);

}
