package com.gg.grp.budget.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.budget.dto.HbgXmmlDTO;
import com.gg.grp.budget.mapStruct.HbgXmmlDVMapStruct;
import com.gg.grp.budget.model.HbgXmmlEntity;
import com.gg.grp.budget.param.BudgetQueryParam;
import com.gg.grp.budget.service.BudgetQryService;
import com.gg.grp.budget.vo.CheckBudgetBillVO;
import com.gg.grp.budget.vo.HbgXmmlVO;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.service.PmsXmxxEntityService;
import com.gg.grp.project.vo.PmsXmxxVO;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileInputStream;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/08 16:17
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/budget/qry")
@Tag(name = "预算申请查询列表管理", description = "预算申请查询接口")
@RequiredArgsConstructor
public class BudgetQryController {

    private final BudgetQryService budgetQryService;
    private final HbgXmmlDVMapStruct mapStruct;
    private final PmsXmxxEntityService pmsXmxxEntityService;

    /**
     * 查询待审核预算申请列表
     * @param  param 查询参数
     * @return 预算申请列表
     */
    @RequestMapping(value = "queryCheckBill",method = {RequestMethod.POST})
    public Result<PageInfo<CheckBudgetBillVO>> queryCheckBill(@RequestBody QueryCheckParam param) {
        return Result.success(budgetQryService.queryCheckBill(param));
    }

    /**
     * 查询已审核预算申请列表
     * @param  param 查询参数
     * @return 预算申请列表
     */
    @RequestMapping(value = "queryCheckedBill",method = {RequestMethod.POST})
    public Result<PageInfo<CheckBudgetBillVO>> queryCheckedBill(@RequestBody QueryCheckParam param) {
        return Result.success(budgetQryService.queryCheckedBill(param));
    }

    /**
     * 查询个人预算申报信息数据
     * @param  param 查询参数
     * @return 预算申请列表
     */
    @RequestMapping(value = "queryBudgetBillList",method = {RequestMethod.POST})
    public Result<PageInfo<HbgXmmlVO>> queryBudgetBillList(@RequestBody BudgetQueryParam param) {
        PageInfo<HbgXmmlDTO> dtoPageInfo = budgetQryService.queryBudgetBillList(param);
        return Result.success(convertToDTOPageInfo(dtoPageInfo));
    }

    /**
     * 预查询算申报信息信息汇总列表
     * @param  param 查询参数
     * @return 预算申请列表
     */
    @RequestMapping(value = "queryBudgetSummaryBillList",method = {RequestMethod.POST})
    public Result<PageInfo<HbgXmmlVO>> queryBudgetSummaryBillList(@RequestBody BudgetQueryParam param) {
        PageInfo<HbgXmmlDTO> dtoPageInfo = budgetQryService.queryBudgetSummaryBillList(param);
        return Result.success(convertToDTOPageInfo(dtoPageInfo));
    }
    /**
     * 查询待申请预算项目列表
     * @param  param 查询参数
     * @return 预算申请列表
     */
    @RequestMapping(value = "queryDsqBudgetProject",method = {RequestMethod.POST})
    public Result<PageInfo<PmsXmxxVO>> queryDsqBudgetProject(@RequestBody QueryCheckParam param) {
        PageInfo<PmsXmxxVO> voPageInfo = pmsXmxxEntityService.queryDsqBudgetProject(param);
        return Result.success(voPageInfo);
    }
    private PageInfo<HbgXmmlVO> convertToDTOPageInfo(PageInfo<HbgXmmlDTO> dtoPageInfo) {
        PageInfo<HbgXmmlVO> pageInfoVO = new PageInfo<>();
        BeanUtils.copyProperties(dtoPageInfo, pageInfoVO);
        List<HbgXmmlVO> voList= mapStruct.toVO(dtoPageInfo.getList());
        pageInfoVO.setList(voList);
        return pageInfoVO;
    }
}
