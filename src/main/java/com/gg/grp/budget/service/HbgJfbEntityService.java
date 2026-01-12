package com.gg.grp.budget.service;

import com.gg.grp.budget.dto.HbgJfbDTO;
import com.gg.grp.budget.model.HbgJfbEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 123
* @description 针对表【HBG_JFB(预算经费明细表——（与项目明细对应）)】的数据库操作Service
* @createDate 2026-01-07 10:49:03
*/
public interface HbgJfbEntityService extends IService<HbgJfbEntity> {

    List<HbgJfbDTO> insertList(List<HbgJfbDTO> list, String xmbh,String ysbh);

    List<HbgJfbDTO> updateList(List<HbgJfbDTO> list, String xmbh,String ysbh);

    List<HbgJfbDTO> findByDjbh(String djbh);

    void del( String djbh);

}
