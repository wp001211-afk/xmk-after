package com.gg.grp.budget.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.budget.dto.FundMatchDetailsDTO;
import com.gg.grp.budget.mapStruct.FundMatchDetailsEDMapStruct;
import com.gg.grp.budget.mapper.FundMatchDetailsEntityMapper;
import com.gg.grp.budget.model.FundMatchDetailsEntity;
import com.gg.grp.budget.service.FundMatchDetailsEntityService;
import com.gg.grp.construction.dto.ConstructionHtmxDTO;
import com.gg.grp.construction.model.ConstructionHtmxEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2026/03/27 14:33
 * @description:
 * @version: v1.0
 */
@Service
public class FundMatchDetailsEntityServiceImpl extends ServiceImpl<FundMatchDetailsEntityMapper, FundMatchDetailsEntity> implements FundMatchDetailsEntityService{
    // 在类顶部添加日志声明
    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(FundMatchDetailsEntityServiceImpl.class);
    
    @Autowired
    private FundMatchDetailsEDMapStruct fundMatchDetailsEDMapStruct;
    
    @Override
    public List<FundMatchDetailsDTO> saveList(List<FundMatchDetailsDTO> fundMatchDetailsDTOList, String djbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            List<FundMatchDetailsDTO> dtos = fundMatchDetailsDTOList.stream().peek(item -> {
                item.setGsdm(LoginInfo.getCurrCorpCode());
                item.setKjnd(LoginInfo.getCurrAccountantYear());
                item.setDjbh(djbh);
                item.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
                item.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
                item.setPpzjjeJedx(AmountToChineseUtil.convert(item.getPpzjje()));
                item.setXh(xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<FundMatchDetailsEntity> entityList = fundMatchDetailsEDMapStruct.toEntity(dtos);
            boolean b = true;
            for (FundMatchDetailsEntity entity : entityList) {
                entity.setId(null);
                b = b && save(entity);
            }
            if (b) {
                return findByDjbh(djbh);
            } else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            logger.error("保存资金匹配明细信息时发生异常：", e);
            throw new GlobalException("保存异常：" + e.getMessage(), e);
        }
    }

    @Override
    public List<FundMatchDetailsDTO> findByDjbh(String djbh) {
        LambdaQueryWrapper<FundMatchDetailsEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(FundMatchDetailsEntity::getDjbh, djbh)
                .eq(FundMatchDetailsEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(FundMatchDetailsEntity::getDel, false);
        List<FundMatchDetailsEntity> list = list(ew);
        return fundMatchDetailsEDMapStruct.toDTO(list);
    }

    @Override
    public List<FundMatchDetailsDTO> updateList(List<FundMatchDetailsDTO> fundMatchDetailsDTOList, String djbh) {
        try {
            // 获取当前上下文信息
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();

            // 1. 查询数据库中当前单据下的所有有效明细（未删除）
            LambdaQueryWrapper<FundMatchDetailsEntity> queryWrapper = new LambdaQueryWrapper<>();
            queryWrapper.eq(FundMatchDetailsEntity::getGsdm, gsdm)
                    .eq(FundMatchDetailsEntity::getKjnd, kjnd)
                    .eq(FundMatchDetailsEntity::getDjbh, djbh)
                    .eq(FundMatchDetailsEntity::getDel, false);
            List<FundMatchDetailsEntity> dbEntities = list(queryWrapper);
            Map<Long, FundMatchDetailsEntity> dbEntityMap = dbEntities.stream()
                    .collect(Collectors.toMap(FundMatchDetailsEntity::getId, Function.identity()));

            // 2. 准备保存的实体列表，同时重新生成序号（按前端传入的顺序）
            List<FundMatchDetailsEntity> toSaveEntities = new ArrayList<>();
            Set<Long> incomingIds = new HashSet<>();

            for (int i = 0; i < fundMatchDetailsDTOList.size(); i++) {
                FundMatchDetailsDTO dto = fundMatchDetailsDTOList.get(i);
                // 统一重新生成序号（1 开始递增）
                dto.setXh(i + 1);

                // 设置公共字段
                dto.setGsdm(gsdm);
                dto.setKjnd(kjnd);
                dto.setUpdatePeopleId(zydm);
                dto.setUpdatePeopleName(zymc);
                dto.setUpdateTime(LocalDateTime.now());
                dto.setDjbh(djbh);
                dto.setPpzjjeJedx(AmountToChineseUtil.convert(dto.getPpzjje()));

                if (dto.getId() != null) {
                    incomingIds.add(dto.getId());
                    // 如果存在 ID，且数据库中能找到，则作为更新记录
                    if (dbEntityMap.containsKey(dto.getId())) {
                        FundMatchDetailsEntity entity = fundMatchDetailsEDMapStruct.toEntity(dto);
                        toSaveEntities.add(entity);
                    } else {
                        // ID 存在但数据库中没有（理论上不会发生），视为新增，需清除 ID
                        dto.setId(null);
                        FundMatchDetailsEntity entity = fundMatchDetailsEDMapStruct.toEntity(dto);
                        toSaveEntities.add(entity);
                    }
                } else {
                    // 无 ID，新增
                    FundMatchDetailsEntity entity = fundMatchDetailsEDMapStruct.toEntity(dto);
                    toSaveEntities.add(entity);
                }
            }

            // 3. 处理删除：数据库中有但传入列表中没有的 ID，进行逻辑删除
            List<Long> idsToDelete = dbEntities.stream()
                    .map(FundMatchDetailsEntity::getId)
                    .filter(id -> !incomingIds.contains(id))
                    .collect(Collectors.toList());
            if (!idsToDelete.isEmpty()) {
                LambdaUpdateWrapper<FundMatchDetailsEntity> deleteWrapper = new LambdaUpdateWrapper<>();
                deleteWrapper.in(FundMatchDetailsEntity::getId, idsToDelete)
                        .eq(FundMatchDetailsEntity::getGsdm, gsdm)
                        .eq(FundMatchDetailsEntity::getDjbh, djbh)
                        .set(FundMatchDetailsEntity::getDel, true)
                        .set(FundMatchDetailsEntity::getUpdatePeopleId, zydm)
                        .set(FundMatchDetailsEntity::getUpdatePeopleName, zymc)
                        .set(FundMatchDetailsEntity::getUpdateTime, LocalDateTime.now());
                update(deleteWrapper);
            }

            // 4. 分批处理新增和更新
            List<FundMatchDetailsEntity> updateEntities = new ArrayList<>();
            List<FundMatchDetailsEntity> insertEntities = new ArrayList<>();
            for (FundMatchDetailsEntity entity : toSaveEntities) {
                if (entity.getId() != null && dbEntityMap.containsKey(entity.getId())) {
                    updateEntities.add(entity);
                } else {
                    insertEntities.add(entity);
                }
            }

            // 执行更新（使用 updateById 或 update 逐个更新，避免覆盖不应修改的字段）
            if (!updateEntities.isEmpty()) {
                for (FundMatchDetailsEntity entity : updateEntities) {
                    // 只更新业务字段和审计字段，避免更新 gsdm, kjnd, djbh 等关键字段
                    LambdaUpdateWrapper<FundMatchDetailsEntity> updateWrapper = new LambdaUpdateWrapper<>();
                    updateWrapper.eq(FundMatchDetailsEntity::getId, entity.getId())
                            .eq(FundMatchDetailsEntity::getGsdm, gsdm)
                            .eq(FundMatchDetailsEntity::getKjnd, kjnd)
                            .eq(FundMatchDetailsEntity::getDjbh, djbh)
                            .eq(FundMatchDetailsEntity::getDel, false)
                            .set(FundMatchDetailsEntity::getXh, entity.getXh())
                            .set(FundMatchDetailsEntity::getPpzjje, entity.getPpzjje())
                            .set(FundMatchDetailsEntity::getPpzjjeJedx, AmountToChineseUtil.convert(entity.getPpzjje()))
                            .set(FundMatchDetailsEntity::getUpdatePeopleId, entity.getUpdatePeopleId())
                            .set(FundMatchDetailsEntity::getUpdatePeopleName, entity.getUpdatePeopleName())
                            .set(FundMatchDetailsEntity::getUpdateTime, entity.getUpdateTime());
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
            return findByDjbh(djbh);
        } catch (Exception e) {
            throw new GlobalException("修改失败：" + e.getMessage());
        }
    }

    @Override
    public void del(String djbh) {
        LambdaUpdateWrapper<FundMatchDetailsEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(FundMatchDetailsEntity::getDjbh, djbh)
                .eq(FundMatchDetailsEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(FundMatchDetailsEntity::getDel, false)
                .set(FundMatchDetailsEntity::getDel, true)
                .set(FundMatchDetailsEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(FundMatchDetailsEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(FundMatchDetailsEntity::getDelTime, LocalDateTime.now());
        boolean update = update(ew);
        if (!update) {
            throw new GlobalException("删除异常");
        }
    }

    @Override
    public int updateBatch(List<FundMatchDetailsEntity> list) {
        return baseMapper.updateBatch(list);
    }
    
    @Override
    public int updateBatchSelective(List<FundMatchDetailsEntity> list) {
        return baseMapper.updateBatchSelective(list);
    }
    
    @Override
    public int batchInsert(List<FundMatchDetailsEntity> list) {
        return baseMapper.batchInsert(list);
    }
}
