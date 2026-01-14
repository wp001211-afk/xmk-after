package com.gg.grp.budget.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.budget.dto.HbgJfbDTO;
import com.gg.grp.budget.dto.HbgYsjxzbDTO;
import com.gg.grp.budget.mapStruct.HbgYsjxzbEDMapStruct;
import com.gg.grp.budget.model.HbgJfbEntity;
import com.gg.grp.budget.model.HbgYsjxzbEntity;
import com.gg.grp.budget.service.HbgYsjxzbEntityService;
import com.gg.grp.budget.mapper.HbgYsjxzbEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【HBG_YSJXZB(预算绩效指标表)】的数据库操作Service实现
* @createDate 2026-01-07 10:49:03
*/
@Service
@RequiredArgsConstructor
public class HbgYsjxzbEntityServiceImpl extends ServiceImpl<HbgYsjxzbEntityMapper, HbgYsjxzbEntity>
    implements HbgYsjxzbEntityService{

    private final HbgYsjxzbEDMapStruct mapStruct;
    @Override
    public List<HbgYsjxzbDTO> insertList(List<HbgYsjxzbDTO> list, String xmbh, String djbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            List<HbgYsjxzbDTO> dtos = list.stream().peek(item -> {
                item.setGsdm(gsdm);
                item.setKjnd(kjnd);
                item.setCreatePeopleId(zydm);
                item.setCreatePeopleName(zymc);
                item.setXmbh(xmbh);
                item.setDjbh(djbh);
                item.setXh(xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<HbgYsjxzbEntity> entities = mapStruct.toEntity(dtos);

            boolean saveResult = true;
            for(HbgYsjxzbEntity entity : entities) {
                saveResult = saveResult && save(entity);
            }
            if(saveResult) {
                return findByDjbh(djbh);
            } else {
                throw new RuntimeException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存失败！！");
        }
    }

    @Override
    public List<HbgYsjxzbDTO> updateList(List<HbgYsjxzbDTO> list, String xmbh, String djbh) {
        try {
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            
            // 获取当前数据库中该项目的所有记录
            List<HbgYsjxzbEntity> currentEntities = getCurrentRecords(xmbh, djbh);
            Set<String> currentIds = currentEntities.stream()
                    .map(entity -> entity.getId().toString())
                    .collect(Collectors.toSet());
            
            // 分离更新和新增的记录 - 根据是否有Djbh来判断
            Map<Boolean, List<HbgYsjxzbDTO>> partitioned = list.stream()
                    .collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getDjbh())));
            List<HbgYsjxzbDTO> updateHbgYsjxzbDTOS = partitioned.get(true);  // 有Djbh的为更新
            List<HbgYsjxzbDTO> insertHbgYsjxzbDTOS = partitioned.get(false); // 无Djbh的为新增
            
            // 处理更新操作
            if (!updateHbgYsjxzbDTOS.isEmpty()) {
                List<HbgYsjxzbEntity> updateEntities = mapStruct.toEntity(updateHbgYsjxzbDTOS);
                for (HbgYsjxzbEntity entity : updateEntities) {
                    LambdaUpdateWrapper<HbgYsjxzbEntity> ew = new LambdaUpdateWrapper<>();
                    ew.eq(HbgYsjxzbEntity::getId, entity.getId())
                            .eq(HbgYsjxzbEntity::getKjnd, kjnd)
                            .eq(HbgYsjxzbEntity::getGsdm, gsdm)
                            .eq(HbgYsjxzbEntity::getXmbh, xmbh)
                            .eq(HbgYsjxzbEntity::getDjbh, djbh)
                            .eq(HbgYsjxzbEntity::getDel, false)
                            .set(HbgYsjxzbEntity::getUpdatePeopleId, zydm)
                            .set(HbgYsjxzbEntity::getUpdatePeopleName, zymc);
                    update(entity, ew);
                    
                    // 从当前ID集合中移除已更新的ID
                    currentIds.remove(entity.getId().toString());
                }
            }
            
            // 处理新增操作
            if (!insertHbgYsjxzbDTOS.isEmpty()) {
                insertList(insertHbgYsjxzbDTOS, xmbh, djbh);
            }
            
            // 删除不存在于新列表中的记录（软删除）
            if (!currentIds.isEmpty()) {
                LambdaUpdateWrapper<HbgYsjxzbEntity> deleteEw = new LambdaUpdateWrapper<>();
                deleteEw.eq(HbgYsjxzbEntity::getGsdm, gsdm)
                        .eq(HbgYsjxzbEntity::getKjnd, kjnd)
                        .eq(HbgYsjxzbEntity::getXmbh, xmbh)
                        .eq(HbgYsjxzbEntity::getDjbh, djbh)
                        .eq(HbgYsjxzbEntity::getDel, false)
                        .in(HbgYsjxzbEntity::getId, currentIds)
                        .set(HbgYsjxzbEntity::getUpdatePeopleId, zydm)
                        .set(HbgYsjxzbEntity::getUpdatePeopleName, zymc)
                        .set(HbgYsjxzbEntity::getDelTime, LocalDateTime.now())
                        .set(HbgYsjxzbEntity::getDel, true)
                        .set(HbgYsjxzbEntity::getDelPeopleName, zymc)
                        .set(HbgYsjxzbEntity::getDelPeopleId, zydm);
                update(deleteEw);
            }
            
            return findByDjbh(djbh);
        } catch (Exception e) {
            throw new GlobalException("修改失败！！");
        }
    }

    /**
     * 获取当前数据库中指定项目和单据编号的所有记录
     */
    private List<HbgYsjxzbEntity> getCurrentRecords(String xmbh, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        LambdaQueryWrapper<HbgYsjxzbEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(HbgYsjxzbEntity::getGsdm, gsdm)
          .eq(HbgYsjxzbEntity::getKjnd, kjnd)
          .eq(HbgYsjxzbEntity::getXmbh, xmbh)
          .eq(HbgYsjxzbEntity::getDjbh, djbh)
          .eq(HbgYsjxzbEntity::getDel, false);
        return list(ew);
    }

    @Override
    public List<HbgYsjxzbDTO> findByDjbh(String djbh) {
        LambdaQueryWrapper<HbgYsjxzbEntity> ew = new LambdaQueryWrapper<>();
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        ew.eq(HbgYsjxzbEntity::getGsdm, gsdm)
                .eq(HbgYsjxzbEntity::getKjnd, kjnd)
                .eq(HbgYsjxzbEntity::getDjbh, djbh)
                .eq(HbgYsjxzbEntity::getDel,false);
        return mapStruct.toDTO(list(ew));
    }

    @Override
    public void del(String djbh) {
        try {
            LambdaUpdateWrapper<HbgYsjxzbEntity> ew = new LambdaUpdateWrapper<>();
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            ew.eq(HbgYsjxzbEntity::getGsdm, gsdm)
                    .eq(HbgYsjxzbEntity::getKjnd, kjnd)
                    .eq(HbgYsjxzbEntity::getDjbh, djbh)
                    .eq(HbgYsjxzbEntity::getDel, false)
                    .set(HbgYsjxzbEntity::getUpdatePeopleId, zydm)
                    .set(HbgYsjxzbEntity::getUpdatePeopleName, zymc)
                    .set(HbgYsjxzbEntity::getDelTime, LocalDateTime.now())
                    .set(HbgYsjxzbEntity::getDel, true)
                    .set(HbgYsjxzbEntity::getDelPeopleName, zymc)
                    .set(HbgYsjxzbEntity::getDelPeopleId, zydm);
            update(ew);
        } catch (Exception e) {
            throw new GlobalException("删除失败！！");
        }
    }
}




