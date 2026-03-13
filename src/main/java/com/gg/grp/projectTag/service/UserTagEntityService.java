package com.gg.grp.projectTag.service;

import com.gg.grp.projectTag.dto.UserTagDTO;
import com.gg.grp.projectTag.model.UserTagEntity;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.IService;
    /**
 * @author: WangPeng
 * @createTime: 2026/02/25 9:30
 * @description:
 * @version: v1.0
 */
public interface UserTagEntityService extends IService<UserTagEntity>{


    int updateBatch(List<UserTagEntity> list);

    int updateBatchSelective(List<UserTagEntity> list);

    int batchInsert(List<UserTagEntity> list);

    List<UserTagDTO> queryByUserId();

    List<UserTagDTO> updateTagList( List<UserTagDTO> tagList);

    List<UserTagDTO> updateTag( UserTagDTO tag);

    List<UserTagDTO> addTagList( List<UserTagDTO> tagList);

    List<UserTagDTO> addTag( UserTagDTO tag);

    List<UserTagDTO> deleteTagList( List<UserTagDTO> tagList);

    Boolean deleteTag( UserTagDTO tag);

}
