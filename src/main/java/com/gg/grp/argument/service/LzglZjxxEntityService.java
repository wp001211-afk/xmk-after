package com.gg.grp.argument.service;

import com.gg.grp.argument.dto.LzglZjxxDTO;
import com.gg.grp.argument.model.LzglZjxxEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 123
* @description 针对表【LZGL_ZJXX(论证管理——专家信息)】的数据库操作Service
* @createDate 2025-11-28 10:25:28
*/
public interface LzglZjxxEntityService extends IService<LzglZjxxEntity> {


    List<LzglZjxxDTO> findByDjbh( String djbh);

    List<LzglZjxxDTO> saveList(List<LzglZjxxDTO> lzglZjxxEntityList, String mlid, String xmbh);

    List<LzglZjxxDTO> updateList(List<LzglZjxxDTO> lzglZjxxEntityList, String mlid, String xmbh);

    void del(String xmbh);
}
