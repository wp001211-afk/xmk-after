package com.gg.grp.check.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.check.model.PubObjFlowEntity;

import java.util.List;

/**
 * 对象流程Service接口
 * @author rmx
 */
public interface PubObjFlowEntityService extends IService<PubObjFlowEntity> {

    /**
     * 根据单据号查询对象流程
     * @param billno 单据号
     * @return 对象流程列表
     */
    List<PubObjFlowEntity> selectByBillno(String billno);

    /**
     * 查询当前审核节点
     * @param modCode 模块代码
     * @param djlx 单据类型
     * @param djh 单据号
     * @return 当前审核节点
     */
    PubObjFlowEntity selectNowNodeByDjh(String modCode, String djlx, String djh);
    
    /**
     * 根据单据号删除对象流程
     * @param billno 单据号
     * @return 删除的记录数
     */
    int deleteByBillno(String billno);
    
    /**
     * 插入对象流程记录
     * @param pubObjFlow 对象流程
     * @return 插入的记录数
     */
    int insert(PubObjFlowEntity pubObjFlow);

    /**
     * 删除
     * @param modCode 模型代码
     * @param billType 单据类型代码
     * @param mlid 目录id
     * @return
     */
    Integer deleteByCon(String modCode, Integer billType, String mlid);
} 