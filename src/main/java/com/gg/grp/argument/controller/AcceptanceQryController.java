// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\controller\AcceptanceQryController.java
package com.gg.grp.argument.controller;

import com.gg.grp.argument.mapStruct.AcceptanceMlDVMapStruct;
import com.gg.grp.argument.vo.AcceptanceMlVO;
import com.gg.grp.argument.param.AcceptanceQueryParams;
import com.gg.grp.argument.service.AcceptanceQryService;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.project.vo.PmsXmxxVO;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @createTime: 2025/11/29 11:08
 * @description: 验收论证管理查询接口
 * @version: v1.0
 */
@RestController
@RequestMapping("/acceptance/qry")
@Tag(name = "验收论证管理查询接口", description = "验收论证管理查询接口")
public class AcceptanceQryController {

    @Autowired
    private AcceptanceQryService acceptanceQryService;
    @Autowired
    private AcceptanceMlDVMapStruct acceptanceMlDVMapStruct;

    /**
     * 查询个人验收论证信息列表
     * @param params 查询参数
     * @return 结果
     */
    @RequestMapping(value = "/queryAcceptanceList", method = {RequestMethod.POST})
    @SuppressWarnings("unchecked")
    public Result<PageInfo<AcceptanceMlVO>> queryAcceptanceList(@RequestBody AcceptanceQueryParams params) {
        PageInfo pageInfo = acceptanceQryService.queryAcceptanceList(params);
        List<AcceptanceMlVO> vo = acceptanceMlDVMapStruct.toVO(pageInfo.getList());
        pageInfo.setList(vo);
        return Result.success(pageInfo);
    }

    /**
     * 查询汇总验收论证信息列表
     * @param params 搜索参数
     * @return 搜索结果
     */
    @RequestMapping(value = "/queryAcceptanceSummaryList", method = {RequestMethod.POST})
    @SuppressWarnings("unchecked")
    public Result<PageInfo<AcceptanceMlVO>> queryAcceptanceSummaryList(@RequestBody AcceptanceQueryParams params) {
        PageInfo pageInfo = acceptanceQryService.queryAcceptanceSummaryList(params);
        List<AcceptanceMlVO> vo = acceptanceMlDVMapStruct.toVO(pageInfo.getList());
        pageInfo.setList(vo);
        return Result.success(pageInfo);
    }

    /**
     * 查询会议纪要的验收论证单
     * @param params 搜索参数
     * @return 搜索结果
     */
    @RequestMapping(value = "/querySupplementedMeetingSummary", method = {RequestMethod.POST})
    @SuppressWarnings("unchecked")
    public Result<PageInfo<AcceptanceMlVO>> querySupplementedMeetingSummary(@RequestBody AcceptanceQueryParams params) {
        PageInfo pageInfo = acceptanceQryService.querySupplementedMeetingSummary(params);
        List<AcceptanceMlVO> vo = acceptanceMlDVMapStruct.toVO(pageInfo.getList());
        pageInfo.setList(vo);
        return Result.success(pageInfo);
    }
    
    /**
     * 查询未补充会议纪要的验收论证单
     * @param params 搜索参数
     * @return 搜索结果
     */
    @RequestMapping(value = "/notSupplementedMeetingSummary", method = {RequestMethod.POST})
    @SuppressWarnings("unchecked")
    public Result<PageInfo<AcceptanceMlVO>> notSupplementedMeetingSummary(@RequestBody AcceptanceQueryParams params) {
        PageInfo pageInfo = acceptanceQryService.notSupplementedMeetingSummary(params);
        List<AcceptanceMlVO> vo = acceptanceMlDVMapStruct.toVO(pageInfo.getList());
        pageInfo.setList(vo);
        return Result.success(pageInfo);
    }
    
    /**
     * 查询已经补充会议纪要的验收论证单
     * @param params 搜索参数 already
     * @return 搜索结果
     */
    @RequestMapping(value = "/alreadySupplementedMeetingSummary", method = {RequestMethod.POST})
    @SuppressWarnings("unchecked")
    public Result<PageInfo<AcceptanceMlVO>> alreadySupplementedMeetingSummary(@RequestBody AcceptanceQueryParams params) {
        PageInfo pageInfo = acceptanceQryService.alreadySupplementedMeetingSummary(params);
        List<AcceptanceMlVO> vo = acceptanceMlDVMapStruct.toVO(pageInfo.getList());
        pageInfo.setList(vo);
        return Result.success(pageInfo);
    }

    /**
     * 查询归口项目列表
     * @param params 搜索参数 already
     * @return 搜索结果
     */
    @RequestMapping(value = "/queryGuiKouProjectList", method = {RequestMethod.POST})
    public Result<PageInfo<PmsXmxxVO>> queryGuiKouProjectList(@RequestBody AcceptanceQueryParams params) {
        PageInfo<PmsXmxxVO> pageInfo = acceptanceQryService.queryGuiKouProjectList(params);
        return Result.success(pageInfo);
    }
}
