package com.gg.grp.check.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.check.mapper.PubObjFlowEntityMapper;
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.service.PubObjFlowEntityService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 对象流程Service实现类
 * @author rmx
 */
@Service
public class PubObjFlowEntityServiceImpl extends ServiceImpl<PubObjFlowEntityMapper, PubObjFlowEntity> implements PubObjFlowEntityService {

    @Override
    public List<PubObjFlowEntity> selectByBillno(String billno) {
        return baseMapper.selectByBillno(billno);
    }

    @Override
    public PubObjFlowEntity selectNowNodeByDjh(String modCode, String djlx, String djh) {
        return baseMapper.selectNowNodeByDjh(modCode, djlx, djh);
    }
    
    @Override
    public int deleteByBillno(String billno) {
        return baseMapper.deleteByBillno(billno);
    }
    
    @Override
    public int insert(PubObjFlowEntity pubObjFlow) {
        return baseMapper.insert(pubObjFlow);
    }


    @Override
    public Integer deleteByCon(String modCode, Integer billType, String mlid) {
        LambdaQueryWrapper<PubObjFlowEntity> ew = new LambdaQueryWrapper<>();
        ew.eq(PubObjFlowEntity::getGsdm, LoginInfo.getCurrCorpCode())
                .eq(PubObjFlowEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                .eq(PubObjFlowEntity::getModcode, modCode)
                .eq(PubObjFlowEntity::getDjlx, billType)
                .eq(PubObjFlowEntity::getDjh, mlid);
        return remove(ew) ? 1 : 0;
    }
} 