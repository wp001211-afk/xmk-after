package com.gg.grp.budget.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.budget.dto.HbgXmgsDTO;
import com.gg.grp.budget.mapStruct.HbgXmgsEDMapStruct;
import com.gg.grp.budget.model.HbgXmgsEntity;
import com.gg.grp.budget.service.HbgXmgsEntityService;
import com.gg.grp.budget.mapper.HgbXmgsEntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
* @author 123
* @description 针对表【HGB_XMGS(预算申报- 项目概述表)】的数据库操作Service实现
* @createDate 2026-01-07 10:49:03
*/
@Service
@RequiredArgsConstructor
public class HbgXmgsEntityServiceImpl extends ServiceImpl<HgbXmgsEntityMapper, HbgXmgsEntity>
    implements HbgXmgsEntityService {

    private final HbgXmgsEDMapStruct mapStruct;
    @Override
    public HbgXmgsDTO saveOne(HbgXmgsDTO hbgXmgsDTO, String xmbh, String djbh) {
        try {
            // 设置创建相关信息
            hbgXmgsDTO.setGsdm(LoginInfo.getCurrCorpCode());
            hbgXmgsDTO.setKjnd(LoginInfo.getCurrAccountantYear());
            hbgXmgsDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            hbgXmgsDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            hbgXmgsDTO.setCreateTime(LocalDateTime.now());
            hbgXmgsDTO.setXmbh(xmbh);
            hbgXmgsDTO.setDjbh(djbh);
            HbgXmgsEntity entity = mapStruct.toEntity(hbgXmgsDTO);
            entity.setId(null);
            boolean saved = save(entity);
            if (saved) {
                return findByDjbh( djbh);
            } else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存异常: " + e.getMessage());
        }
    }

    @Override
    public HbgXmgsDTO updateOne(HbgXmgsDTO hbgXmgsDTO, String xmbh, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        hbgXmgsDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        hbgXmgsDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        hbgXmgsDTO.setUpdateTime(LocalDateTime.now());
        HbgXmgsEntity entity = mapStruct.toEntity(hbgXmgsDTO);

        LambdaUpdateWrapper<HbgXmgsEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(HbgXmgsEntity::getDjbh, djbh)
                .eq(HbgXmgsEntity::getGsdm, gsdm)
                .eq(HbgXmgsEntity::getDel, false)
                .eq(HbgXmgsEntity::getKjnd, kjnd);
        boolean updated = update(entity, ew);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public HbgXmgsDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<HbgXmgsEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(HbgXmgsEntity::getDjbh, djbh)
                .eq(HbgXmgsEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(HbgXmgsEntity::getDel, false)
                .eq(HbgXmgsEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        return mapStruct.toDTO(getOne(ew));
    }

    @Override
    public void del(String djbh) {
        LambdaUpdateWrapper<HbgXmgsEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(HbgXmgsEntity::getDjbh, djbh)
                .eq(HbgXmgsEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(HbgXmgsEntity::getDel, false)
                .eq(HbgXmgsEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(HbgXmgsEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(HbgXmgsEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(HbgXmgsEntity::getUpdateTime, LocalDateTime.now())
                .set(HbgXmgsEntity::getDel, true)
                .set(HbgXmgsEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(HbgXmgsEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(HbgXmgsEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }
}




