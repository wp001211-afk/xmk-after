package com.gg.grp.argument.controller;

import com.gg.grp.acceptance.vo.AcceptanceApplyVO;
import com.gg.grp.argument.dto.LzglMlDTO;
import com.gg.grp.argument.mapStruct.LzglMlDVMapStruct;
import com.gg.grp.argument.param.LzglQueryParams;
import com.gg.grp.argument.service.LzglQryService;
import com.gg.grp.argument.vo.LzglMlVO;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.mapStruct.PmsXmxxDVMapStruct;
import com.gg.grp.project.service.PmsXmxxEntityService;
import com.gg.grp.project.vo.PmsXmxxVO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/29 11:08
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/lzgl/qry")
@Tag(name = "论证管理查询接口", description = "论证管理查询接口")
public class LzglQryController {

    @Autowired
    private LzglQryService lzglQryService;
    @Autowired
    private LzglMlDVMapStruct lzglMlDVMapStruct;
    @Autowired
    private PmsXmxxDVMapStruct pmsXmxxDVMapStruct;
    @Autowired
    private PmsXmxxEntityService pmsXmxxEntityService;

    /**
     * 查询个人论证信息列表
     * @param params 查询参数
     * @return 结果
     */
    @RequestMapping(value = "/queryArgumentList",method = {RequestMethod.POST})
    @SuppressWarnings("unchecked")
    public Result<PageInfo<LzglMlVO>> queryArgumentList(@RequestBody LzglQueryParams params){
        PageInfo pageInfo = lzglQryService.queryArgumentList(params);
        List<LzglMlVO> vo = lzglMlDVMapStruct.toVO(pageInfo.getList());
        pageInfo.setList(vo);
        return Result.success(pageInfo);
    }

    /**
     * 查询个人校长办公会申请列表
     * @param params 查询参数
     * @return 结果
     */
    @RequestMapping(value = "/queryPrincipalOfficeMeetingList",method = {RequestMethod.POST})
    public Result<PageInfo<LzglMlVO>> queryPrincipalOfficeMeetingList(@RequestBody LzglQueryParams params){
        PageInfo<LzglMlDTO> pageInfo = lzglQryService.queryPrincipalOfficeMeetingList(params);
        List<LzglMlVO> vo = lzglMlDVMapStruct.toVO(pageInfo.getList());
        PageInfo<LzglMlVO> voPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(pageInfo, voPageInfo);
        voPageInfo.setList(vo);
        return Result.success(voPageInfo);
    }

    /**
     * 查询个人党委办公会申请列表
     * @param params 查询参数
     * @return 结果
     */
    @RequestMapping(value = "/queryPartyCommitteeOfficeMeetingList",method = {RequestMethod.POST})
    public Result<PageInfo<LzglMlVO>> queryPartyCommitteeOfficeMeetingList(@RequestBody LzglQueryParams params){
        PageInfo<LzglMlDTO> pageInfo = lzglQryService.queryPartyCommitteeOfficeMeetingList(params);
        List<LzglMlVO> vo = lzglMlDVMapStruct.toVO(pageInfo.getList());
        PageInfo<LzglMlVO> voPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(pageInfo, voPageInfo);
        voPageInfo.setList(vo);
        return Result.success(voPageInfo);
    }

    /**
     * 查询汇总论证信息列表
     * @param params 搜索参数
     * @return 搜索结果
     */
    @RequestMapping(value = "/queryArgumentSummaryList",method = {RequestMethod.POST})
    @SuppressWarnings("unchecked")
    public Result<PageInfo<LzglMlVO>> queryArgumentSummaryList(@RequestBody LzglQueryParams params){
        PageInfo pageInfo = lzglQryService.queryArgumentSummaryList(params);
        List<LzglMlVO> vo = lzglMlDVMapStruct.toVO(pageInfo.getList());
        pageInfo.setList(vo);
        return Result.success(pageInfo);
    }

