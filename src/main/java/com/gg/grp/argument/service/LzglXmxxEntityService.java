package com.gg.grp.argument.service;

import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.model.LzglXmxxEntity;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 123
* @description 针对表【LZGL_XMXX(论证管理——项目信息)】的数据库操作Service
* @createDate 2025-11-28 10:25:28
*/
public interface LzglXmxxEntityService extends IService<LzglXmxxEntity> {


    List<LzglXmxxDTO> saveList(List<LzglXmxxDTO> lzglXmxxDTOS, String mlid, String djbh,Integer djlx);

    List<LzglXmxxDTO> updateList(List<LzglXmxxDTO> lzglXmxxDTOS, String mlid, String djbh,Integer djlx);

    List<LzglXmxxDTO> findByDjbh(String djbh);

    void del( String djbh);

    LzglXmxxDTO findByXmbh(String xmbh);

    LzglXmxxDTO findByXmbh(String xmbh,Integer djlx);

    LzglXmxxDTO findByXmbh(String djbh,String xmbh);
}
