package com.gg.grp.project.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.budget.dto.HbgJxmbDTO;
import com.gg.grp.budget.mapStruct.HbgJxmbEDMapStruct;
import com.gg.grp.budget.model.HbgJxmbEntity;
import com.gg.grp.project.dto.PmsNdJxDTO;
import com.gg.grp.project.mapStruct.PmsNdJxEDMaPStruct;
import com.gg.grp.project.model.PmsNdjxEntity;
import com.gg.grp.project.service.PmsNdjxEntityService;
import com.gg.grp.project.mapper.PmsNdjxEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
* @author 123
* @description 针对表【PMS_NDJX(项目申报——年度绩效表)】的数据库操作Service实现
* @createDate 2026-01-08 19:08:54
*/
@Service
@RequiredArgsConstructor
public class PmsNdjxEntityServiceImpl extends ServiceImpl<PmsNdjxEntityMapper, PmsNdjxEntity>
    implements PmsNdjxEntityService{

    private final PmsNdJxEDMaPStruct mapStruct;
    @Override
    public PmsNdJxDTO saveOne(PmsNdJxDTO dto, String xmbh) {
        try {
            // 设置创建相关信息
            dto.setGsdm(LoginInfo.getCurrCorpCode());
            dto.setKjnd(LoginInfo.getCurrAccountantYear());
            dto.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            dto.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            dto.setCreateTime(LocalDateTime.now());
            dto.setXmbh(xmbh);
            PmsNdjxEntity entity = mapStruct.toEntity(dto);
            entity.setId(null);
            boolean saved = save(entity);
            if (saved) {
                return findByDjbh(xmbh);
            } else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存异常: " + e.getMessage());
        }
    }

    @Override
    public PmsNdJxDTO updateOne(PmsNdJxDTO dto, String xmbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        dto.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        dto.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        dto.setUpdateTime(LocalDateTime.now());
        PmsNdjxEntity entity = mapStruct.toEntity(dto);

        LambdaUpdateWrapper<PmsNdjxEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PmsNdjxEntity::getXmbh, xmbh)
                .eq(PmsNdjxEntity::getGsdm, gsdm)
                .eq(PmsNdjxEntity::getDel, false)
                .eq(PmsNdjxEntity::getKjnd, kjnd);
        boolean updated = update(entity, ew);
        if (updated) {
            return findByDjbh(xmbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public PmsNdJxDTO findByDjbh(String xmbh) {
        LambdaQueryWrapper<PmsNdjxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PmsNdjxEntity::getXmbh, xmbh)
                .eq(PmsNdjxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsNdjxEntity::getDel, false)
                .eq(PmsNdjxEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        return mapStruct.toDTO(getOne(ew));
    }

    @Override
    public void del(String xmbh) {
        LambdaUpdateWrapper<PmsNdjxEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PmsNdjxEntity::getXmbh, xmbh)
                .eq(PmsNdjxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsNdjxEntity::getDel, false)
                .eq(PmsNdjxEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(PmsNdjxEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(PmsNdjxEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(PmsNdjxEntity::getUpdateTime, LocalDateTime.now())
                .set(PmsNdjxEntity::getDel, true)
                .set(PmsNdjxEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(PmsNdjxEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(PmsNdjxEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }
}