    /**
     * 查询会议纪要的论证单
     * @param params 搜索参数
     * @return 搜索结果
     */
    @RequestMapping(value = "/querySupplementedMeetingSummary",method = {RequestMethod.POST})
    @SuppressWarnings("unchecked")
    public Result<PageInfo<LzglMlVO>> querySupplementedMeetingSummary(@RequestBody LzglQueryParams params){
        PageInfo pageInfo = lzglQryService.querySupplementedMeetingSummary(params);
        List<LzglMlVO> vo = lzglMlDVMapStruct.toVO(pageInfo.getList());
        pageInfo.setList(vo);
        return Result.success(pageInfo);
    }
    /**
     * 查询需要补充上会（校办公会/党委会）资料的论证单
     * @param params 搜索参数
     * @return 搜索结果
     */
    @RequestMapping(value = "/queryNeedSchoolOrPartyMeeting",method = {RequestMethod.POST})
    public Result<PageInfo<LzglMlVO>> queryNeedSchoolOrPartyMeeting(@RequestBody LzglQueryParams params){
        PageInfo<LzglMlDTO> pageInfo = lzglQryService.queryNeedSchoolOrPartyMeeting(params);
        List<LzglMlVO> vo = lzglMlDVMapStruct.toVO(pageInfo.getList());
        PageInfo<LzglMlVO> voPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(pageInfo, voPageInfo);
        voPageInfo.setList(vo);
        return Result.success(voPageInfo);
    }
    /**
     * 查询未补充会议纪要的论证单
     * @param params 搜索参数
     * @return 搜索结果
     */
    @RequestMapping(value = "/notSupplementedMeetingSummary",method = {RequestMethod.POST})
    @SuppressWarnings("unchecked")
    public Result<PageInfo<LzglMlVO>> notSupplementedMeetingSummary(@RequestBody LzglQueryParams params){
        PageInfo pageInfo = lzglQryService.notSupplementedMeetingSummary(params);
        List<LzglMlVO> vo = lzglMlDVMapStruct.toVO(pageInfo.getList());
        pageInfo.setList(vo);
        return Result.success(pageInfo);
    }
    /**
     * 查询已经补充会议纪要的论证单
     * @param params 搜索参数 already
     * @return 搜索结果
     */
    @RequestMapping(value = "/alreadySupplementedMeetingSummary",method = {RequestMethod.POST})
    @SuppressWarnings("unchecked")
    public Result<PageInfo<LzglMlVO>> alreadySupplementedMeetingSummary(@RequestBody LzglQueryParams params){
        PageInfo pageInfo = lzglQryService.alreadySupplementedMeetingSummary(params);
        List<LzglMlVO> vo = lzglMlDVMapStruct.toVO(pageInfo.getList());
        pageInfo.setList(vo);
        return Result.success(pageInfo);
    }

    /**
     * 查询归口项目列表
     * @param params 搜索参数 already
     * @return 搜索结果
     */
    @RequestMapping(value = "/queryGuiKouProjectList",method = {RequestMethod.POST})
    public Result<PageInfo<PmsXmxxVO>> queryGuiKouProjectList(@RequestBody LzglQueryParams params){
        PageInfo<PmsXmxxVO> pageInfo = lzglQryService.queryGuiKouProjectList(params);
        return Result.success(pageInfo);
    }

    /**
     * 查询待上校长办公会的项目列表
     * @param dto 查询参数
     * @return 项目列表
     */
    @Operation(summary = "分页查询待上校办公会项目列表")
    @PostMapping("/queryDsxbghList")
    public Result<PageInfo<PmsXmxxVO>> queryDsxbghList(@RequestBody QueryCheckParam dto) {
        PageInfo<PmsXmxxDTO> page = pmsXmxxEntityService.queryDsxbghList(dto);
        PageInfo<PmsXmxxVO> VOPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(page, VOPageInfo);
        VOPageInfo.setList(pmsXmxxDVMapStruct.toVO(page.getList()));
        return Result.success(VOPageInfo);
    }

    /**
     * 分页查询待上党委会项目列表
     * @param dto 查询参数
     * @return 项目列表
     */
    @Operation(summary = "分页查询待上党委会项目列表")
    @PostMapping("/queryDsdwhList")
    public Result<PageInfo<PmsXmxxVO>> queryDsdwhList(@RequestBody QueryCheckParam dto) {
        PageInfo<PmsXmxxDTO> page = pmsXmxxEntityService.queryDdwhList(dto);
        PageInfo<PmsXmxxVO> VOPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(page, VOPageInfo);
        VOPageInfo.setList(pmsXmxxDVMapStruct.toVO(page.getList()));
        return Result.success(VOPageInfo);
    }

}
