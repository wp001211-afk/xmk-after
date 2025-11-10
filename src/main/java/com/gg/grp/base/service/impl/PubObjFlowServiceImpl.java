package com.gg.grp.base.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.mapper.PubObjFlowMapper;
import com.gg.grp.base.model.pojo.PubObjFlow;
import com.gg.grp.base.service.PubObjFlowService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 对象流程Service实现类
 * @author rmx
 */
@Service
public class PubObjFlowServiceImpl extends ServiceImpl<PubObjFlowMapper, PubObjFlow> implements PubObjFlowService {

    @Override
    public List<PubObjFlow> selectByBillno(String billno) {
        return baseMapper.selectByBillno(billno);
    }

    @Override
    public PubObjFlow selectNowNodeByDjh(String modCode, String djlx, String djh) {
        return baseMapper.selectNowNodeByDjh(modCode, djlx, djh);
    }
    
    @Override
    public int deleteByBillno(String billno) {
        return baseMapper.deleteByBillno(billno);
    }
    
    @Override
    public int insert(PubObjFlow pubObjFlow) {
        return baseMapper.insert(pubObjFlow);
    }
} 