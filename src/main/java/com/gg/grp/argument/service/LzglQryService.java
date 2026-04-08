package com.gg.grp.argument.service;

import com.gg.grp.argument.dto.LzglMlDTO;
import com.gg.grp.argument.param.LzglQueryParams;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.vo.PmsXmxxVO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageInfo;

/**
 * @author: WangPeng
 * @createTime: 2025/11/29 11:27
 * @description:
 * @version: v1.0
 */
public interface LzglQryService {


    /**
     * 搜索个人专家论证信息列表
     * @param params 搜索参数
     * @return 搜索结果
     */
    PageInfo<LzglMlDTO> queryArgumentList(LzglQueryParams params);

    /**
     * 搜索个人校长办公会申请列表
     * @param params 搜索参数Principal Office Meeting
     * @return 搜索结果
     */
    PageInfo<LzglMlDTO> queryPrincipalOfficeMeetingList(LzglQueryParams params);

    /**
     * 搜素个人党委办公会申请列表  Party Committee Office Meeting
     * @param params 搜索参数
     * @return 搜索结果
     */
    PageInfo<LzglMlDTO> queryPartyCommitteeOfficeMeetingList(LzglQueryParams params);

    /**
     * 搜索汇总论证信息列表
     * @param params 搜索参数333
     * @return 搜索结果
     */
    PageInfo<LzglMlDTO> queryArgumentSummaryList(LzglQueryParams params);

    /**
     * 搜索未补充会议纪要的论证单
     * @param params 搜索参数
     * @return 搜索结果
     */
    PageInfo<LzglMlDTO> notSupplementedMeetingSummary(LzglQueryParams params);

    /**
     * 查询已经补充会议纪要的论证单
     * @param params 搜索参数
     * @return 搜索结果
     */
    PageInfo<LzglMlDTO> alreadySupplementedMeetingSummary(LzglQueryParams params);

    /**
     * 查询补充会议纪要的论证单
     * @param params 搜索参数
     * @return 搜索结果
     */
    PageInfo<LzglMlDTO> querySupplementedMeetingSummary(LzglQueryParams params);

    /**
     * 查询归口项目列表
     * @param params 搜索参数
     *
     */
    PageInfo<PmsXmxxVO> queryGuiKouProjectList(LzglQueryParams params);

    /**
     * 查询需要补充上会（校办公会/党委会）资料的论证单
     * @param params 搜索参数
     * @return 搜索结果
     */
    PageInfo<LzglMlDTO> queryNeedSchoolOrPartyMeeting(LzglQueryParams params);
}

