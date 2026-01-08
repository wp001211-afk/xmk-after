package com.gg.grp.budget.service;

import com.gg.grp.budget.dto.HbgXmgsDTO;
import com.gg.grp.budget.model.HbgXmgsEntity;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 123
* @description 针对表【HGB_XMGS(预算申报- 项目概述表)】的数据库操作Service
* @createDate 2026-01-07 10:49:03
*/
public interface HbgXmgsEntityService extends IService<HbgXmgsEntity> {

    HbgXmgsDTO saveOne(HbgXmgsDTO hbgXmgsDTO, String xmbh, String ysbh);

    HbgXmgsDTO updateOne(HbgXmgsDTO hbgXmgsDTO, String xmbh, String ysbh);

    HbgXmgsDTO findByDjbh(String djbh);

    void del( String xmbh);

}
