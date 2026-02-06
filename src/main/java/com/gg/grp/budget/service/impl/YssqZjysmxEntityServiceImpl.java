package com.gg.grp.budget.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.budget.dto.YssqZjysmxDTO;
import com.gg.grp.budget.mapStruct.YssqZjysmxEDMapStrcut;
import com.gg.grp.budget.mapper.YssqZjysmxEntityMapper;
import com.gg.grp.budget.model.YssqZjysmxEntity;
import com.gg.grp.budget.service.YssqZjysmxEntityService;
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
* @description 针对表【YSSQ_ZJYSMX(资金预算明细)】的数据库操作Service实现
* @createDate 2025-12-09 19:24:59
*/
@Service
public class YssqZjysmxEntityServiceImpl extends ServiceImpl<YssqZjysmxEntityMapper, YssqZjysmxEntity>
    implements YssqZjysmxEntityService {
    // 在类顶部添加日志声明
    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(YssqZjysmxEntityServiceImpl.class);
    @Autowired
    private YssqZjysmxEDMapStrcut yssqZjysmxEDMapStrcut;
    @Override
    public List<YssqZjysmxDTO> saveList(List<YssqZjysmxDTO> yssqZjysmxDTOList, String djbh, String xmbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            List<YssqZjysmxDTO> dtos = yssqZjysmxDTOList.stream().peek(item -> {
                item.setGsdm(LoginInfo.getCurrCorpCode());
                item.setKjnd(LoginInfo.getCurrAccountantYear());
                item.setXmbh(xmbh);
                item.setDjbh(djbh);
                item.setJedx(AmountToChineseUtil.convert(item.getMoney()));
                item.setCreatePeopleId(LoginInfo.getCurrEmployeeCode());
                item.setCreatePeopleName(LoginInfo.getCurrEmployeeName());
                item.setXh(xh.getAndIncrement());
            }).collect(Collectors.toList());
            List<YssqZjysmxEntity> entityList = yssqZjysmxEDMapStrcut.toEntity(dtos);
            boolean b = true;
            for (YssqZjysmxEntity entity : entityList) {
                entity.setId(null);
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
    public List<YssqZjysmxDTO> findByDjbh(String djbh) {
        LambdaQueryWrapper<YssqZjysmxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(YssqZjysmxEntity::getDjbh, djbh)
                .eq(YssqZjysmxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(YssqZjysmxEntity::getDel, 0);
        List<YssqZjysmxEntity> list = list(ew);
        return yssqZjysmxEDMapStrcut.toDTO(list);
    }

    @Override
    public List<YssqZjysmxDTO> updateList(List<YssqZjysmxDTO> YssqZjysmxDTOList, String djbh, String xmbh) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        Map<Boolean, List<YssqZjysmxDTO>> map = YssqZjysmxDTOList.stream()
                .collect(Collectors.partitioningBy(item -> StringTool.isNotEmpty(item.getDjbh())));
        List<YssqZjysmxDTO> YssqZjysmxDTOS = map.get(true);
        if (!YssqZjysmxDTOS.isEmpty()) {
            yssqZjysmxEDMapStrcut.toEntity(YssqZjysmxDTOS)
                    .forEach(item -> {
                        LambdaUpdateWrapper<YssqZjysmxEntity> ew = new LambdaUpdateWrapper<>();
                        ew.eq(YssqZjysmxEntity::getId, item.getId())
                                .eq(YssqZjysmxEntity::getDjbh, djbh)
                                .eq(YssqZjysmxEntity::getGsdm, gsdm)
                                .eq(YssqZjysmxEntity::getDel, 0)
                                .eq(YssqZjysmxEntity::getKjnd, kjnd)
                                .set(YssqZjysmxEntity::getUpdatePeopleId, LoginInfo.getCurrEmployeeCode())
                                .set(YssqZjysmxEntity::getUpdatePeopleName, LoginInfo.getCurrEmployeeName());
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
        LambdaUpdateWrapper<YssqZjysmxEntity> ew = new LambdaUpdateWrapper<>();
        ew.eq(YssqZjysmxEntity::getDjbh, djbh)
                .eq(YssqZjysmxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(YssqZjysmxEntity::getDel, 0)
                .set(YssqZjysmxEntity::getDel, 1)
                .set(YssqZjysmxEntity::getDelPeopleId, LoginInfo.getCurrEmployeeCode())
                .set(YssqZjysmxEntity::getDelPeopleName, LoginInfo.getCurrEmployeeName())
                .set(YssqZjysmxEntity::getDelTime, LocalDateTime.now());
        boolean update = update(ew);
        if (!update) {
            throw new GlobalException("删除异常");
        }
    }

    @Override
    public List<YssqZjysmxDTO> findByXmbh(String xmbh) {
        LambdaQueryWrapper<YssqZjysmxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(YssqZjysmxEntity::getXmbh, xmbh)
                .eq(YssqZjysmxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(YssqZjysmxEntity::getDel, 0);
        List<YssqZjysmxEntity> list = list(ew);
        return yssqZjysmxEDMapStrcut.toDTO(list);
    }
}




