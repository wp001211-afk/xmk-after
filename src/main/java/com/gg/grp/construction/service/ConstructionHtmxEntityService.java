package com.gg.grp.construction.service;

import com.gg.grp.construction.dto.ConstructionHtmxDTO;
import com.gg.grp.construction.dto.ConstructionPlanDTO;
import com.gg.grp.construction.model.ConstructionHtmxEntity;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.IService;
    /**
 * @author: WangPeng
 * @createTime: 2026/03/24 8:45
 * @description:
 * @version: v1.0
 */
public interface ConstructionHtmxEntityService extends IService<ConstructionHtmxEntity>{


    int updateBatch(List<ConstructionHtmxEntity> list);

    int updateBatchSelective(List<ConstructionHtmxEntity> list);

    int batchInsert(List<ConstructionHtmxEntity> list);

    List<ConstructionHtmxDTO> findByDjbh(String djbh);

    List<ConstructionHtmxDTO> saveList(List<ConstructionHtmxDTO> dtos, String djbh);

    List<ConstructionHtmxDTO> updateList(List<ConstructionHtmxDTO> dtos, String djbh);

    void del(String djbh);
}
