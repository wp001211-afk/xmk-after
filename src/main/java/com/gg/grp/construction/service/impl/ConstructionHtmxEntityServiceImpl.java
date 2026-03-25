package com.gg.grp.construction.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.construction.dto.ConstructionHtmxDTO;
import com.gg.grp.construction.dto.ConstructionPlanDTO;
import com.gg.grp.construction.mapStruct.ConstructionHtmxEDMapStruct;
import com.gg.grp.construction.model.ConstructionPlanEntity;
import com.gg.grp.contract.service.ContractProjectGlmxEntityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.*;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.construction.model.ConstructionHtmxEntity;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.gg.grp.construction.mapper.ConstructionHtmxEntityMapper;
import com.gg.grp.construction.service.ConstructionHtmxEntityService;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author: WangPeng
 * @createTime: 2026/03/24 8:45
 * @description:
 * @version: v1.0
 */
@Service
@RequiredArgsConstructor
public class ConstructionHtmxEntityServiceImpl extends ServiceImpl<ConstructionHtmxEntityMapper, ConstructionHtmxEntity> implements ConstructionHtmxEntityService{

    private final ConstructionHtmxEDMapStruct constructionHtmxEDMapStruct;
    private final ContractProjectGlmxEntityService contractProjectGlmxEntityService;

    @Override
    public int updateBatch(List<ConstructionHtmxEntity> list) {
        return baseMapper.updateBatch(list);
    }
    @Override
    public int updateBatchSelective(List<ConstructionHtmxEntity> list) {
        return baseMapper.updateBatchSelective(list);
    }
    @Override
    public int batchInsert(List<ConstructionHtmxEntity> list) {
        return baseMapper.batchInsert(list);
    }

