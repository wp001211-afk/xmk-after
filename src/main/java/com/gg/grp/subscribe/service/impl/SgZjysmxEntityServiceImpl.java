package com.gg.grp.subscribe.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.subscribe.dto.SgProcurementInformationDTO;
import com.gg.grp.subscribe.dto.SgZjysmxDTO;
import com.gg.grp.subscribe.mapStrust.SgZjysmxEDMapStrcut;
import com.gg.grp.subscribe.model.SgZjysmxEntity;
import com.gg.grp.subscribe.model.SgZjysmxEntity;
import com.gg.grp.subscribe.model.SgZjysmxEntity;
import com.gg.grp.subscribe.model.SgZjysmxEntity;
import com.gg.grp.subscribe.service.SgZjysmxEntityService;
import com.gg.grp.subscribe.mapper.SgZjysmxEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
* @author 123
* @description 针对表【SG_ZJYSMX(资金预算明细)】的数据库操作Service实现
* @createDate 2025-12-09 19:24:59
*/
@Service
public class SgZjysmxEntityServiceImpl extends ServiceImpl<SgZjysmxEntityMapper, SgZjysmxEntity>
    implements SgZjysmxEntityService{
    // 在类顶部添加日志声明
    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(SgZjysmxEntityServiceImpl.class);
    @Autowired
    private SgZjysmxEDMapStrcut sgZjysmxEDMapStrcut;
    @Override
    public List<SgZjysmxDTO> saveList(List<SgZjysmxDTO> sgZjysmxDTOList, String djbh, String xmbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            List<SgZjysmxDTO> dtos = sgZjysmxDTOList.stream().peek(item -> {
                item.setGsdm(LoginInfo.getCurrCorpCode());
                item.setKjnd(LoginInfo.getCurrAccountantYear());
                item.setXmbh(xmbh);
                item.setDjbh(djbh);
                item.setJedx(AmountToChineseUtil.convert(item.getMoney()));
                item.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
                item.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
                item.setXh(xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<SgZjysmxEntity> entityList = sgZjysmxEDMapStrcut.toEntity(dtos);
            boolean b = true;
            for (SgZjysmxEntity entity : entityList) {
                b = b && save(entity);
            }
            if (b) {
                return findByDjbh(djbh);
            } else {
                throw new GlobalException("保存异常");
            }
        } catch (Exception e) {
            logger.error("保存采购方案信息时发生异常: ", e);
            throw new GlobalException("保存异常: " + e.getMessage(), e);
        }
    }

    @Override
    public List<SgZjysmxDTO> findByDjbh(String djbh) {
        LambdaQueryWrapper<SgZjysmxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(SgZjysmxEntity::getDjbh, djbh)
                .eq(SgZjysmxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(SgZjysmxEntity::getDel, 0)
                .eq(SgZjysmxEntity::getKjnd, LoginInfo.getCurrAccountantYear());
        List<SgZjysmxEntity> list = list(ew);
        return sgZjysmxEDMapStrcut.toDTO(list);
    }

    @Override
    public List<SgZjysmxDTO> updateList(List<SgZjysmxDTO> sgZjysmxDTOList, String djbh, String xmbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        Map<Boolean, List<SgZjysmxDTO>> map = sgZjysmxDTOList.stream()
                .collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getDjbh())));
        List<SgZjysmxDTO> sgZjysmxDTOS = map.get(true);
        if (!sgZjysmxDTOS.isEmpty()) {
            sgZjysmxEDMapStrcut.toEntity(sgZjysmxDTOS)
                    .forEach(item -> {
                        LambdaUpdateWrapper<SgZjysmxEntity> ew = new LambdaUpdateWrapper<>();
                        ew.eq(SgZjysmxEntity::getId, item.getId())
                                .eq(SgZjysmxEntity::getDjbh, djbh)
                                .eq(SgZjysmxEntity::getGsdm, gsdm)
                                .eq(SgZjysmxEntity::getDel, 0)
                                .eq(SgZjysmxEntity::getKjnd, kjnd)
                                .set(SgZjysmxEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                                .set(SgZjysmxEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName());
                        item.setJedx( AmountToChineseUtil.convert(item.getMoney()));
                        update(item, ew);
                    });
        }
        if (!map.get(false).isEmpty()) {
            saveList(map.get(false),djbh,xmbh);
        }
        return findByDjbh(djbh);
    }

    @Override
    public void del(String djbh) {
        LambdaUpdateWrapper<SgZjysmxEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(SgZjysmxEntity::getDjbh, djbh)
                .eq(SgZjysmxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(SgZjysmxEntity::getDel, 0)
                .eq(SgZjysmxEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .set(SgZjysmxEntity::getDel, 1)
                .set(SgZjysmxEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(SgZjysmxEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(SgZjysmxEntity::getDelTime, LocalDateTime.now());
        boolean update = update(ew);
        if (!update) {
            throw new GlobalException("删除异常");
        }
    }
}




