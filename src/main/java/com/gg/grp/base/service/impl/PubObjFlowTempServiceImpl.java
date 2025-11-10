package com.gg.grp.base.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.mapper.PubObjFlowTempMapper;
import com.gg.grp.base.model.pojo.PubObjFlowTemp;
import com.gg.grp.base.service.PubObjFlowTempService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 对象流程模板Service实现类
 * @author rmx
 */
@Service
public class PubObjFlowTempServiceImpl extends ServiceImpl<PubObjFlowTempMapper, PubObjFlowTemp> implements PubObjFlowTempService {

    @Override
    public List<PubObjFlowTemp> selectListByDjlxid(Integer djlxid) {
        return baseMapper.selectListByDjlxid(djlxid);
    }
} 