    @Override
    public List<ConstructionHtmxDTO> findByDjbh(String djbh) {

        LambdaQueryWrapper<ConstructionHtmxEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ConstructionHtmxEntity::getDjbh, djbh)
                .eq(ConstructionHtmxEntity::getDel, false)
                .eq(ConstructionHtmxEntity::getGsdm, LoginInfo.getCurrCorpCode());
        List<ConstructionHtmxEntity> list = list(wrapper);
        if (list != null && list.size() > 0) {
            return constructionHtmxEDMapStruct.toDTO(list);
        }
        return Collections.emptyList();
    }

    @Override
    public List<ConstructionHtmxDTO> saveList(List<ConstructionHtmxDTO> constructionHtmxDTOS, String djbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            List<ConstructionHtmxDTO> dtos = constructionHtmxDTOS.stream().peek(item -> {
                item.setGsdm(gsdm);
                item.setKjnd(kjnd);
                item.setCreatePeopleId(zydm);
                item.setCreatePeopleName(zymc);
                item.setDjbh(djbh);
                item.setXh(xh.getAndIncrement());
                item.setHtjeDx(AmountToChineseUtil.convert(item.getHtje()));
            }).collect(Collectors.toList());
            List<ConstructionHtmxEntity> entities = constructionHtmxEDMapStruct.toEntity(dtos);

            boolean saveResult = true;
            for(ConstructionHtmxEntity entity : entities) {
                saveResult = saveResult && save(entity);
                contractProjectGlmxEntityService.updateJsztByHtbh(entity.getHtbh(),true);
            }
            if(saveResult) {
                return findByDjbh( djbh);
            } else {
                throw new RuntimeException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存失败！！");
        }
    }
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<ConstructionHtmxDTO> updateList(List<ConstructionHtmxDTO> dtos, String djbh) {
        try {
            // 获取当前上下文信息
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();

            // 1. 查询数据库中当前单据下的所有有效明细（未删除）
            LambdaQueryWrapper<ConstructionHtmxEntity> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(ConstructionHtmxEntity::getGsdm, gsdm)
                    .eq(ConstructionHtmxEntity::getKjnd, kjnd)
                    .eq(ConstructionHtmxEntity::getDjbh, djbh)
                    .eq(ConstructionHtmxEntity::getDel, false);
            List<ConstructionHtmxEntity> dbEntities = list(queryWrapper);
            Map<Long, ConstructionHtmxEntity> dbEntityMap = dbEntities.stream()
                    .collect(Collectors.toMap(ConstructionHtmxEntity::getId, Function.identity()));

            // 2. 准备保存的实体列表，同时重新生成序号（按前端传入的顺序）
            List<ConstructionHtmxEntity> toSaveEntities = new ArrayList<>();
            Set<Long> incomingIds = new HashSet<>();

            for (int i = 0; i < dtos.size(); i++) {
                ConstructionHtmxDTO dto = dtos.get(i);
                // 统一重新生成序号（1 开始递增）
                dto.setXh(i + 1);

                // 设置公共字段
                dto.setGsdm(gsdm);
                dto.setKjnd(kjnd);
                dto.setUpdatePeopleId(zydm);
                dto.setUpdatePeopleName(zymc);
                dto.setUpdateTime(LocalDateTime.now());
                dto.setDjbh(djbh);
                dto.setHtjeDx(AmountToChineseUtil.convert(dto.getHtje()));

                if (dto.getId() != null) {
                    incomingIds.add(dto.getId());
                    // 如果存在 ID，且数据库中能找到，则作为更新记录
                    if (dbEntityMap.containsKey(dto.getId())) {
                        ConstructionHtmxEntity entity = constructionHtmxEDMapStruct.toEntity(dto);
                        toSaveEntities.add(entity);
                    } else {
                        // ID 存在但数据库中没有（理论上不会发生），视为新增，需清除 ID
                        dto.setId(null);
                        ConstructionHtmxEntity entity = constructionHtmxEDMapStruct.toEntity(dto);
                        toSaveEntities.add(entity);
                    }
                } else {
                    // 无 ID，新增
                    ConstructionHtmxEntity entity = constructionHtmxEDMapStruct.toEntity(dto);
                    toSaveEntities.add(entity);
                }
            }

            // 3. 处理删除：数据库中有但传入列表中没有的 ID，进行逻辑删除
            List<Long> idsToDelete = dbEntities.stream()
                    .map(ConstructionHtmxEntity::getId)
                    .filter(id -> !incomingIds.contains(id))
                    .collect(Collectors.toList());
            if (!idsToDelete.isEmpty()) {
                LambdaUpdateWrapper<ConstructionHtmxEntity> deleteWrapper = new LambdaUpdateWrapper<>();
                deleteWrapper.in(ConstructionHtmxEntity::getId, idsToDelete)
                        .eq(ConstructionHtmxEntity::getGsdm, gsdm)
                        .eq(ConstructionHtmxEntity::getDjbh, djbh)
                        .set(ConstructionHtmxEntity::getDel, true)
                        .set(ConstructionHtmxEntity::getUpdatePeopleId, zydm)
                        .set(ConstructionHtmxEntity::getUpdatePeopleName, zymc)
                        .set(ConstructionHtmxEntity::getUpdateTime, LocalDateTime.now());
                update(deleteWrapper);
            }

            // 4. 分批处理新增和更新
            List<ConstructionHtmxEntity> updateEntities = new ArrayList<>();
            List<ConstructionHtmxEntity> insertEntities = new ArrayList<>();
            for (ConstructionHtmxEntity entity : toSaveEntities) {
                if (entity.getId() != null && dbEntityMap.containsKey(entity.getId())) {
                    updateEntities.add(entity);
                } else {
                    insertEntities.add(entity);
                }
            }

            // 执行更新（使用 updateById 或 update 逐个更新，避免覆盖不应修改的字段）
            if (!updateEntities.isEmpty()) {
                for (ConstructionHtmxEntity entity : updateEntities) {
                    // 只更新业务字段和审计字段，避免更新 gsdm, kjnd, djbh 等关键字段
                    LambdaUpdateWrapper<ConstructionHtmxEntity> updateWrapper = new LambdaUpdateWrapper<>();
                    updateWrapper.eq(ConstructionHtmxEntity::getId, entity.getId())
                            .eq(ConstructionHtmxEntity::getGsdm, gsdm)
                            .eq(ConstructionHtmxEntity::getKjnd, kjnd)
                            .eq(ConstructionHtmxEntity::getDjbh, djbh)
                            .eq(ConstructionHtmxEntity::getDel, false)
                            .set(ConstructionHtmxEntity::getXh, entity.getXh())
                            .set(ConstructionHtmxEntity::getHtje, entity.getHtje())
                            .set(ConstructionHtmxEntity::getHtjeDx, AmountToChineseUtil.convert(entity.getHtje()))
                            .set(ConstructionHtmxEntity::getUpdatePeopleId, entity.getUpdatePeopleId())
                            .set(ConstructionHtmxEntity::getUpdatePeopleName, entity.getUpdatePeopleName())
                            .set(ConstructionHtmxEntity::getUpdateTime, entity.getUpdateTime());
                    // 可根据需要添加其他可修改字段
                    update(updateWrapper);
                }
            }

            // 执行新增
            if (!insertEntities.isEmpty()) {
                saveBatch(insertEntities);
            }
            // 5. 返回最新的明细列表
            return findByDjbh(djbh);
        } catch (Exception e) {
            throw new GlobalException("修改失败：" + e.getMessage());
        }
    }
