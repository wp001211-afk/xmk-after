package com.gg.grp.project.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.project.dto.PmsXmjxzbDTO;
import com.gg.grp.project.mapStruct.PmsXmjxzbEDMapStruct;
import com.gg.grp.project.model.PmsXmjxzbEntity;
import com.gg.grp.project.service.PmsXmjxzbEntityService;
import com.gg.grp.project.mapper.PmsXmjxzbEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【PMS_XMJXZB(项目绩效指标表)】的数据库操作Service实现
* @createDate 2026-01-08 19:08:54
*/
@Service
@RequiredArgsConstructor
public class PmsXmjxzbEntityServiceImpl extends ServiceImpl<PmsXmjxzbEntityMapper, PmsXmjxzbEntity>
    implements PmsXmjxzbEntityService{

    private final PmsXmjxzbEDMapStruct mapStruct;
    @Override
    public List<PmsXmjxzbDTO> insertList(List<PmsXmjxzbDTO> list, String xmbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            List<PmsXmjxzbDTO> dtos = list.stream().peek(item -> {
                item.setGsdm(gsdm);
                item.setKjnd(kjnd);
                item.setCreatePeopleId(zydm);
                item.setCreatePeopleName(zymc);
                item.setXmbh(xmbh);
                item.setXh(xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<PmsXmjxzbEntity> entities = mapStruct.toEntity(dtos);

            boolean saveResult = true;
            for(PmsXmjxzbEntity entity : entities) {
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
    public List<PmsXmjxzbDTO> updateList(List<PmsXmjxzbDTO> list, String xmbh) {
        try {
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            Map<Boolean, List<PmsXmjxzbDTO>> map = list.stream().collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getDjbh())));
            List<PmsXmjxzbDTO> updatePmsXmjxzbDTOS = map.get(true);
            if (!updatePmsXmjxzbDTOS.isEmpty()){
                mapStruct.toEntity(updatePmsXmjxzbDTOS).forEach(item -> {
                    LambdaUpdateWrapper<PmsXmjxzbEntity> ew = new LambdaUpdateWrapper<>();
                    ew.eq(PmsXmjxzbEntity::getId, item.getId())
                            .eq(PmsXmjxzbEntity::getKjnd, kjnd)
                            .eq(PmsXmjxzbEntity::getGsdm, gsdm)
                            .eq(PmsXmjxzbEntity::getXmbh, xmbh)
                            .eq(PmsXmjxzbEntity::getXmbh, xmbh)
                            .eq(PmsXmjxzbEntity::getDel, false)
                            .set(PmsXmjxzbEntity::getUpdatePeopleId, zydm)
                            .set(PmsXmjxzbEntity::getUpdatePeopleName, zymc);
                    update(item, ew);
                });
            }
            if (!map.get(false).isEmpty()){
                insertList(map.get(false), xmbh);
            }
            return findByDjbh(xmbh);
        } catch (Exception e) {
            throw new GlobalException("修改失败！！");
        }
    }

    @Override
    public List<PmsXmjxzbDTO> findByDjbh(String xmbh) {
        LambdaQueryWrapper<PmsXmjxzbEntity> ew = new LambdaQueryWrapper<>();
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        ew.eq(PmsXmjxzbEntity::getGsdm, gsdm)
                .eq(PmsXmjxzbEntity::getKjnd, kjnd)
                .eq(PmsXmjxzbEntity::getXmbh, xmbh)
                .eq(PmsXmjxzbEntity::getDel,false);
        return mapStruct.toDTO(list(ew));
    }

    @Override
    public void del(String xmbh) {
        try {
            LambdaUpdateWrapper<PmsXmjxzbEntity> ew = new LambdaUpdateWrapper<>();
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            ew.eq(PmsXmjxzbEntity::getGsdm, gsdm)
                    .eq(PmsXmjxzbEntity::getKjnd, kjnd)
                    .eq(PmsXmjxzbEntity::getXmbh, xmbh)
                    .eq(PmsXmjxzbEntity::getDel, false)
                    .set(PmsXmjxzbEntity::getUpdatePeopleId, zydm)
                    .set(PmsXmjxzbEntity::getUpdatePeopleName, zymc)
                    .set(PmsXmjxzbEntity::getDelTime, LocalDateTime.now())
                    .set(PmsXmjxzbEntity::getDel, true)
                    .set(PmsXmjxzbEntity::getDelPeopleName, zymc)
                    .set(PmsXmjxzbEntity::getDelPeopleId, zydm);
            update(ew);
        } catch (Exception e) {
            throw new GlobalException("删除失败！！");
        }
    }

}




