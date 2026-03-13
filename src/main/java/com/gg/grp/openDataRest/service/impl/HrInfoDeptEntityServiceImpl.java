package com.gg.grp.openDataRest.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.model.pojo.PubBmxx;
import com.gg.grp.base.model.pojo.PubZyxx;
import com.gg.grp.base.service.BmxxService;
import com.gg.grp.openDataRest.model.HrInfoGrtxfsEntity;
import com.gg.grp.openDataRest.service.QueryDataService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;

import com.gg.grp.openDataRest.mapper.HrInfoDeptEntityMapper;
import com.gg.grp.openDataRest.model.HrInfoDeptEntity;
import com.gg.grp.openDataRest.service.HrInfoDeptEntityService;

/**
 * @author: WangPeng
 * @createTime: 2026/02/27 9:05
 * @description:
 * @version: v1.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class HrInfoDeptEntityServiceImpl extends ServiceImpl<HrInfoDeptEntityMapper, HrInfoDeptEntity> implements HrInfoDeptEntityService{

    private final QueryDataService queryDataService;
    private final BmxxService bmxxService;
    @Override
    public int updateBatch(List<HrInfoDeptEntity> list) {
        return baseMapper.updateBatch(list);
    }
    @Override
    public int updateBatchSelective(List<HrInfoDeptEntity> list) {
        return baseMapper.updateBatchSelective(list);
    }
    @Override
    public int batchInsert(List<HrInfoDeptEntity> list) {
        return baseMapper.batchInsert(list);
    }
    @Override
    public List<HrInfoDeptEntity> voChangeInfo(Object obj) {

        JSONObject getDataJson = JSON.parseObject(String.valueOf(obj));
        JSONArray jsonArray = getDataJson.getJSONArray("rows");
        List<HrInfoDeptEntity> entityList = jsonArray.toJavaList(HrInfoDeptEntity.class);
        for (HrInfoDeptEntity entity : entityList) {
            entity.setCreateTime(LocalDateTime.now());
            entity.setBatchNo(LocalDate.now()+"同步");
            entity.setUpdateTime(LocalDateTime.now());
//            entity.setSyncTime(LocalDateTime.now());
        }
        return entityList;
    }
    /**
     * 增量更新：只插入新数据或更新修改的数据
     */
    @Override
    public int incrementalUpdate(Map<String, String> params) {
        try {
            // 获取远程数据
            Object remoteData = queryDataService.queryDeptData(params);
            List<HrInfoDeptEntity> remoteEntities = voChangeInfo(remoteData);

            // 检查数据库中是否存在相同职工号的数据
            List<HrInfoDeptEntity> updatedEntities = new ArrayList<>();
            for (HrInfoDeptEntity entity : remoteEntities) {
                // 查找数据库中是否存在相同的职工号
                HrInfoDeptEntity existingEntity = baseMapper.selectOne(
                        new LambdaQueryWrapper<HrInfoDeptEntity>()
                                .eq(HrInfoDeptEntity::getDwh, entity.getDwh())
                                .orderByDesc(HrInfoDeptEntity::getUpdateTime)
                                .last("LIMIT 1")
                );

                if (existingEntity != null) {
                    // 如果存在，更新现有记录
                    entity.setId(existingEntity.getId()); // 使用现有ID
//                    entity.setCreateTime(existingEntity.getCreateTime()); // 保持原始创建时间
//                    entity.setUpdateTime(LocalDateTime.now());
                    updatedEntities.add(entity);
                } else {
                    // 如果不存在，设置新记录
                    entity.setId(null); // 确保ID为null让数据库自动生成
//                    entity.setCreateTime(LocalDateTime.now());
//                    entity.setUpdateTime(LocalDateTime.now());
                    updatedEntities.add(entity);
                }
            }

            // 分离需要插入和更新的记录
            List<HrInfoDeptEntity> insertList = new ArrayList<>();
            List<HrInfoDeptEntity> updateList = new ArrayList<>();

            for (HrInfoDeptEntity entity : updatedEntities) {
                if (entity.getId() == null) {
                    insertList.add(entity);
                } else {
                    updateList.add(entity);
                }
            }

            int insertCount = 0;
            int updateCount = 0;

            // 批量插入新记录
            if (!insertList.isEmpty()) {
                insertCount = baseMapper.batchInsert(insertList);
            }

            // 批量更新现有记录
            if (!updateList.isEmpty()) {
                updateCount = baseMapper.updateBatch(updateList);
            }

            return insertCount + updateCount;
        } catch (Exception e) {
            throw new RuntimeException("增量更新失败: " + e.getMessage(), e);
        }
    }

    /**
     * 全量更新：清空现有数据并重新插入所有数据
     */
    @Override
    public int fullUpdate(Map<String, String> params) {
        try {
            // 删除所有现有数据
            baseMapper.delete(new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<>());

            // 分页获取远程数据
            List<HrInfoDeptEntity> allRemoteEntities = fetchAllPagedData(params);
            log.info("获取远程数据完成:{}" , allRemoteEntities);
            log.info("获取远程数据完成，共有数据：" + allRemoteEntities.size());

            // 批量插入所有数据
            int insertCount = 0;
            if (!allRemoteEntities.isEmpty()) {
                // 分批插入，避免一次性插入过多数据导致性能问题 // 每批插入的数量
                int batchSize = 100;
                for (int i = 0; i < allRemoteEntities.size(); i += batchSize) {
                    int endIndex = Math.min(i + batchSize, allRemoteEntities.size());
                    List<HrInfoDeptEntity> batchList = allRemoteEntities.subList(i, endIndex);
                    insertCount += baseMapper.batchInsert(batchList);
                    batchList.forEach(entity -> {
                        PubBmxx pubBmxx = bmxxService.qryDeptByCode(entity.getDwh());
                        LambdaQueryWrapper<PubBmxx> wrapper = new LambdaQueryWrapper<>();
                        wrapper.eq(PubBmxx::getBmdm, entity.getDwh());
                        if (pubBmxx != null){
                            pubBmxx.setBmmc(entity.getDwmc());
                            pubBmxx.setBmlb(entity.getDwlbm());
                            pubBmxx.setFzrdm(entity.getDwxzfzrh());
                            pubBmxx.setFzrdm2(entity.getFgld());
                            pubBmxx.setTel(entity.getDzxx());
                            pubBmxx.setZjm(entity.getDwjp());
                            pubBmxx.setJlrId(LoginInfo.getCurrEmployeeCode());
                            pubBmxx.setJlRq(String.valueOf(LocalDateTime.now()).substring(0,10));
                            pubBmxx.setXgrId(LoginInfo.getCurrEmployeeCode());
                            pubBmxx.setXgRq(String.valueOf(LocalDateTime.now()).substring(0,10));
                            pubBmxx.setSyzt(entity.getDwyxbs());
                            pubBmxx.setBmid(entity.getLsdwh());
                            log.info("更新部门信息：{}" , pubBmxx);
                            bmxxService.update( pubBmxx, wrapper);
                        }else {
                            pubBmxx = new PubBmxx();
                            pubBmxx.setGsdm(LoginInfo.getCurrCorpCode());
                            pubBmxx.setKjnd(LoginInfo.getCurrAccountantYear());
                            pubBmxx.setBmdm(entity.getDwh());
                            pubBmxx.setBmmc(entity.getDwmc());
                            pubBmxx.setBmlb(entity.getDwlbm());
                            pubBmxx.setFzrdm(entity.getDwxzfzrh());
                            pubBmxx.setFzrdm2(entity.getFgld());
                            pubBmxx.setTel(entity.getDzxx());
                            pubBmxx.setZjm(entity.getDwjp());
                            pubBmxx.setJlrId(LoginInfo.getCurrEmployeeCode());
                            pubBmxx.setJlRq(String.valueOf(LocalDateTime.now()).substring(0,10));
                            pubBmxx.setXgrId(LoginInfo.getCurrEmployeeCode());
                            pubBmxx.setXgRq(String.valueOf(LocalDateTime.now()).substring(0,10));
                            pubBmxx.setSyzt(entity.getDwyxbs());
                            pubBmxx.setBmid(entity.getLsdwh());
                            log.info("新增部门信息：{}" , pubBmxx);
                            bmxxService.save(pubBmxx);
                        }
                    });
                }
            }
            return insertCount;
        } catch (Exception e) {
            throw new RuntimeException("全量更新失败: " + e.getMessage(), e);
        }
    }

    /**
     * 分页获取所有数据
     * @param params 原始参数
     * @return 所有数据列表
     */
    private List<HrInfoDeptEntity> fetchAllPagedData(Map<String, String> params) {
        List<HrInfoDeptEntity> allData = new ArrayList<>();
        int offset = 0;
        // 每页获取100条数据，可根据实际情况调整
        int limit = 1000;
        boolean hasMoreData = true;

        while (hasMoreData) {
            // 添加分页参数
            Map<String, String> pagedParams = new HashMap<>(params);
            pagedParams.put("offset", String.valueOf(offset));
            pagedParams.put("limit", String.valueOf(limit));

            // 获取分页数据
            Object remoteData = queryDataService.queryDeptData(pagedParams);
            log.info("获取返回数据体1: {}", remoteData);
            // 解析响应数据
            JSONObject response =JSON.parseObject(String.valueOf(remoteData));
            JSONArray rows = response.getJSONArray("rows");
            log.info("获取部门数据数组: {}", rows);
            int totalCount = response.getInteger("totalCount");
            log.info("获取数据总数: {}", totalCount);
            if (rows != null && !rows.isEmpty()) {
                List<HrInfoDeptEntity> pageData = voChangeInfo(response);
                log.info("转换后部门数据: {}", pageData);
                allData.addAll(pageData);

                // 检查是否还有更多数据
                if (allData.size() >= totalCount) {
                    hasMoreData = false;
                } else {
                    offset += limit;
                }
            } else {
                // 如果没有更多数据，则退出循环
                hasMoreData = false;
            }

        }
        return allData;
    }


}
