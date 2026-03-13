package com.gg.grp.check.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;
import com.gg.grp.check.model.CirculationRecipientsEntity;
import com.gg.grp.check.mapper.CirculationRecipientsEntityMapper;
import com.gg.grp.check.service.CirculationRecipientsEntityService;
/**
 * @author: WangPeng
 * @createTime: 2026/03/06 11:07
 * @description:
 * @version: v1.0
 */
@Service
public class CirculationRecipientsEntityServiceImpl extends ServiceImpl<CirculationRecipientsEntityMapper, CirculationRecipientsEntity> implements CirculationRecipientsEntityService{

    @Override
    public int updateBatch(List<CirculationRecipientsEntity> list) {
        return baseMapper.updateBatch(list);
    }
    @Override
    public int updateBatchSelective(List<CirculationRecipientsEntity> list) {
        return baseMapper.updateBatchSelective(list);
    }
    @Override
    public int batchInsert(List<CirculationRecipientsEntity> list) {
        return baseMapper.batchInsert(list);
    }
}
