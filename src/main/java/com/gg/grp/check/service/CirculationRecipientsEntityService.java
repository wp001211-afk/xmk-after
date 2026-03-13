package com.gg.grp.check.service;

import java.util.List;
import com.gg.grp.check.model.CirculationRecipientsEntity;
import com.baomidou.mybatisplus.extension.service.IService;
    /**
 * @author: WangPeng
 * @createTime: 2026/03/06 11:07
 * @description:
 * @version: v1.0
 */
public interface CirculationRecipientsEntityService extends IService<CirculationRecipientsEntity>{


    int updateBatch(List<CirculationRecipientsEntity> list);

    int updateBatchSelective(List<CirculationRecipientsEntity> list);

    int batchInsert(List<CirculationRecipientsEntity> list);

}
