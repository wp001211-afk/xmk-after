package com.gg.grp.contract.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.contract.dto.ContractRecordQrsxxDTO;
import com.gg.grp.contract.mapStruct.ContractRecordQrsxxEDMapStruct;
import com.gg.grp.contract.model.*;
import com.gg.grp.contract.model.ContractRecordQrsxxEntity;
import com.gg.grp.contract.model.ContractRecordQrsxxEntity;
import com.gg.grp.contract.model.ContractRecordQrsxxEntity;
import com.gg.grp.contract.service.ContractRecordQrsxxEntityService;
import com.gg.grp.contract.mapper.ContractRecordQrsxxEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicInteger;

/**
* @author 123
* @description 针对表【CONTRACT_RECORD_QRSXX(合同备案——确认书信息)】的数据库操作Service实现
* @createDate 2025-12-18 18:58:23
*/
@Service
public class ContractRecordQrsxxEntityServiceImpl extends ServiceImpl<ContractRecordQrsxxEntityMapper, ContractRecordQrsxxEntity>
    implements ContractRecordQrsxxEntityService{

    @Autowired
    private ContractRecordQrsxxEDMapStruct contractRecordQrsxxEDMapStruct;
    @Override
    public ContractRecordQrsxxDTO saveOne(ContractRecordQrsxxDTO dto, String djbh) {
        try {
            // 设置创建相关信息
            AtomicInteger xh = new AtomicInteger(1);
            dto.setGsdm(LoginInfo.getCurrCorpCode());
            dto.setKjnd(LoginInfo.getCurrAccountantYear());
            dto.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
            dto.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
            dto.setCreateTime(LocalDateTime.now());
            dto.setXh(xh.getAndIncrement());
            dto.setDjbh(djbh);
            dto.setQrsjeJedx(AmountToChineseUtil.convert(dto.getQrsje()));
            dto.setBazfjeJedx(AmountToChineseUtil.convert(dto.getBazfje()));
            ContractRecordQrsxxEntity entity = contractRecordQrsxxEDMapStruct.toEntity(dto);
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
    public ContractRecordQrsxxDTO updateOne(ContractRecordQrsxxDTO dto, String djbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        // 设置更新相关信息
        dto.setUpdatePeopleId(LoginInfo.getCurrEmployeeCode());
        dto.setUpdatePeopleName(LoginInfo.getCurrEmployeeName());
        dto.setUpdateTime(LocalDateTime.now());
        dto.setQrsjeJedx(AmountToChineseUtil.convert(dto.getQrsje()));
        dto.setBazfjeJedx(AmountToChineseUtil.convert(dto.getBazfje()));
        ContractRecordQrsxxEntity entity = contractRecordQrsxxEDMapStruct.toEntity(dto);

        LambdaUpdateWrapper<ContractRecordQrsxxEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(ContractRecordQrsxxEntity::getDjbh, djbh)
                .eq(ContractRecordQrsxxEntity::getGsdm, gsdm)
                .eq(ContractRecordQrsxxEntity::getDel, false)
                .eq(ContractRecordQrsxxEntity::getKjnd, kjnd);

        boolean updated = update(entity, ew);
        if (updated) {
            return findByDjbh(djbh);
        } else {
            throw new GlobalException("更新异常");
        }
    }

    @Override
    public ContractRecordQrsxxDTO findByDjbh(String djbh) {
        LambdaQueryWrapper<ContractRecordQrsxxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(ContractRecordQrsxxEntity::getDjbh, djbh)
                .eq(ContractRecordQrsxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ContractRecordQrsxxEntity::getDel, false)
                .eq(ContractRecordQrsxxEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        return contractRecordQrsxxEDMapStruct.toDTO(getOne(ew));
    }

    @Override
    public void del(String djbh) {
        LambdaUpdateWrapper<ContractRecordQrsxxEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(ContractRecordQrsxxEntity::getDjbh, djbh)
                .eq(ContractRecordQrsxxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(ContractRecordQrsxxEntity::getDel, false)
                .eq(ContractRecordQrsxxEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(ContractRecordQrsxxEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                .set(ContractRecordQrsxxEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName())
                .set(ContractRecordQrsxxEntity::getUpdateTime, LocalDateTime.now())
                .set(ContractRecordQrsxxEntity::getDel, true)
                .set(ContractRecordQrsxxEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(ContractRecordQrsxxEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(ContractRecordQrsxxEntity::getDelTime, LocalDateTime.now());
        boolean updated = update(ew);
        if (!updated) {
            throw new GlobalException("删除异常");
        }
    }
}




