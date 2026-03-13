package com.gg.grp.projectTag.service;

import java.util.List;

import com.gg.grp.projectTag.dto.TagProjectDTO;
import com.gg.grp.projectTag.model.TagProjectEntity;
import com.baomidou.mybatisplus.extension.service.IService;
    /**
 * @author: WangPeng
 * @createTime: 2026/02/25 9:29
 * @description:
 * @version: v1.0
 */
public interface TagProjectEntityService extends IService<TagProjectEntity>{


    int updateBatch(List<TagProjectEntity> list);

    int updateBatchSelective(List<TagProjectEntity> list);

    int batchInsert(List<TagProjectEntity> list);

    List<TagProjectDTO> queryByTagId(String tagId);

    List<TagProjectDTO> save(List<TagProjectDTO> list, String tagId);

    List<TagProjectDTO> update(List<TagProjectDTO> list, String tagId);

    Boolean delete(List<TagProjectDTO> list, String tagId);

}
