package com.gg.grp.project.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.mapStruct.PmsFundsSourceEDMapStruct;
import com.gg.grp.project.model.PmsFundsSourceEntity;
import com.gg.grp.project.service.PmsFundsSourceEntityService;
import com.gg.grp.project.mapper.PmsFundsSourceEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【PMS_FUNDS_SOURCE(项目申报——项目资金来源)】的数据库操作Service实现
* @createDate 2025-11-12 11:32:14
*/
@Service
public class PmsFundsSourceEntityServiceImpl extends ServiceImpl<PmsFundsSourceEntityMapper, PmsFundsSourceEntity>
    implements PmsFundsSourceEntityService{



    @Autowired
    private PmsFundsSourceEDMapStruct pmsFundsSourceEDMapStruct;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<PmsFundsSourceDTO> saveList(List<PmsFundsSourceDTO> pmsFundsSourceDTOS, Integer xmlsh, String xmbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            List<PmsFundsSourceDTO> dtos = pmsFundsSourceDTOS.stream().peek(item -> {
                item.setXmlsh(xmlsh);
                item.setGsdm(LoginInfo.getCurrCorpCode());
                item.setKjnd(LoginInfo.getCurrAccountantYear());
                item.setXmbh(xmbh);
                item.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
                item.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
                item.setXh(xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<PmsFundsSourceEntity> entityList = pmsFundsSourceEDMapStruct.toEntity(dtos);
            boolean b = true;
            for (PmsFundsSourceEntity entity : entityList) {
                b = b && save(entity);
            }
            if (b) {
                return findByBid( xmbh);
            } else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new GlobalException("保存异常: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<PmsFundsSourceDTO> findByBid(String xmbh) {
        LambdaQueryWrapper<PmsFundsSourceEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PmsFundsSourceEntity::getXmbh, xmbh)
                .eq(PmsFundsSourceEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsFundsSourceEntity::getDel, 0)
                .eq(PmsFundsSourceEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        List<PmsFundsSourceEntity> list = list(ew);
        return pmsFundsSourceEDMapStruct.toDTO(list);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<PmsFundsSourceDTO> updateList(List<PmsFundsSourceDTO> pmsFundsSourceDTOS, Integer xmlsh, String xmbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        
        // 获取当前数据库中的记录
        List<PmsFundsSourceEntity> currentEntities = getCurrentRecords(xmlsh, xmbh);
        Set<Long> currentIds = currentEntities.stream()
                .map(PmsFundsSourceEntity::getId)
                .collect(Collectors.toSet());
        
        // 分离更新和新增的记录 - 根据是否有项目编号来判断
        Map<Boolean, List<PmsFundsSourceDTO>> partitioned = pmsFundsSourceDTOS.stream()
                .collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getXmbh())));
        List<PmsFundsSourceDTO> updatePmsFundsSourceDTOS = partitioned.get(true); // 有项目编号的为更新
        List<PmsFundsSourceDTO> insertPmsFundsSourceDTOS = partitioned.get(false); // 无项目编号的为新增
        
        // 处理更新操作
        if (!updatePmsFundsSourceDTOS.isEmpty()) {
            List<PmsFundsSourceEntity> updateEntities = pmsFundsSourceEDMapStruct.toEntity(updatePmsFundsSourceDTOS);
            for (PmsFundsSourceEntity entity : updateEntities) {
                LambdaUpdateWrapper<PmsFundsSourceEntity> ew = new LambdaUpdateWrapper<>();
                ew.eq(PmsFundsSourceEntity::getId, entity.getId())
                        .eq(PmsFundsSourceEntity::getXmlsh, xmlsh)
                        .eq(PmsFundsSourceEntity::getXmbh, xmbh)
                        .eq(PmsFundsSourceEntity::getGsdm, gsdm)
                        .eq(PmsFundsSourceEntity::getDel, 0)
                        .eq(PmsFundsSourceEntity::getKjnd, kjnd)
                        .set(PmsFundsSourceEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                        .set(PmsFundsSourceEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName());
                update(entity, ew);
                
                // 从当前ID集合中移除已更新的ID
                currentIds.remove(entity.getId());
            }
        }
        
        // 处理新增操作
        if (!insertPmsFundsSourceDTOS.isEmpty()) {
            saveList(insertPmsFundsSourceDTOS, xmlsh, xmbh);
        }
        
        // 删除不存在于新列表中的记录（逻辑删除）
        if (!currentIds.isEmpty()) {
            LambdaUpdateWrapper<PmsFundsSourceEntity> deleteEw = new LambdaUpdateWrapper<>();
            deleteEw.eq(PmsFundsSourceEntity::getXmlsh, xmlsh)
                    .eq(PmsFundsSourceEntity::getXmbh, xmbh)
                    .eq(PmsFundsSourceEntity::getGsdm, gsdm)
                    .eq(PmsFundsSourceEntity::getDel, 0)
                    .eq(PmsFundsSourceEntity::getKjnd, kjnd)
                    .in(PmsFundsSourceEntity::getId, currentIds)
                    .set(PmsFundsSourceEntity::getDel, 1)
                    .set(PmsFundsSourceEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                    .set(PmsFundsSourceEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                    .set(PmsFundsSourceEntity::getDelTime, LocalDateTime.now());
            boolean deleteResult = update(deleteEw);
            if (!deleteResult) {
                throw new GlobalException("删除异常");
            }
        }
        
        return findByBid(xmbh);
    }

    /**
     * 获取当前数据库中指定项目流水号和项目编号的记录
     */
    private List<PmsFundsSourceEntity> getCurrentRecords(Integer xmlsh, String xmbh) {
        LambdaQueryWrapper<PmsFundsSourceEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PmsFundsSourceEntity::getXmlsh, xmlsh)
                .eq(PmsFundsSourceEntity::getXmbh, xmbh)
                .eq(PmsFundsSourceEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsFundsSourceEntity::getDel, 0)
                .eq(PmsFundsSourceEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        return list(ew);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void del(Integer xmlsh, String xmbh) {
        LambdaUpdateWrapper<PmsFundsSourceEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PmsFundsSourceEntity::getXmlsh, xmlsh)
                .eq(PmsFundsSourceEntity::getXmbh, xmbh)
                .eq(PmsFundsSourceEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsFundsSourceEntity::getDel, 0)
                .eq(PmsFundsSourceEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(PmsFundsSourceEntity::getDel, 1)
                .set(PmsFundsSourceEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(PmsFundsSourceEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(PmsFundsSourceEntity::getDelTime, LocalDateTime.now());
        boolean update = update(ew);
        if (!update) {
            throw new GlobalException("删除异常");
        }
    }

    @Override
    public void del(String xmbh) {
        LambdaUpdateWrapper<PmsFundsSourceEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PmsFundsSourceEntity::getXmbh, xmbh)
                .eq(PmsFundsSourceEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsFundsSourceEntity::getDel, 0)
                .eq(PmsFundsSourceEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(PmsFundsSourceEntity::getDel, 1)
                .set(PmsFundsSourceEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(PmsFundsSourceEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(PmsFundsSourceEntity::getDelTime, LocalDateTime.now());
        boolean update = update(ew);
        if (!update) {
            throw new GlobalException("删除异常");
        }
    }

}


