package com.gg.grp.projectTag.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gg.grp.projectTag.dto.TagProjectDTO;
import com.gg.grp.projectTag.mapStruct.TagProjectEDMapStruct;
import com.gg.grp.projectTag.mapper.TagProjectEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.projectTag.model.TagProjectEntity;
import com.gg.grp.projectTag.service.TagProjectEntityService;
/**
 * @author: WangPeng
 * @createTime: 2026/02/25 9:29
 * @description:
 * @version: v1.0
 */
@Service
@RequiredArgsConstructor
public class TagProjectEntityServiceImpl extends ServiceImpl<TagProjectEntityMapper, TagProjectEntity> implements TagProjectEntityService {

    private final TagProjectEntityMapper tagProjectEntityMapper;

    private final TagProjectEDMapStruct mapStruct;

    @Override
    public int updateBatch(List<TagProjectEntity> list) {
        return baseMapper.updateBatch(list);
    }
    @Override
    public int updateBatchSelective(List<TagProjectEntity> list) {
        return baseMapper.updateBatchSelective(list);
    }
    @Override
    public int batchInsert(List<TagProjectEntity> list) {
        return baseMapper.batchInsert(list);
    }

    @Override
    public List<TagProjectDTO> queryByTagId(String tagId) {
        if (tagId == null || tagId.trim().isEmpty()) {
            return Collections.emptyList();
        }
        
        LambdaQueryWrapper<TagProjectEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(TagProjectEntity::getTagId, new BigDecimal(tagId));
        wrapper.orderByAsc(TagProjectEntity::getSortOrder);
        
        return mapStruct.toDTO(list(wrapper));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<TagProjectDTO> save(List<TagProjectDTO> list, String tagId) {
        if (list == null || list.isEmpty() || tagId == null || tagId.trim().isEmpty()) {
            return Collections.emptyList();
        }
        

        LocalDateTime now = LocalDateTime.now();
        List<TagProjectEntity> entityList = mapStruct.toEntity(list);

        // 设置基础信息
        for (TagProjectEntity entity : entityList) {
            entity.setTagId(tagId);
            entity.setCreateTime(now);
            entity.setUpdateTime(now);
            
            // 如果没有设置排序号，默认按顺序递增
            if (entity.getSortOrder() == null) {
                entity.setSortOrder(0);
            }
            save( entity);
        }
        

        return queryByTagId(tagId);

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<TagProjectDTO> update(List<TagProjectDTO> list, String tagId) {
        if (list == null || list.isEmpty() || tagId == null || tagId.trim().isEmpty()) {
            return Collections.emptyList();
        }

        LocalDateTime now = LocalDateTime.now();
        
        // 验证数据有效性并设置更新信息
        List<String> idsToUpdate = list.stream()
                .filter(entity -> entity.getId() != null)
                .map(TagProjectDTO::getId)
                .collect(Collectors.toList());
        
        if (idsToUpdate.isEmpty()) {
            throw new IllegalArgumentException("更新列表中必须包含有效的ID");
        }
        
        // 验证这些记录是否都属于指定的标签
        List<TagProjectEntity> existingEntities = listByIds(idsToUpdate);
        if (existingEntities.size() != idsToUpdate.size()) {
            throw new RuntimeException("部分记录不存在");
        }
        
        for (TagProjectEntity existing : existingEntities) {
            if (!tagId.equals(existing.getTagId())) {
                throw new RuntimeException("无权操作不属于该标签的项目记录，ID: " + existing.getId());
            }
        }

        List<TagProjectEntity> listToUpdate = mapStruct.toEntity(list);
        // 设置更新信息
        for (TagProjectEntity entity : listToUpdate) {
            if (entity.getId() != null) {
                entity.setTagId(tagId);
                entity.setUpdateTime(now);
            }
        }
        
        // 批量更新
        updateBatchById(listToUpdate);

        return queryByTagId(tagId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean delete(List<TagProjectDTO> list, String tagId) {
        if (list == null || list.isEmpty() || tagId == null || tagId.trim().isEmpty()) {
            return false;
        }
        
        BigDecimal tagIdDecimal = new BigDecimal(tagId);
        
        // 获取要删除的ID列表
        List<String> idsToDelete = list.stream()
                .filter(entity -> entity.getId() != null)
                .map(TagProjectDTO::getId)
                .collect(Collectors.toList());
        
        if (idsToDelete.isEmpty()) {
            return false;
        }
        
        // 验证这些记录是否都属于指定的标签
        List<TagProjectEntity> existingEntities = listByIds(idsToDelete);
        if (existingEntities.size() != idsToDelete.size()) {
            throw new RuntimeException("部分记录不存在");
        }
        
        for (TagProjectEntity existing : existingEntities) {
            if (!tagIdDecimal.equals(existing.getTagId())) {
                throw new RuntimeException("无权删除不属于该标签的项目记录，ID: " + existing.getId());
            }
        }
        
        // 删除记录
        return removeBatchByIds(idsToDelete);

    }
}
