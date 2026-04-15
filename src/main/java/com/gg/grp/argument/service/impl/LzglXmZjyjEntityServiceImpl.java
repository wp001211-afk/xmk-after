package com.gg.grp.argument.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.gg.grp.argument.dto.LzglXmZjyjDTO;
import com.gg.grp.argument.dto.LzglZjxxDTO;
import com.gg.grp.argument.mapStruct.LzglXmZjyjEDMapStruct;
import com.gg.grp.argument.service.LzglZjxxEntityService;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.*;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.gg.grp.argument.mapper.LzglXmZjyjEntityMapper;
import com.gg.grp.argument.model.LzglXmZjyjEntity;
import com.gg.grp.argument.service.LzglXmZjyjEntityService;
/**
 * @author: WangPeng
 * @createTime: 2026/04/13 15:41
 * @description:
 * @version: v1.0
 */
@Service
public class LzglXmZjyjEntityServiceImpl extends ServiceImpl<LzglXmZjyjEntityMapper, LzglXmZjyjEntity> implements LzglXmZjyjEntityService{

    @Autowired
    private LzglXmZjyjEDMapStruct mapStruct;
    @Autowired
    private LzglZjxxEntityService lzglZjxxEntityService;

    @Override
    public int updateBatch(List<LzglXmZjyjEntity> list) {
        return baseMapper.updateBatch(list);
    }
    @Override
    public int updateBatchSelective(List<LzglXmZjyjEntity> list) {
        return baseMapper.updateBatchSelective(list);
    }
    @Override
    public int batchInsert(List<LzglXmZjyjEntity> list) {
        return baseMapper.batchInsert(list);
    }

