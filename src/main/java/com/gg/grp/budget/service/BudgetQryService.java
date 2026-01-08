package com.gg.grp.budget.service;

import com.gg.grp.budget.dto.HbgXmmlDTO;
import com.gg.grp.budget.param.BudgetQueryParam;
import com.gg.grp.budget.vo.CheckBudgetBillVO;
import com.gg.grp.check.param.QueryCheckParam;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/08 14:45
 * @description:
 * @version: v1.0
 */
public interface BudgetQryService {


    /**
     * 查询待审核预算申报信息数据列表
     * @param param 查询参数
     * @return 预算申报信息
     */
    PageInfo<CheckBudgetBillVO> queryCheckBill (QueryCheckParam param);

    /**
     * 查询已审核预算申报信息数据列表
     * @param param 查询参数
     * @return 预算申报信息
     */
    PageInfo<CheckBudgetBillVO> queryCheckedBill (QueryCheckParam param);

    /**
     * 查询个人预算申报信息数据
     * @param param 预算查询参数
     * @return 预算申报信息
     */
    PageInfo<HbgXmmlDTO> queryBudgetBillList (BudgetQueryParam param);

    /**
     * 预查询算申报信息信息汇总列表
     * @param param 项目编号
     * @return 预算申报信息
     */
    PageInfo<HbgXmmlDTO> queryBudgetSummaryBillList (BudgetQueryParam param);
}

