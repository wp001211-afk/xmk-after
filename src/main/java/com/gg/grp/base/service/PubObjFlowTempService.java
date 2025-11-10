package com.gg.grp.base.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.base.model.pojo.PubObjFlowTemp;

import java.util.List;

/**
 * 对象流程模板Service接口
 * @author rmx
 */
public interface PubObjFlowTempService extends IService<PubObjFlowTemp> {

    /**
     * 根据单据类型ID查询流程模板
     * @param djlxid 单据类型ID
     * @return 流程模板列表
     */
    List<PubObjFlowTemp> selectListByDjlxid(Integer djlxid);
} 