//    @Override
//    public List<ConstructionHtmxDTO> updateList(List<ConstructionHtmxDTO> dtos, String djbh) {
//        try {
//            String gsdm = LoginInfo.getCurrCorpCode();
//            String kjnd = LoginInfo.getCurrAccountantYear();
//            String zydm = LoginInfo.getCurrEmployeeCode();
//            String zymc = LoginInfo.getCurrEmployeeName();
//
//            // 根据是否有 ID 来区分更新和新增的记录
//            Map<Boolean, List<ConstructionHtmxDTO>> map = dtos.stream()
//                    .collect(Collectors.partitioningBy(item -> item.getId() != null));
//
//            // 处理需要更新的记录
//            List<ConstructionHtmxDTO> updateDTOS = map.get(true);
//            if (!updateDTOS.isEmpty()) {
//                AtomicInteger xh = new AtomicInteger(1);
//                updateDTOS.forEach(item -> {
//                    item.setGsdm(gsdm);
//                    item.setKjnd(kjnd);
//                    item.setUpdatePeopleId(zydm);
//                    item.setUpdatePeopleName(zymc);
//                    item.setUpdateTime(LocalDateTime.now());
//                    item.setDjbh(djbh);
//                    item.setHtjeDx(AmountToChineseUtil.convert(item.getHtje()));
//                    if (item.getXh() == null) {
//                        item.setXh(xh.getAndIncrement());
//                    }
//                });
//
//                List<ConstructionHtmxEntity> updateEntities = constructionHtmxEDMapStruct.toEntity(updateDTOS);
//                for (ConstructionHtmxEntity entity : updateEntities) {
//                    LambdaUpdateWrapper<ConstructionHtmxEntity> ew = new LambdaUpdateWrapper<>();
//                    ew.eq(ConstructionHtmxEntity::getId, entity.getId())
//                            .eq(ConstructionHtmxEntity::getGsdm, gsdm)
//                            .eq(ConstructionHtmxEntity::getDjbh, djbh)
//                            .eq(ConstructionHtmxEntity::getDel, false)
//                            .set(ConstructionHtmxEntity::getUpdatePeopleId, zydm)
//                            .set(ConstructionHtmxEntity::getUpdatePeopleName, zymc)
//                            .set(ConstructionHtmxEntity::getUpdateTime, LocalDateTime.now());
//                    update(entity, ew);
//                }
//            }
//
//            // 处理需要新增的记录
//            List<ConstructionHtmxDTO> saveDTOS = map.get(false);
//            if (!saveDTOS.isEmpty()) {
//                saveList(saveDTOS, djbh);
//            }
//
//            return findByDjbh(djbh);
//        } catch (Exception e) {
//            throw new GlobalException("修改失败！！");
//        }
//    }

    @Override
    public void del(String djbh) {

        try {
            List<ConstructionHtmxDTO> htmxDTOS = findByDjbh(djbh);
            htmxDTOS.forEach(item -> {
                contractProjectGlmxEntityService.updateJsztByHtbh(item.getHtbh(),false);
            });
            LambdaUpdateWrapper<ConstructionHtmxEntity> ew = new LambdaUpdateWrapper<>();
            String gsdm = LoginInfo.getCurrCorpCode();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            ew.eq(ConstructionHtmxEntity::getGsdm, gsdm)
                    .eq(ConstructionHtmxEntity::getDjbh, djbh)
                    .eq(ConstructionHtmxEntity::getDel, false)
                    .set(ConstructionHtmxEntity::getUpdatePeopleId, zydm)
                    .set(ConstructionHtmxEntity::getUpdatePeopleName, zymc)
                    .set(ConstructionHtmxEntity::getDelTime, LocalDateTime.now())
                    .set(ConstructionHtmxEntity::getDel, true)
                    .set(ConstructionHtmxEntity::getDelPeopleName, zymc)
                    .set(ConstructionHtmxEntity::getDelPeopleId, zydm);
            update(ew);
        } catch (Exception e) {
            throw new GlobalException("删除失败！！");
        }

    }
}
