package com.gg.grp.project.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.budget.dto.HbgJfbDTO;
import com.gg.grp.budget.mapStruct.HbgJfbEDMapStruct;
import com.gg.grp.budget.model.HbgJfbEntity;
import com.gg.grp.project.dto.PmsCsyjDTO;
import com.gg.grp.project.mapStruct.PmsCsyjEDMapStruct;
import com.gg.grp.project.model.PmsCsyjmxEntity;
import com.gg.grp.project.service.PmsCsyjmxEntityService;
import com.gg.grp.project.mapper.PmsCsyjmxEntityMapper;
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
* @description 针对表【PMS_CSYJMX(项目申报-测算依据明细表（对应预算申报时的项目明细）)】的数据库操作Service实现
* @createDate 2026-01-08 19:08:54
*/
@Service
@RequiredArgsConstructor
public class PmsCsyjmxEntityServiceImpl extends ServiceImpl<PmsCsyjmxEntityMapper, PmsCsyjmxEntity>
    implements PmsCsyjmxEntityService{

    private final PmsCsyjEDMapStruct mapStruct;

    @Override
    public List<PmsCsyjDTO> insertList(List<PmsCsyjDTO> list, String xmbh) {

        try {
            AtomicInteger xh = new AtomicInteger(1);
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            List<PmsCsyjDTO> dtos = list.stream().peek(item -> {
                item.setGsdm(gsdm);
                item.setKjnd(kjnd);
                item.setCreatePeopleId(zydm);
                item.setCreatePeopleName(zymc);
                item.setXmbh(xmbh);
                item.setXh(xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<PmsCsyjmxEntity> entities = mapStruct.toEntity(dtos);

            boolean saveResult = true;
            for( PmsCsyjmxEntity entity : entities) {
                saveResult = saveResult && save(entity);
            }
            if(saveResult) {
                return findByDjbh(xmbh);
            } else {
                throw new RuntimeException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存失败！！");
        }
    }

    @Override
    public List<PmsCsyjDTO> updateList(List<PmsCsyjDTO> list, String xmbh) {
        try {
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            Map<Boolean, List<PmsCsyjDTO>> map = list.stream().collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getDjbh())));
            List<PmsCsyjDTO> updatePmsCsyjDTOS = map.get(true);
            if (!updatePmsCsyjDTOS.isEmpty()){
                mapStruct.toEntity(updatePmsCsyjDTOS).forEach(item -> {
                    LambdaUpdateWrapper<PmsCsyjmxEntity> ew = new LambdaUpdateWrapper<>();
                    ew.eq(PmsCsyjmxEntity::getId, item.getId())
                            .eq(PmsCsyjmxEntity::getKjnd, kjnd)
                            .eq(PmsCsyjmxEntity::getGsdm, gsdm)
                            .eq(PmsCsyjmxEntity::getXmbh, xmbh)
                            .eq(PmsCsyjmxEntity::getDel, false)
                            .set(PmsCsyjmxEntity::getUpdatePeopleId, zydm)
                            .set(PmsCsyjmxEntity::getUpdatePeopleName, zymc);
                    update(item, ew);
                });
            }
            if (!map.get(false).isEmpty()){
                insertList(map.get(false), xmbh);
            }
            return findByDjbh( xmbh);
        } catch (Exception e) {
            throw new GlobalException("修改失败！！");
        }
    }

    @Override
    public List<PmsCsyjDTO> findByDjbh(String xmbh) {
        LambdaQueryWrapper<PmsCsyjmxEntity> ew = new LambdaQueryWrapper<>();
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        ew.eq(PmsCsyjmxEntity::getGsdm, gsdm)
                .eq(PmsCsyjmxEntity::getKjnd, kjnd)
                .eq(PmsCsyjmxEntity::getXmbh, xmbh)
                .eq(PmsCsyjmxEntity::getDel,false);
        return mapStruct.toDTO(list(ew));
    }

    @Override
    public void del(String djbh) {
        try {
            LambdaUpdateWrapper<PmsCsyjmxEntity> ew = new LambdaUpdateWrapper<>();
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            ew.eq(PmsCsyjmxEntity::getGsdm, gsdm)
                    .eq(PmsCsyjmxEntity::getKjnd, kjnd)
                    .eq(PmsCsyjmxEntity::getDel, false)
                    .set(PmsCsyjmxEntity::getUpdatePeopleId, zydm)
                    .set(PmsCsyjmxEntity::getUpdatePeopleName, zymc)
                    .set(PmsCsyjmxEntity::getDelTime, LocalDateTime.now())
                    .set(PmsCsyjmxEntity::getDel, true)
                    .set(PmsCsyjmxEntity::getDelPeopleName, zymc)
                    .set(PmsCsyjmxEntity::getDelPeopleId, zydm);
            update(ew);
        } catch (Exception e) {
            throw new GlobalException("删除失败！！");
        }
    }
}




