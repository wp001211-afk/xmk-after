package com.gg.grp.check.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.check.model.PubObjFlowEntity;

import java.util.List;
import java.util.Set;

/**
 * 对象流程Service接口
 * @author rmx
 */
public interface PubObjFlowEntityService extends IService<PubObjFlowEntity> {

    /**
     * 校验当前审核节点是否包含登录人 查看是否有权限审核
     */
    public boolean whetherHaveAuthorityToReview(String code, String employeeCode, String flowCode,String auditFlag);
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
     * 查询
     * @param flowCode 流程代码
     * @param djlx 单据类型
     * @param djh 单据号
     * @param node 节点代码
     * @return 节点信息
     */
    PubObjFlowEntity selectNowNodeByCon(String flowCode, String djlx, String djh, Integer node);

    /**
     * 查询
     * @param flowCode 流程代码
     * @param djlx 单据类型
     * @param djh 单据号
     * @param node 下一节点代码
     * @return 节点信息
     */
    PubObjFlowEntity selectNextNodeByCon(String flowCode, String djlx, String djh, Integer node);
    /**
     * 查询
     * @param flowCode 流程代码
     * @param djlx 单据类型
     * @param djh 单据号
     * @param nodeName 节点名称
     * @return 节点信息
     */
    PubObjFlowEntity selectByNodeName(String flowCode, String djlx, String djh, String nodeName);
    /**
     * 更新
     * @param model PubObjFlowModel模型
     * @param flowCode 流程代码
     * @param djlx 单据类型
     * @param djh 单据号
     * @param node 节点代码
     */
    void updateByCon(PubObjFlowEntity model, String flowCode, String djlx, String djh, Integer node);

    /**
     * 更新
     * @param model PubObjFlowModel模型
     * @param flowCode 流程代码
     * @param djlx 单据类型
     * @param djh 单据号
     * @param node 节点代码
     */
    void updateNextNodeByCon(PubObjFlowEntity model, String flowCode, String djlx, String djh, Integer node);

    /**
     * 更新
     * @param model PubObjFlowModel模型
     * @param flowCode 流程代码
     * @param djlx 单据类型
     * @param djh 单据号
     * @param nodeName 节点代码
     */
    void updateByNodeName(PubObjFlowEntity model, String flowCode, String djlx, String djh, String nodeName);
    /**
     * 会签节点审核时字段矫正
     * @param flowNode 会签审核节点
     */
    void countersignCorrect(PubObjFlowEntity flowNode);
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
     * @return 删除的记录数
     */
    Integer deleteByCon(String modCode, Integer billType, String mlid);

    /**
     * 查询
     * @param billType 单据类型
     * @param mlid 单据目录
     * @return 审核流Model
     */
    List<PubObjFlowEntity> selectByCon(String billType, String mlid);

    /**
     * 修改节点是否完结, 审核人
     * @param flowCode 流程代码
     * @param djlx 单据类型
     * @param djh 单据号
     * @param node 节点代码
     * @param isAudit 是否完结(修改)
     * @param auditName 审核人(修改)
     */
    void updateIsAuditAndSpecificCheckPerson(String flowCode, String djlx, String djh, Integer node,
                                             String isAudit, String auditName);

    /**
     * 根据单据编号批量查询最后一条的审核记录
     * @param moduleBhS 单据编号
     * @return 最后一条的审核记录
     */
    List<PubObjFlowEntity>  selectBatchByDjh(Set<String> moduleBhS);
}