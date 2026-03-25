package com.gg.grp.check.service;

import java.util.List;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.check.model.CirculationEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.check.param.CirculationParams;
import com.gg.grp.check.vo.CirculationMsgVO;
import com.github.pagehelper.PageInfo;

/**
 * @author: WangPeng
 * @createTime: 2026/03/06 11:05
 * @description:
 * @version: v1.0
 */
public interface CirculationEntityService extends IService<CirculationEntity>{


    int updateBatch(List<CirculationEntity> list);

    int updateBatchSelective(List<CirculationEntity> list);

    int batchInsert(List<CirculationEntity> list);


    void saveCirculation(CirculationParams params);

    void addCirculation(CirculationParams params);

    Integer queryUnreadCirculatedMsg( );

    PageInfo<CirculationMsgVO> queryCirculatedMsg(CirculationParams params);

    Boolean updateCirculatedMsg(String circulationId);
}
