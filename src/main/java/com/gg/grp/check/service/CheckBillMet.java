package com.gg.grp.check.service;

import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.vo.CheckBillVO;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/25 20:14
 * @description:
 * @version: v1.0
 */
public interface CheckBillMet {
    /**
     * 查询待审核总数
     * @param param QuerySimpleParam模型
     * @return 总数
     */
    Long findCheckBillTotal(QueryCheckParam param);
    /**
     * 审核未审核简易信息
     * @param param QuerySimpleParam模型
     * @return BillSimpleCustom模型
     */
    List<CheckBillVO> queryCheckBill(QueryCheckParam param);

    /**
     * 查询未审核简易信息
     * @param param QuerySimpleParam模型
     * @param rn 记录序号
     * @param total 当前结果数量
     * @return BillSimpleCustom模型
     */
    List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total);

    /**
     * 查询审核日志总数
     * @param param QuerySimpleParam模型
     * @return 总数
     */
    Long findLogTotal(QueryCheckParam param);

    /**
     * 审核已简易信息
     * @param param QuerySimpleParam模型
     * @return BillSimpleCustom模型
     */
    List<CheckBillVO> queryCheckedBill(QueryCheckParam param);

    /**
     * 查询已简易信息
     * @param param QuerySimpleParam模型
     * @param rn 记录序号
     * @param total 当前结果数量
     * @return BillSimpleCustom模型
     */
    List<CheckBillVO> queryCheckedBill(QueryCheckParam param, Long rn, Long total);

    /**
     * 查询我的申请总数
     * @param param QuerySimpleParam模型
     * @return 总数
     */
    Long findMyApplicationsTotal(QueryCheckParam param);

    /**
     * 获取我的申请
     * @param param QuerySimpleParam模型
     * @return BillSimpleCustom模型
     */
    List<CheckBillVO> queryMyApplications(QueryCheckParam param);

    /**
     * 获取我的申请
     * @param param QuerySimpleParam模型
     * @param rn 记录序号
     * @param total 当前结果数量
     * @return BillSimpleCustom模型
     */
    List<CheckBillVO> queryMyApplications(QueryCheckParam param, Long rn, Long total);

    /**
     * 获取我的待办总数
     * @param param QuerySimpleParam模型
     * @return 总数
     */
    Long findMyPendingTasksTotal (QueryCheckParam param);
    /**
     * 获取我的待办
     * @param param QuerySimpleParam模型
     * @return 总数
     */
    List<CheckBillVO>  queryMyPendingTasks (QueryCheckParam param);

    /**
     * 获取我的待办
     * @param param QuerySimpleParam模型
     * @param rn 记录序号
     * @param total 当前结果数量
     * @return BillSimpleCustom模型
     */
    List<CheckBillVO> queryMyPendingTasks (QueryCheckParam param, Long rn, Long total);

}

