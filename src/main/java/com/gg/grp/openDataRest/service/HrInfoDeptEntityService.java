package com.gg.grp.openDataRest.service;

import java.util.List;
import java.util.Map;

import com.gg.grp.openDataRest.model.HrInfoDeptEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.openDataRest.model.HrInfoGrtxfsEntity;

/**
 * @author: WangPeng
 * @createTime: 2026/02/27 9:05
 * @description:
 * @version: v1.0
 */
public interface HrInfoDeptEntityService extends IService<HrInfoDeptEntity>{


    int updateBatch(List<HrInfoDeptEntity> list);

    int updateBatchSelective(List<HrInfoDeptEntity> list);

    int batchInsert(List<HrInfoDeptEntity> list);

    List<HrInfoDeptEntity> voChangeInfo(Object obj);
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
