package com.gg.grp.projectTag.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.projectTag.dto.UserTagDTO;
import com.gg.grp.projectTag.mapStruct.UserTagEDMapStruct;
import com.gg.grp.projectTag.mapper.UserTagEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.projectTag.model.UserTagEntity;
import com.gg.grp.projectTag.service.UserTagEntityService;

/**
 * @author: WangPeng
 * @createTime: 2026/02/25 9:30
 * @description:
 * @version: v1.0
 */
@Service
@RequiredArgsConstructor
public class UserTagEntityServiceImpl extends ServiceImpl<UserTagEntityMapper, UserTagEntity> implements UserTagEntityService {

    private final UserTagEDMapStruct mapStruct;
    private final UserTagEntityMapper userTagEntityMapper;
    
    @Override
    public int updateBatch(List<UserTagEntity> list) {
        return baseMapper.updateBatch(list);
    }
    
    @Override
    public int updateBatchSelective(List<UserTagEntity> list) {
        return baseMapper.updateBatchSelective(list);
    }
    
    @Override
    public int batchInsert(List<UserTagEntity> list) {
        return baseMapper.batchInsert(list);
    }

    @Override
    public List<UserTagDTO> queryByUserId() {
        LambdaQueryWrapper<UserTagEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserTagEntity::getUserId, LoginInfo.getCurrEmployeeCode());
        List<UserTagEntity> list = list(wrapper);
        return mapStruct.toDTO(list);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<UserTagDTO> updateTagList( List<UserTagDTO> tagList) {
        if (tagList == null || tagList.isEmpty()) {
            return Collections.emptyList();
        }
        
        // 验证用户权限：只能操作自己的标签
        List<UserTagEntity> existingTags = validateUserTags(LoginInfo.getCurrEmployeeCode(), tagList);
        
        // 批量更新
        List<UserTagEntity> entitiesToUpdate = mapStruct.toEntity(tagList);
        for (UserTagEntity entity : entitiesToUpdate) {
            entity.setUpdateTime(LocalDateTime.now());
            // 确保用户ID不被修改
            entity.setUserId(LoginInfo.getCurrEmployeeCode());
        }
        
        updateBatchById(entitiesToUpdate);
        
        // 返回更新后的数据
        return mapStruct.toDTO(entitiesToUpdate);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<UserTagDTO> updateTag( UserTagDTO tag) {
        if (tag == null || tag.getId() == null) {
            throw new IllegalArgumentException("标签ID不能为空");
        }
        
        // 验证标签是否存在且属于该用户
        UserTagEntity existingTag = getById(tag.getId());
        if (existingTag == null) {
            throw new RuntimeException("标签不存在");
        }
        
        if (!LoginInfo.getCurrEmployeeCode().equals(existingTag.getUserId())) {
            throw new RuntimeException("无权操作他人的标签");
        }
        
        // 更新标签信息
        UserTagEntity entityToUpdate = mapStruct.toEntity(tag);
        entityToUpdate.setUpdateTime(LocalDateTime.now());
        entityToUpdate.setUserId(LoginInfo.getCurrEmployeeCode());
        
        updateById(entityToUpdate);
        
        // 返回更新后的数据
        return queryByUserId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<UserTagDTO> addTagList( List<UserTagDTO> tagList) {
        if (tagList == null || tagList.isEmpty()) {
            return Collections.emptyList();
        }
        
        // 转换为实体并设置基础信息
        List<UserTagEntity> entitiesToSave = mapStruct.toEntity(tagList);
        LocalDateTime now = LocalDateTime.now();
        
        for (UserTagEntity entity : entitiesToSave) {
            entity.setUserId(LoginInfo.getCurrEmployeeCode());
            entity.setCreateTime(now);
            entity.setUpdateTime(now);
        }
        
        // 批量保存
        saveBatch(entitiesToSave);
        
        // 返回保存后的数据
        return mapStruct.toDTO(entitiesToSave);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<UserTagDTO> addTag( UserTagDTO tag) {
        if (tag == null) {
            throw new IllegalArgumentException("标签信息不能为空");
        }
        
        // 设置基础信息
        UserTagEntity entityToSave = mapStruct.toEntity(tag);
        LocalDateTime now = LocalDateTime.now();
        
        entityToSave.setUserId(LoginInfo.getCurrEmployeeCode());
        entityToSave.setCreateTime(now);
        entityToSave.setUpdateTime(now);
        
        // 保存
        save(entityToSave);
        
        // 返回保存后的数据
        return queryByUserId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<UserTagDTO> deleteTagList( List<UserTagDTO> tagList) {
        if (tagList == null || tagList.isEmpty()) {
            return Collections.emptyList();
        }
        
        // 验证用户权限
        List<UserTagEntity> existingTags = validateUserTags(LoginInfo.getCurrEmployeeCode(), tagList);
        
        // 获取要删除的ID列表
        List<String> idsToDelete = existingTags.stream()
                .map(UserTagEntity::getId)
                .collect(Collectors.toList());
        
        // 删除标签
        removeBatchByIds(idsToDelete);
        
        // 返回删除前的数据
        return mapStruct.toDTO(existingTags);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteTag( UserTagDTO tag) {
        if (tag == null || tag.getId() == null) {
            throw new IllegalArgumentException("标签ID不能为空");
        }
        
        // 验证标签是否存在且属于该用户
        UserTagEntity existingTag = getById(tag.getId());
        if (existingTag == null) {
            throw new RuntimeException("标签不存在");
        }
        
        if (!LoginInfo.getCurrEmployeeCode().equals(existingTag.getUserId())) {
            throw new RuntimeException("无权操作他人的标签");
        }
        
        // 删除标签
        return removeById(tag.getId());
        
    }
    
    /**
     * 验证用户对标签的操作权限
     * @param userId 用户ID
     * @param tagList 标签列表
     * @return 验证通过的标签实体列表
     */
    private List<UserTagEntity> validateUserTags(String userId, List<UserTagDTO> tagList) {
        List<BigDecimal> tagIds = tagList.stream()
                .map(UserTagDTO::getId)
                .filter(id -> id != null)
                .collect(Collectors.toList());
        
        if (tagIds.isEmpty()) {
            throw new IllegalArgumentException("标签ID列表不能为空");
        }
        
        // 查询现有的标签
        List<UserTagEntity> existingTags = listByIds(tagIds);
        
        if (existingTags.size() != tagIds.size()) {
            throw new RuntimeException("部分标签不存在");
        }
        
        // 验证所有权
        for (UserTagEntity tag : existingTags) {
            if (!userId.equals(tag.getUserId())) {
                throw new RuntimeException("无权操作他人标签，标签ID: " + tag.getId());
            }
        }
        
        return existingTags;
    }
}