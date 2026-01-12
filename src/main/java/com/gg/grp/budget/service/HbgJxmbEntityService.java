package com.gg.grp.budget.service;

import com.gg.grp.budget.dto.HbgJxmbDTO;
import com.gg.grp.budget.model.HbgJxmbEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 123
* @description 针对表【HBG_JXMB(预算申报-绩效目标表（对应预算申报时的年度绩效表）)】的数据库操作Service
* @createDate 2026-01-07 10:49:03
*/
public interface HbgJxmbEntityService extends IService<HbgJxmbEntity> {


    HbgJxmbDTO saveOne(HbgJxmbDTO hbgJxmbDTO, String xmbh, String djbh);

    HbgJxmbDTO updateOne(HbgJxmbDTO hbgJxmbDTO, String xmbh, String djbh);

    HbgJxmbDTO findByDjbh(String djbh);

    void del(String djbh);
}
