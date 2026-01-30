package com.gg.grp.check.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.check.model.PubObjFlowTempEntity;

import java.util.List;

/**
 * 对象流程模板Service接口
 * @author rmx
 */
public interface PubObjFlowTempEntityService extends IService<PubObjFlowTempEntity> {

    /**
     * 根据单据类型ID查询流程模板
     * @param djlxid 单据类型ID
     * @return 流程模板列表
     */
    List<PubObjFlowTempEntity> selectListByDjlxid(Integer djlxid,String serial);

    /**
     * 根据节点代码查询节点名称
     *
     * @param djlxid 单据类型id
     * @param jddm 节点代码
     * @return 节点名称
     */
    String selectJdmcByJddmAndDjlxid(Integer djlxid, Integer jddm);

    /**
     * 根据节点代码查询
     * @param djlxid 单据类型id
     * @param jddm 节点代码
     * @return 节点名称，节点代码
     */
    List<PubObjFlowTempEntity> selectByDjlxidInJddm(Integer djlxid, List<Integer> jddm,String zxlxdm);
} 