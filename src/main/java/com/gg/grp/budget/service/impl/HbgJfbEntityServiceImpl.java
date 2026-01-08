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
            Map<Boolean, List<HbgJfbDTO>> map = list.stream().collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getDjbh())));
            List<HbgJfbDTO> updateHbgJfbDTOS = map.get(true);
            if (!updateHbgJfbDTOS.isEmpty()){
                mapStruct.toEntity(updateHbgJfbDTOS).forEach(item -> {
                    LambdaUpdateWrapper<HbgJfbEntity> ew = new LambdaUpdateWrapper<>();
                    ew.eq(HbgJfbEntity::getId, item.getId())
                            .eq(HbgJfbEntity::getKjnd, kjnd)
                            .eq(HbgJfbEntity::getGsdm, gsdm)
                            .eq(HbgJfbEntity::getXmbh, xmbh)
                            .eq(HbgJfbEntity::getDjbh, djbh)
                            .eq(HbgJfbEntity::getDel, false)
                            .set(HbgJfbEntity::getUpdatePeopleId, zydm)
                            .set(HbgJfbEntity::getUpdatePeopleName, zymc);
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




