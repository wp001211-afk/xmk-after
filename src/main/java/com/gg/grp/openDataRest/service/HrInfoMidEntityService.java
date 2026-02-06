package com.gg.grp.openDataRest.service;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.gg.grp.openDataRest.model.HrInfoMidEntity;
import com.baomidou.mybatisplus.extension.service.IService;
    /**
 * @author: WangPeng
 * @createTime: 2026/01/27 9:26
 * @description:
 * @version: v1.0
 */
public interface HrInfoMidEntityService extends IService<HrInfoMidEntity>{


    int updateBatch(List<HrInfoMidEntity> list);

    int updateBatchSelective(List<HrInfoMidEntity> list);

    int batchInsert(List<HrInfoMidEntity> list);

    List<HrInfoMidEntity> voChangeHrInfo(Object obj);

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