    @Override
    public List<LzglXmZjyjDTO> saveList(List<LzglXmZjyjDTO> zjyjDTOS, String djbh,String xmbh) {

        try {
            AtomicInteger xh = new AtomicInteger(1);
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            List<LzglXmZjyjDTO> dtos = zjyjDTOS.stream().peek(item -> {
                item.setGsdm(gsdm);
                item.setKjnd(kjnd);
                item.setCreatePeopleId(zydm);
                item.setCreatePeopleName(zymc);
                item.setXh((long) xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<LzglXmZjyjEntity> entities = mapStruct.toEntity(dtos);

            boolean saveResult = true;
            for(LzglXmZjyjEntity entity : entities) {
                if (entity.getZjyj()!= null && !"".equals(entity.getZjyj())){
                    saveResult = saveResult && save(entity);
                }
            }
            if(saveResult) {
                return findByDjbh(djbh,xmbh);
            } else {
                throw new RuntimeException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存失败！！");
        }
    }

    @Override
    public List<LzglXmZjyjDTO> updateList(List<LzglXmZjyjDTO> zjyjDTOS, String djbh,String xmbh) {
        try {
            // 获取当前上下文信息
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();

            // 1. 查询数据库中当前单据下的所有有效明细（未删除）
            LambdaQueryWrapper<LzglXmZjyjEntity> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(LzglXmZjyjEntity::getGsdm, gsdm)
                    .eq(LzglXmZjyjEntity::getKjnd, kjnd)
                    .eq(LzglXmZjyjEntity::getXmbh, xmbh)
                    .eq(LzglXmZjyjEntity::getDjbh, djbh)
                    .eq(LzglXmZjyjEntity::getDel, false);
            List<LzglXmZjyjEntity> dbEntities = list(queryWrapper);
            Map<Long, LzglXmZjyjEntity> dbEntityMap = dbEntities.stream()
                    .collect(Collectors.toMap(LzglXmZjyjEntity::getId, Function.identity()));

            // 2. 准备保存的实体列表，同时重新生成序号（按前端传入的顺序）
            List<LzglXmZjyjEntity> toSaveEntities = new ArrayList<>();
            Set<Long> incomingIds = new HashSet<>();

            for (int i = 0; i < zjyjDTOS.size(); i++) {
                LzglXmZjyjDTO dto = zjyjDTOS.get(i);
                // 统一重新生成序号（1 开始递增）
                dto.setXh((long) i + 1);

                // 设置公共字段
                dto.setGsdm(gsdm);
                dto.setKjnd(kjnd);
                dto.setUpdatePeopleId(zydm);
                dto.setUpdatePeopleName(zymc);
                dto.setUpdateTime(LocalDateTime.now());
                dto.setDjbh(djbh);

                if (dto.getId() != null) {
                    incomingIds.add(dto.getId());
                    // 如果存在 ID，且数据库中能找到，则作为更新记录
                    if (dbEntityMap.containsKey(dto.getId())) {
                        LzglXmZjyjEntity entity = mapStruct.toEntity(dto);
                        toSaveEntities.add(entity);
                    } else {
                        // ID 存在但数据库中没有（理论上不会发生），视为新增，需清除 ID
                        dto.setId(null);
                        LzglXmZjyjEntity entity = mapStruct.toEntity(dto);
                        toSaveEntities.add(entity);
                    }
                } else {
                    // 无 ID，新增
                    LzglXmZjyjEntity entity = mapStruct.toEntity(dto);
                    toSaveEntities.add(entity);
                }
            }

            // 3. 处理删除：数据库中有但传入列表中没有的 ID，进行逻辑删除
            List<Long> idsToDelete = dbEntities.stream()
                    .map(LzglXmZjyjEntity::getId)
                    .filter(id -> !incomingIds.contains(id))
                    .collect(Collectors.toList());
            if (!idsToDelete.isEmpty()) {
                LambdaUpdateWrapper<LzglXmZjyjEntity> deleteWrapper = new LambdaUpdateWrapper<>();
                deleteWrapper.in(LzglXmZjyjEntity::getId, idsToDelete)
                        .eq(LzglXmZjyjEntity::getGsdm, gsdm)
                        .eq(LzglXmZjyjEntity::getDjbh, djbh)
                        .eq(LzglXmZjyjEntity::getXmbh, xmbh)
                        .set(LzglXmZjyjEntity::getDel, true)
                        .set(LzglXmZjyjEntity::getUpdatePeopleId, zydm)
                        .set(LzglXmZjyjEntity::getUpdatePeopleName, zymc)
                        .set(LzglXmZjyjEntity::getUpdateTime, LocalDateTime.now());
                update(deleteWrapper);
            }

            // 4. 分批处理新增和更新
            List<LzglXmZjyjEntity> updateEntities = new ArrayList<>();
            List<LzglXmZjyjEntity> insertEntities = new ArrayList<>();
            for (LzglXmZjyjEntity entity : toSaveEntities) {
                if (entity.getId() != null && dbEntityMap.containsKey(entity.getId())) {
                    updateEntities.add(entity);
                } else {
                    insertEntities.add(entity);
                }
            }

            // 执行更新（使用 updateById 或 update 逐个更新，避免覆盖不应修改的字段）
            if (!updateEntities.isEmpty()) {
                for (LzglXmZjyjEntity entity : updateEntities) {
                    // 只更新业务字段和审计字段，避免更新 gsdm, kjnd, djbh 等关键字段
                    LambdaUpdateWrapper<LzglXmZjyjEntity> updateWrapper = new LambdaUpdateWrapper<>();
                    updateWrapper.eq(LzglXmZjyjEntity::getId, entity.getId())
                            .eq(LzglXmZjyjEntity::getGsdm, gsdm)
                            .eq(LzglXmZjyjEntity::getKjnd, kjnd)
                            .eq(LzglXmZjyjEntity::getDjbh, djbh)
                            .eq(LzglXmZjyjEntity::getXmbh, xmbh)
                            .eq(LzglXmZjyjEntity::getDel, false)
                            .set(LzglXmZjyjEntity::getXh, entity.getXh())
                            .set(LzglXmZjyjEntity::getZjyj, entity.getZjyj())
                            .set(LzglXmZjyjEntity::getZjxm, entity.getZjxm())
                            .set(LzglXmZjyjEntity::getUpdatePeopleId, entity.getUpdatePeopleId())
                            .set(LzglXmZjyjEntity::getUpdatePeopleName, entity.getUpdatePeopleName())
                            .set(LzglXmZjyjEntity::getUpdateTime, entity.getUpdateTime());
                    // 可根据需要添加其他可修改字段
                    update(updateWrapper);
                }
            }

            // 执行新增
            if (!insertEntities.isEmpty()) {
                insertEntities.forEach(entity -> {
                    save( entity);
                });
            }
            // 5. 返回最新的明细列表
            return findByDjbh(djbh, xmbh);
        } catch (Exception e) {
            throw new GlobalException("修改失败：" + e.getMessage());
        }
    }

    @Override
    public List<LzglXmZjyjDTO> findByDjbh(String djbh,String xmbh) {
        LambdaQueryWrapper<LzglXmZjyjEntity> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(LzglXmZjyjEntity::getDjbh, djbh)
                .eq(LzglXmZjyjEntity::getXmbh, xmbh)
                .eq(LzglXmZjyjEntity::getDel, false)
                .eq(LzglXmZjyjEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .orderByAsc(LzglXmZjyjEntity::getCreateTime);
        List<LzglXmZjyjEntity> list = list(queryWrapper);

        List<LzglZjxxDTO> zjxxDTOS = lzglZjxxEntityService.findByDjbh(djbh);

        // 提取已有专家姓名的集合，用于快速判断
        Set<String> existingZjxmSet = list.stream()
                .map(LzglXmZjyjEntity::getZjxm)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        // 找出缺失的专家，创建新实体并添加到列表
        for (LzglZjxxDTO zjxxDTO : zjxxDTOS) {
            if (!existingZjxmSet.contains(zjxxDTO.getZjxm())) {
                LzglXmZjyjEntity newEntity = new LzglXmZjyjEntity();
                newEntity.setZjxm(zjxxDTO.getZjxm());
                list.add(newEntity);
            }
        }


        return mapStruct.toDTO(list);
    }

    @Override
    public void del(String djbh,String xmbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String zydm = LoginInfo.getCurrEmployeeCode();
        String zymc = LoginInfo.getCurrEmployeeName();

        LambdaUpdateWrapper<LzglXmZjyjEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(LzglXmZjyjEntity::getDjbh, djbh)
                .eq(LzglXmZjyjEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(LzglXmZjyjEntity::getXmbh, xmbh)
                .set(LzglXmZjyjEntity::getDel, false)
                .set(LzglXmZjyjEntity::getUpdatePeopleId, zydm)
                .set(LzglXmZjyjEntity::getUpdatePeopleName, zymc)
                .set(LzglXmZjyjEntity::getDelTime, LocalDateTime.now())
                .set(LzglXmZjyjEntity::getDelPeopleName, zymc)
                .set(LzglXmZjyjEntity::getDelPeopleId, zydm)
                .set(LzglXmZjyjEntity::getDel, true);

    }

}
