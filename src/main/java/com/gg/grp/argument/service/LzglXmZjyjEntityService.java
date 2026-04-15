package com.gg.grp.argument.service;

import java.util.List;

import com.gg.grp.argument.dto.LzglXmZjyjDTO;
import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.model.LzglXmZjyjEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.argument.vo.LzglXmZjyjVO;

/**
 * @author: WangPeng
 * @createTime: 2026/04/13 15:41
 * @description:
 * @version: v1.0
 */
public interface LzglXmZjyjEntityService extends IService<LzglXmZjyjEntity>{


    int updateBatch(List<LzglXmZjyjEntity> list);

    int updateBatchSelective(List<LzglXmZjyjEntity> list);

    int batchInsert(List<LzglXmZjyjEntity> list);

    List<LzglXmZjyjDTO> saveList(List<LzglXmZjyjDTO> zjyjDTOS,String djbh,String xmbh);

    List<LzglXmZjyjDTO> updateList(List<LzglXmZjyjDTO> zjyjDTOS, String djbh,String xmbh);

    List<LzglXmZjyjDTO> findByDjbh(String djbh,String xmbh);

    void del( String djbh,String xmbh);
}
