package com.gg.grp.budget.service;

import com.gg.grp.budget.dto.HbgJfbDTO;
import com.gg.grp.budget.dto.HbgYsjxzbDTO;
import com.gg.grp.budget.model.HbgYsjxzbEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 123
* @description 针对表【HBG_YSJXZB(预算绩效指标表)】的数据库操作Service
* @createDate 2026-01-07 10:49:03
*/
public interface HbgYsjxzbEntityService extends IService<HbgYsjxzbEntity> {

    List<HbgYsjxzbDTO> insertList(List<HbgYsjxzbDTO> list, String xmbh, String djbh);

    List<HbgYsjxzbDTO> updateList(List<HbgYsjxzbDTO> list, String xmbh,String djbh);

    List<HbgYsjxzbDTO> findByDjbh(String djbh);

    void del( String djbh);

}
