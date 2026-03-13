package com.gg.grp.openDataRest.service;

import java.util.List;
import java.util.Map;

import com.gg.grp.openDataRest.model.HrInfoGrtxfsEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.openDataRest.model.HrInfoMidEntity;

/**
 * @author: WangPeng
 * @createTime: 2026/02/24 11:01
 * @description:
 * @version: v1.0
 */
public interface HrInfoGrtxfsEntityService extends IService<HrInfoGrtxfsEntity>{


    int updateBatch(List<HrInfoGrtxfsEntity> list);

    int updateBatchSelective(List<HrInfoGrtxfsEntity> list);

    int batchInsert(List<HrInfoGrtxfsEntity> list);

    List<HrInfoGrtxfsEntity> voChangeInfo(Object obj);
    /**
     * 增量更新：只插入新数据或更新修改的数据
     * @param params 查询参数
     * @return 影响的记录数量
     */
    int incrementalUpdate(Map<String, String> params);

    /**
     * 全量更新：清空现有数据并重新插入所有数据
     * @param params 查询参数
     * @return 插入的记录数量
     */
    int fullUpdate(Map<String, String> params);
}
