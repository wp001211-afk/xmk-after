package com.gg.grp.acceptance.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.acceptance.dto.AcceptanceAdvanceApplyHtmxDTO;
import com.gg.grp.acceptance.mapStruct.AcceptanceAdvanceApplyHtmxEDMapStruct;
import com.gg.grp.acceptance.mapper.AcceptanceAdvanceApplyHtmxEntityMapper;
import com.gg.grp.acceptance.model.AcceptanceAdvanceApplyHtmxEntity;
import com.gg.grp.acceptance.service.AcceptanceAdvanceApplyHtmxEntityService;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.common.tool.AmountToChineseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2026/04/17 17:50
 * @description:
 * @version: v1.0
 */
@Service
@RequiredArgsConstructor
public class AcceptanceAdvanceApplyHtmxEntityServiceImpl extends ServiceImpl<AcceptanceAdvanceApplyHtmxEntityMapper, AcceptanceAdvanceApplyHtmxEntity>
        implements AcceptanceAdvanceApplyHtmxEntityService {

    private final AcceptanceAdvanceApplyHtmxEDMapStruct acceptanceAdvanceApplyHtmxEDMapStruct;

    @Override
    public int updateBatch(List<AcceptanceAdvanceApplyHtmxEntity> list) {
        return baseMapper.updateBatch(list);
    }

    @Override
    public int updateBatchSelective(List<AcceptanceAdvanceApplyHtmxEntity> list) {
        return baseMapper.updateBatchSelective(list);
    }

    @Override
    public int batchInsert(List<AcceptanceAdvanceApplyHtmxEntity> list) {
        return baseMapper.batchInsert(list);
    }

    @Override
    public AcceptanceAdvanceApplyHtmxEntity selectByPrimaryKey(Integer id) {
        return getById(id);
    }

    @Override
    public List<AcceptanceAdvanceApplyHtmxDTO> saveList(List<AcceptanceAdvanceApplyHtmxDTO> acceptanceAdvanceApplyHtmxDTOS, String djbh) {
        try {
            AtomicInteger xh = new AtomicInteger(1);
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            LocalDateTime now = LocalDateTime.now();
            List<AcceptanceAdvanceApplyHtmxDTO> dtos = acceptanceAdvanceApplyHtmxDTOS.stream().peek(item -> {
                item.setId(null);
                item.setGsdm(gsdm);
                item.setKjnd(kjnd);
                item.setCreatePeopleId(zydm);
                item.setCreatePeopleName(zymc);
                item.setCreateTime(now);
                item.setDjbh(djbh);
                item.setXh(Long.valueOf(xh.getAndIncrement()));
                item.setDel("0");
                if (item.getHtje() != null) {
                    item.setHtjeJedx(AmountToChineseUtil.convert(item.getHtje()));
                }
            }).collect(Collectors.toList());
            List<AcceptanceAdvanceApplyHtmxEntity> entities = acceptanceAdvanceApplyHtmxEDMapStruct.toEntity(dtos);

            boolean saveResult = true;
            for (AcceptanceAdvanceApplyHtmxEntity entity : entities) {
                saveResult = saveResult && save(entity);
            }
            if (saveResult) {
                return findByDjbh(djbh);
            } else {
                throw new RuntimeException("保存异常");
            }
        } catch (Exception e) {
            throw new GlobalException("保存失败！！");
        }
    }

    @Override
    public List<AcceptanceAdvanceApplyHtmxDTO> updateList(List<AcceptanceAdvanceApplyHtmxDTO> acceptanceAdvanceApplyHtmxDTOS, String djbh) {
        try {
            String gsdm = LoginInfo.getCurrCorpCode();
            String kjnd = LoginInfo.getCurrAccountantYear();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            LocalDateTime now = LocalDateTime.now();
            AtomicInteger xh = new AtomicInteger(1);

            acceptanceAdvanceApplyHtmxDTOS.forEach(item -> {
                item.setGsdm(gsdm);
                item.setKjnd(kjnd);
                item.setDjbh(djbh);
                item.setXh(Long.valueOf(xh.getAndIncrement()));
                if (item.getHtje() != null) {
                    item.setHtjeJedx(AmountToChineseUtil.convert(item.getHtje()));
                }
            });

            List<AcceptanceAdvanceApplyHtmxDTO> updateDtos = acceptanceAdvanceApplyHtmxDTOS.stream()
                    .filter(item -> item.getId() != null)
                    .collect(Collectors.toList());
            if (!updateDtos.isEmpty()) {
                acceptanceAdvanceApplyHtmxEDMapStruct.toEntity(updateDtos).forEach(item -> {
                    LambdaUpdateWrapper<AcceptanceAdvanceApplyHtmxEntity> ew = new LambdaUpdateWrapper<>();
                    ew.eq(AcceptanceAdvanceApplyHtmxEntity::getId, item.getId())
                            .eq(AcceptanceAdvanceApplyHtmxEntity::getGsdm, gsdm)
                            .eq(AcceptanceAdvanceApplyHtmxEntity::getDjbh, djbh)
                            .eq(AcceptanceAdvanceApplyHtmxEntity::getDel, "0")
                            .set(AcceptanceAdvanceApplyHtmxEntity::getUpdatePeopleId, zydm)
                            .set(AcceptanceAdvanceApplyHtmxEntity::getUpdatePeopleName, zymc)
                            .set(AcceptanceAdvanceApplyHtmxEntity::getUpdateTime, now);
                    update(item, ew);
                });
            }

            List<AcceptanceAdvanceApplyHtmxDTO> insertDtos = acceptanceAdvanceApplyHtmxDTOS.stream()
                    .filter(item -> item.getId() == null)
                    .collect(Collectors.toList());
            if (!insertDtos.isEmpty()) {
                saveList(insertDtos, djbh);
            }
            return findByDjbh(djbh);
        } catch (Exception e) {
            throw new GlobalException("修改失败！！");
        }
    }

    @Override
    public List<AcceptanceAdvanceApplyHtmxDTO> findByDjbh(String djbh) {
        LambdaQueryWrapper<AcceptanceAdvanceApplyHtmxEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(AcceptanceAdvanceApplyHtmxEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(AcceptanceAdvanceApplyHtmxEntity::getDjbh, djbh)
                .eq(AcceptanceAdvanceApplyHtmxEntity::getDel, "0")
                .orderByAsc(AcceptanceAdvanceApplyHtmxEntity::getXh);
        return acceptanceAdvanceApplyHtmxEDMapStruct.toDTO(list(ew));
    }

    @Override
    public void del(String djbh) {
        try {
            LambdaUpdateWrapper<AcceptanceAdvanceApplyHtmxEntity> ew = new LambdaUpdateWrapper<>();
            String gsdm = LoginInfo.getCurrCorpCode();
            String zydm = LoginInfo.getCurrEmployeeCode();
            String zymc = LoginInfo.getCurrEmployeeName();
            LocalDateTime now = LocalDateTime.now();
            ew.eq(AcceptanceAdvanceApplyHtmxEntity::getGsdm, gsdm)
                    .eq(AcceptanceAdvanceApplyHtmxEntity::getDjbh, djbh)
                    .eq(AcceptanceAdvanceApplyHtmxEntity::getDel, "0")
                    .set(AcceptanceAdvanceApplyHtmxEntity::getUpdatePeopleId, zydm)
                    .set(AcceptanceAdvanceApplyHtmxEntity::getUpdatePeopleName, zymc)
                    .set(AcceptanceAdvanceApplyHtmxEntity::getUpdateTime, now)
                    .set(AcceptanceAdvanceApplyHtmxEntity::getDelTime, now)
                    .set(AcceptanceAdvanceApplyHtmxEntity::getDel, "1")
                    .set(AcceptanceAdvanceApplyHtmxEntity::getDelPeopleName, zymc)
                    .set(AcceptanceAdvanceApplyHtmxEntity::getDelPeopleId, zydm);
            update(ew);
        } catch (Exception e) {
            throw new GlobalException("删除失败！！");
        }
    }
}
