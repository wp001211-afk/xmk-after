package com.gg.grp.budget.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.argument.dto.LzglMlDTO;
import com.gg.grp.argument.model.LzglMlEntity;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.budget.dto.HbgJxmbDTO;
import com.gg.grp.budget.mapStruct.HbgJxmbEDMapStruct;
import com.gg.grp.budget.model.HbgJxmbEntity;
import com.gg.grp.budget.service.HbgJxmbEntityService;
import com.gg.grp.budget.mapper.HbgJxmbEntityMapper;
import com.gg.grp.check.model.PubObjFlowEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
* @author 123
* @description 针对表【HBG_JXMB(预算申报-绩效目标表（对应预算申报时的年度绩效表）)】的数据库操作Service实现
* @createDate 2026-01-07 10:49:03
*/
@Service
@RequiredArgsConstructor
public class HbgJxmbEntityServiceImpl extends ServiceImpl<HbgJxmbEntityMapper, HbgJxmbEntity>
    implements HbgJxmbEntityService{

    private final HbgJxmbEDMapStruct mapStruct;
    @Override
    public HbgJxmbDTO saveOne(HbgJxmbDTO hbgJxmbDTO, String xmbh, String djbh) {
        try {
            // 设置创建相关信息
            hbgJxmbDTO.setGsdm(LoginInfo.getCurrCorpCode());
            hbgJxmbDTO.setKjnd(LoginInfo.getCurrAccountantYear());
            hbgJxmbDTO.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            hbgJxmbDTO.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            hbgJxmbDTO.setCreateTime(LocalDateTime.now());
            hbgJxmbDTO.setXmbh(xmbh);
            hbgJxmbDTO.setDjbh(djbh);
            HbgJxmbEntity entity = mapStruct.toEntity(hbgJxmbDTO);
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
    public HbgJxmbDTO updateOne(HbgJxmbDTO hbgJxmbDTO, String xmbh, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        hbgJxmbDTO.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        hbgJxmbDTO.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        hbgJxmbDTO.setUpdateTime(LocalDateTime.now());
        HbgJxmbEntity entity = mapStruct.toEntity(hbgJxmbDTO);

        LambdaUpdateWrapper<HbgJxmbEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(HbgJxmbEntity::getDjbh, djbh)
                .eq(HbgJxmbEntity::getGsdm, gsdm)
                .eq(HbgJxmbEntity::getDel, false)
                .eq(HbgJxmbEntity::getKjnd, kjnd);
        boolean updated = update(entity, ew);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public HbgJxmbDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<HbgJxmbEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(HbgJxmbEntity::getDjbh, djbh)
                .eq(HbgJxmbEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(HbgJxmbEntity::getDel, false)
                .eq(HbgJxmbEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        return mapStruct.toDTO(getOne(ew));
    }

    @Override
    public void del(String djbh) {
        LambdaUpdateWrapper<HbgJxmbEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(HbgJxmbEntity::getDjbh, djbh)
                .eq(HbgJxmbEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(HbgJxmbEntity::getDel, false)
                .eq(HbgJxmbEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(HbgJxmbEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(HbgJxmbEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(HbgJxmbEntity::getUpdateTime, LocalDateTime.now())
                .set(HbgJxmbEntity::getDel, true)
                .set(HbgJxmbEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(HbgJxmbEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(HbgJxmbEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }
}




