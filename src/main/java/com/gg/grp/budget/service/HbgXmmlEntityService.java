package com.gg.grp.budget.service;

import com.gg.grp.budget.dto.HbgXmmlDTO;
import com.gg.grp.budget.model.HbgXmmlEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 123
* @description 针对表【HBG_XMML(预算申报——项目目录表)】的数据库操作Service
* @createDate 2026-01-07 10:49:03
*/
public interface HbgXmmlEntityService extends IService<HbgXmmlEntity> {

    HbgXmmlDTO saveOne(HbgXmmlDTO hbgXmmlDTO, String djbh);

    HbgXmmlDTO updateOne(HbgXmmlDTO hbgXmmlDTO, String djbh);

    HbgXmmlDTO findByDjbh(String djbh);

    void del(String xmbh);

    String selectMaxDjbh();

}
