package com.gg.grp.project.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.mapStruct.PmsGroupMemberEDMapStruct;
import com.gg.grp.project.model.PmsGroupMemberEntity;
import com.gg.grp.project.service.PmsGroupMemberEntityService;
import com.gg.grp.project.mapper.PmsGroupMemberEntityMapper;
import com.gg.grp.project.vo.PmsGroupMemberVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.beans.Transient;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【PMS_GROUP_MEMBER(项目申报——项目建设小组成员及分工)】的数据库操作Service实现
* @createDate 2025-11-12 11:32:14
*/
@Service
public class PmsGroupMemberEntityServiceImpl extends ServiceImpl<PmsGroupMemberEntityMapper, PmsGroupMemberEntity>
    implements PmsGroupMemberEntityService{

    @Autowired
    private PmsGroupMemberEDMapStruct pmsGroupMemberEDMapStruct;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<PmsGroupMemberDTO> saveList(List<PmsGroupMemberDTO> pmsGroupMemberDTOS, Integer xmlsh, String xmbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            List<PmsGroupMemberDTO> dtos = pmsGroupMemberDTOS.stream().peek(item -> {
                item.setXmlsh(xmlsh);
                item.setGsdm(LoginInfo.getCurrCorpCode());
                item.setKjnd(LoginInfo.getCurrAccountantYear());
                item.setXmbh(xmbh);
                item.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
                item.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
                item.setXh(xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<PmsGroupMemberEntity> entityList = pmsGroupMemberEDMapStruct.toEntity(dtos);
            boolean b = true;
            for (PmsGroupMemberEntity entity : entityList){
                 b = b && save(entity);
            }
            if (b) {
                return findByBid(xmbh);
            }else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存异常");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<PmsGroupMemberDTO> findByBid(String xmbh) {
        LambdaQueryWrapper<PmsGroupMemberEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PmsGroupMemberEntity::getXmbh, xmbh)
                .eq(PmsGroupMemberEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsGroupMemberEntity::getDel, "0")
                .eq(PmsGroupMemberEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        List<PmsGroupMemberEntity> list = list(ew);
        return pmsGroupMemberEDMapStruct.toDTO(list);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<PmsGroupMemberDTO> updateList(List<PmsGroupMemberDTO> pmsGroupMemberDTOS, Integer xmlsh, String xmbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        
        // 获取当前数据库中的记录
        List<PmsGroupMemberEntity> currentEntities = getCurrentRecords(xmbh);
        Set<Long> currentIds = currentEntities.stream()
                .map(PmsGroupMemberEntity::getId)
                .collect(Collectors.toSet());
        
        // 分离更新和新增的记录 - 根据是否有项目编号来判断
        Map<Boolean, List<PmsGroupMemberDTO>> partitioned = pmsGroupMemberDTOS.stream()
                .collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getXmbh())));
        List<PmsGroupMemberDTO> updatePmsGroupMemberDTOS = partitioned.get(true); // 有项目编号的为更新
        List<PmsGroupMemberDTO> insertPmsGroupMemberDTOS = partitioned.get(false); // 无项目编号的为新增
        
        // 处理更新操作
        if (!updatePmsGroupMemberDTOS.isEmpty()) {
            List<PmsGroupMemberEntity> updateEntities = pmsGroupMemberEDMapStruct.toEntity(updatePmsGroupMemberDTOS);
            for (PmsGroupMemberEntity entity : updateEntities) {
                LambdaUpdateWrapper<PmsGroupMemberEntity> ew = new LambdaUpdateWrapper<>();
                ew.eq(PmsGroupMemberEntity::getId, entity.getId())
                        .eq(PmsGroupMemberEntity::getXmbh, xmbh)
                        .eq(PmsGroupMemberEntity::getGsdm, gsdm)
                        .eq(PmsGroupMemberEntity::getDel, "0")
                        .eq(PmsGroupMemberEntity::getKjnd, kjnd)
                        .set(PmsGroupMemberEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                        .set(PmsGroupMemberEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                        .set(PmsGroupMemberEntity::getUpdateTime, LocalDateTime.now());
                update(entity, ew);
                
                // 从当前ID集合中移除已更新的ID
                currentIds.remove(entity.getId());
            }
        }
        
        // 处理新增操作
        if (!insertPmsGroupMemberDTOS.isEmpty()) {
            saveList(insertPmsGroupMemberDTOS, xmlsh, xmbh);
        }
        
        // 删除不存在于新列表中的记录（逻辑删除）
        if (!currentIds.isEmpty()) {
            LambdaUpdateWrapper<PmsGroupMemberEntity> deleteEw = new LambdaUpdateWrapper<>();
            deleteEw.eq(PmsGroupMemberEntity::getXmbh, xmbh)
                    .eq(PmsGroupMemberEntity::getGsdm, gsdm)
                    .eq(PmsGroupMemberEntity::getDel, "0")
                    .eq(PmsGroupMemberEntity::getKjnd, kjnd)
                    .in(PmsGroupMemberEntity::getId, currentIds)
                    .set(PmsGroupMemberEntity::getDel, "1")
                    .set(PmsGroupMemberEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                    .set(PmsGroupMemberEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                    .set(PmsGroupMemberEntity::getDelTime, LocalDateTime.now());
            boolean updateResult = update(deleteEw);
            if (!updateResult) {
                throw new GlobalException("删除异常");
            }
        }
        
        return findByBid(xmbh);
    }

    /**
     * 获取当前数据库中指定项目的记录
     */
    private List<PmsGroupMemberEntity> getCurrentRecords(String xmbh) {
        LambdaQueryWrapper<PmsGroupMemberEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PmsGroupMemberEntity::getXmbh, xmbh)
                .eq(PmsGroupMemberEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsGroupMemberEntity::getDel, "0")
                .eq(PmsGroupMemberEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        return list(ew);
    }

    @Override
    public void del( String xmbh) {
        LambdaUpdateWrapper<PmsGroupMemberEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PmsGroupMemberEntity::getXmbh, xmbh)
                .eq(PmsGroupMemberEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsGroupMemberEntity::getDel, "0")
                .eq(PmsGroupMemberEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(PmsGroupMemberEntity::getDel, "1")
                .set(PmsGroupMemberEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(PmsGroupMemberEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(PmsGroupMemberEntity::getDelTime, LocalDateTime.now());
        boolean update = update(ew);
        if (!update) {
            throw new GlobalException("删除异常");
        }
    }
}




