package com.gg.grp.project.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.mapStruct.PmsFundsSourceEDMapStruct;
import com.gg.grp.project.model.PmsFundsSourceEntity;
import com.gg.grp.project.service.PmsFundsSourceEntityService;
import com.gg.grp.project.mapper.PmsFundsSourceEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【PMS_FUNDS_SOURCE(项目申报——项目资金来源)】的数据库操作Service实现
* @createDate 2025-11-12 11:32:14
*/
@Service
public class PmsFundsSourceEntityServiceImpl extends ServiceImpl<PmsFundsSourceEntityMapper, PmsFundsSourceEntity>
    implements PmsFundsSourceEntityService{



    @Autowired
    private PmsFundsSourceEDMapStruct pmsFundsSourceEDMapStruct;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<PmsFundsSourceDTO> saveList(List<PmsFundsSourceDTO> pmsFundsSourceDTOS, Integer xmlsh, String xmbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            List<PmsFundsSourceDTO> dtos = pmsFundsSourceDTOS.stream().peek(item -> {
                item.setXmlsh(xmlsh);
                item.setGsdm(LoginInfo.getCurrCorpCode());
                item.setKjnd(LoginInfo.getCurrAccountantYear());
                item.setXmbh(xmbh);
                item.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
                item.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
                item.setXh(xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<PmsFundsSourceEntity> entityList = pmsFundsSourceEDMapStruct.toEntity(dtos);
            boolean b = true;
            for (PmsFundsSourceEntity entity : entityList) {
                b = b && save(entity);
            }
            if (b) {
                return findByBid( xmbh);
            } else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new GlobalException("保存异常: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<PmsFundsSourceDTO> findByBid(String xmbh) {
        LambdaQueryWrapper<PmsFundsSourceEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PmsFundsSourceEntity::getXmbh, xmbh)
                .eq(PmsFundsSourceEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsFundsSourceEntity::getDel, 0)
                .eq(PmsFundsSourceEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        List<PmsFundsSourceEntity> list = list(ew);
        return pmsFundsSourceEDMapStruct.toDTO(list);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<PmsFundsSourceDTO> updateList(List<PmsFundsSourceDTO> pmsFundsSourceDTOS, Integer xmlsh, String xmbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        Map<Boolean, List<PmsFundsSourceDTO>> map = pmsFundsSourceDTOS.stream()
                .collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getXmbh())));
        List<PmsFundsSourceDTO> updatePmsFundsSourceDTOS = map.get(true);
        if (!updatePmsFundsSourceDTOS.isEmpty()) {
            pmsFundsSourceEDMapStruct.toEntity(updatePmsFundsSourceDTOS)
                    .forEach(item -> {
                        LambdaUpdateWrapper<PmsFundsSourceEntity> ew = new LambdaUpdateWrapper<>();
                        ew.eq(PmsFundsSourceEntity::getId, item.getId())
                                .eq(PmsFundsSourceEntity::getXmlsh, xmlsh)
                                .eq(PmsFundsSourceEntity::getXmbh, xmbh)
                                .eq(PmsFundsSourceEntity::getGsdm, gsdm)
                                .eq(PmsFundsSourceEntity::getDel, 0)
                                .eq(PmsFundsSourceEntity::getKjnd, kjnd)
                                .set(PmsFundsSourceEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                                .set(PmsFundsSourceEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName());
                        update(item, ew);
                    });
        }
        if (!map.get(false).isEmpty()) {
            saveList(map.get(false), xmlsh, xmbh);
        }
        return findByBid(xmbh);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void del(Integer xmlsh, String xmbh) {
        LambdaUpdateWrapper<PmsFundsSourceEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PmsFundsSourceEntity::getXmlsh, xmlsh)
                .eq(PmsFundsSourceEntity::getXmbh, xmbh)
                .eq(PmsFundsSourceEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsFundsSourceEntity::getDel, 0)
                .eq(PmsFundsSourceEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(PmsFundsSourceEntity::getDel, 1)
                .set(PmsFundsSourceEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(PmsFundsSourceEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(PmsFundsSourceEntity::getDelTime, LocalDateTime.now());
        boolean update = update(ew);
        if (!update) {
            throw new GlobalException("删除异常");
        }
    }

    @Override
    public void del(String xmbh) {
        LambdaUpdateWrapper<PmsFundsSourceEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(PmsFundsSourceEntity::getXmbh, xmbh)
                .eq(PmsFundsSourceEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PmsFundsSourceEntity::getDel, 0)
                .eq(PmsFundsSourceEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(PmsFundsSourceEntity::getDel, 1)
                .set(PmsFundsSourceEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(PmsFundsSourceEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(PmsFundsSourceEntity::getDelTime, LocalDateTime.now());
        boolean update = update(ew);
        if (!update) {
            throw new GlobalException("删除异常");
        }
    }

}


