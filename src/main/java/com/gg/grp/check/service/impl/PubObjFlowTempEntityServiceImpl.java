package com.gg.grp.check.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.check.mapper.PubObjFlowTempEntityMapper;
import com.gg.grp.check.model.PubObjFlowTempEntity;
import com.gg.grp.check.service.PubObjFlowTempEntityService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 对象流程模板Service实现类
 * @author rmx
 */
@Service
public class PubObjFlowTempEntityServiceImpl extends ServiceImpl<PubObjFlowTempEntityMapper, PubObjFlowTempEntity> implements PubObjFlowTempEntityService {

    @Override
    public List<PubObjFlowTempEntity> selectListByDjlxid(Integer djlxid,String serial) {
        LambdaQueryWrapper<PubObjFlowTempEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PubObjFlowTempEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PubObjFlowTempEntity::getDjlxid, djlxid);
        if (StringUtils.isNotBlank( serial)){
            ew.eq(PubObjFlowTempEntity::getXh, serial);
        }
        return list(ew);
    }

    @Override
    public String selectJdmcByJddmAndDjlxid(Integer djlxid, Integer jddm) {
        return baseMapper.selectJdmcByJddm(LoginInfo.getCurrCorpCode(), djlxid, jddm);
    }

    @Override
    public List<PubObjFlowTempEntity> selectByDjlxidInJddm(Integer djlxid, List<Integer> jddm,String zxlxdm) {
        return baseMapper.selectByDjlxIdInJddm(LoginInfo.getCurrCorpCode(), String.valueOf(djlxid), jddm,zxlxdm);
    }
} 