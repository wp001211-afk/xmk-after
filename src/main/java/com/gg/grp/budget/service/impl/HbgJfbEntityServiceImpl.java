package com.gg.grp.budget.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.model.LzglXmxxEntity;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.budget.dto.HbgJfbDTO;
import com.gg.grp.budget.mapStruct.HbgJfbEDMapStruct;
import com.gg.grp.budget.model.HbgJfbEntity;
import com.gg.grp.budget.service.HbgJfbEntityService;
import com.gg.grp.budget.mapper.HbgJfbEntityMapper;
import com.gg.grp.project.dto.PmsXmxxDTO;
import lombok.RequiredArgsConstructor;
import org.apache.http.impl.BHttpConnectionBase;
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
* @description 针对表【HBG_JFB(预算经费明细表——（与项目明细对应）)】的数据库操作Service实现
* @createDate 2026-01-07 10:49:03
*/
@Service
@RequiredArgsConstructor
public class HbgJfbEntityServiceImpl extends ServiceImpl<HbgJfbEntityMapper, HbgJfbEntity>
    implements HbgJfbEntityService{

    private final HbgJfbEDMapStruct mapStruct;
    @Override
    public List<HbgJfbDTO> insertList(List<HbgJfbDTO> list, String xmbh, String djbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            List<HbgJfbDTO> dtos = list.stream().peek(item -> {
                item.setGsdm(gsdm);
                item.setKjnd(kjnd);
                item.setCreatePeopleId(zydm);
                item.setCreatePeopleName(zymc);
                item.setXmbh(xmbh);
                item.setDjbh(djbh);
                item.setXh(xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<HbgJfbEntity> entities = mapStruct.toEntity(dtos);

            boolean saveResult = true;
            for(HbgJfbEntity entity : entities) {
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
    public List<HbgJfbDTO> updateList(List<HbgJfbDTO> list, String xmbh, String djbh) {
        try {
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            
            // 获取当前数据库中该项目的所有记录
            List<HbgJfbEntity> currentEntities = getCurrentRecords(xmbh, djbh);
            Set<String> currentIds = currentEntities.stream()
                    .map(entity -> entity.getId().toString())
                    .collect(Collectors.toSet());
            
            // 分离更新和新增的记录 - 根据是否有Djbh来判断
            Map<Boolean, List<HbgJfbDTO>> partitioned = list.stream()
                    .collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getDjbh())));
            List<HbgJfbDTO> updateHbgJfbDTOS = partitioned.get(true);  // 有Djbh的为更新
            List<HbgJfbDTO> insertHbgJfbDTOS = partitioned.get(false); // 无Djbh的为新增
            
            // 处理更新操作
            if (!updateHbgJfbDTOS.isEmpty()) {
                List<HbgJfbEntity> updateEntities = mapStruct.toEntity(updateHbgJfbDTOS);
                for (HbgJfbEntity entity : updateEntities) {
                    LambdaUpdateWrapper<HbgJfbEntity> ew = new LambdaUpdateWrapper<>();
                    ew.eq(HbgJfbEntity::getId, entity.getId())
                            .eq(HbgJfbEntity::getKjnd, kjnd)
                            .eq(HbgJfbEntity::getGsdm, gsdm)
                            .eq(HbgJfbEntity::getXmbh, xmbh)
                            .eq(HbgJfbEntity::getDjbh, djbh)
                            .eq(HbgJfbEntity::getDel, false)
                            .set(HbgJfbEntity::getUpdatePeopleId, zydm)
                            .set(HbgJfbEntity::getUpdatePeopleName, zymc);
                    update(entity, ew);
                    
                    // 从当前ID集合中移除已更新的ID
                    currentIds.remove(entity.getId().toString());
                }
            }
            
            // 处理新增操作
            if (!insertHbgJfbDTOS.isEmpty()) {
                insertList(insertHbgJfbDTOS, xmbh, djbh);
            }
            
            // 删除不存在于新列表中的记录（软删除）
            if (!currentIds.isEmpty()) {
                LambdaUpdateWrapper<HbgJfbEntity> deleteEw = new LambdaUpdateWrapper<>();
                deleteEw.eq(HbgJfbEntity::getGsdm, gsdm)
                        .eq(HbgJfbEntity::getKjnd, kjnd)
                        .eq(HbgJfbEntity::getXmbh, xmbh)
                        .eq(HbgJfbEntity::getDjbh, djbh)
                        .eq(HbgJfbEntity::getDel, false)
                        .in(HbgJfbEntity::getId, currentIds)
                        .set(HbgJfbEntity::getUpdatePeopleId, zydm)
                        .set(HbgJfbEntity::getUpdatePeopleName, zymc)
                        .set(HbgJfbEntity::getDelTime, LocalDateTime.now())
                        .set(HbgJfbEntity::getDel, true)
                        .set(HbgJfbEntity::getDelPeopleName, zymc)
                        .set(HbgJfbEntity::getDelPeopleId, zydm);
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
    private List<HbgJfbEntity> getCurrentRecords(String xmbh, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        LambdaQueryWrapper<HbgJfbEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(HbgJfbEntity::getGsdm, gsdm)
          .eq(HbgJfbEntity::getKjnd, kjnd)
          .eq(HbgJfbEntity::getXmbh, xmbh)
          .eq(HbgJfbEntity::getDjbh, djbh)
          .eq(HbgJfbEntity::getDel, false);
        return list(ew);
    }

    @Override
    public List<HbgJfbDTO> findByDjbh(String djbh) {
        LambdaQueryWrapper<HbgJfbEntity> ew = new LambdaQueryWrapper<>();
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        ew.eq(HbgJfbEntity::getGsdm, gsdm)
                .eq(HbgJfbEntity::getKjnd, kjnd)
                .eq(HbgJfbEntity::getDjbh, djbh)
                .eq(HbgJfbEntity::getDel,false);
        return mapStruct.toDTO(list(ew));
    }

    @Override
    public void del(String djbh) {
        try {
            LambdaUpdateWrapper<HbgJfbEntity> ew = new LambdaUpdateWrapper<>();
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            ew.eq(HbgJfbEntity::getGsdm, gsdm)
                    .eq(HbgJfbEntity::getKjnd, kjnd)
                    .eq(HbgJfbEntity::getDjbh, djbh)
                    .eq(HbgJfbEntity::getDel, false)
                    .set(HbgJfbEntity::getUpdatePeopleId, zydm)
                    .set(HbgJfbEntity::getUpdatePeopleName, zymc)
                    .set(HbgJfbEntity::getDelTime, LocalDateTime.now())
                    .set(HbgJfbEntity::getDel, true)
                    .set(HbgJfbEntity::getDelPeopleName, zymc)
                    .set(HbgJfbEntity::getDelPeopleId, zydm);
            update(ew);
        } catch (Exception e) {
            throw new GlobalException("删除失败！！");
        }
    }
}




