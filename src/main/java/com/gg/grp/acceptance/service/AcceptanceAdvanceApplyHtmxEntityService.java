package com.gg.grp.acceptance.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.acceptance.dto.AcceptanceAdvanceApplyHtmxDTO;
import com.gg.grp.acceptance.model.AcceptanceAdvanceApplyHtmxEntity;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/04/17 17:50
 * @description:
 * @version: v1.0
 */
public interface AcceptanceAdvanceApplyHtmxEntityService extends IService<AcceptanceAdvanceApplyHtmxEntity> {

    int updateBatch(List<AcceptanceAdvanceApplyHtmxEntity> list);

    int updateBatchSelective(List<AcceptanceAdvanceApplyHtmxEntity> list);

    int batchInsert(List<AcceptanceAdvanceApplyHtmxEntity> list);

    AcceptanceAdvanceApplyHtmxEntity selectByPrimaryKey(Integer id);

    List<AcceptanceAdvanceApplyHtmxDTO> saveList(List<AcceptanceAdvanceApplyHtmxDTO> acceptanceAdvanceApplyHtmxDTOS, String djbh);

    List<AcceptanceAdvanceApplyHtmxDTO> updateList(List<AcceptanceAdvanceApplyHtmxDTO> acceptanceAdvanceApplyHtmxDTOS, String djbh);

    List<AcceptanceAdvanceApplyHtmxDTO> findByDjbh(String djbh);

    void del(String djbh);
}
