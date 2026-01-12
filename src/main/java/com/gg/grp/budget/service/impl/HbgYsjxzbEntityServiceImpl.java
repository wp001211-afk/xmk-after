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
            Map<Boolean, List<HbgYsjxzbDTO>> map = list.stream().collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getDjbh())));
            List<HbgYsjxzbDTO> updateHbgYsjxzbDTOS = map.get(true);
            if (!updateHbgYsjxzbDTOS.isEmpty()){
                mapStruct.toEntity(updateHbgYsjxzbDTOS).forEach(item -> {
                    LambdaUpdateWrapper<HbgYsjxzbEntity> ew = new LambdaUpdateWrapper<>();
                    ew.eq(HbgYsjxzbEntity::getId, item.getId())
                            .eq(HbgYsjxzbEntity::getKjnd, kjnd)
                            .eq(HbgYsjxzbEntity::getGsdm, gsdm)
                            .eq(HbgYsjxzbEntity::getXmbh, xmbh)
                            .eq(HbgYsjxzbEntity::getDjbh, djbh)
                            .eq(HbgYsjxzbEntity::getDel, false)
                            .set(HbgYsjxzbEntity::getUpdatePeopleId, zydm)
                            .set(HbgYsjxzbEntity::getUpdatePeopleName, zymc);
                    update(item, ew);
                });
            }
            if (!map.get(false).isEmpty()){
                insertList(map.get(false), xmbh, djbh);
            }
            return findByDjbh( djbh);
        } catch (Exception e) {
            throw new GlobalException("修改失败！！");
        }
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




