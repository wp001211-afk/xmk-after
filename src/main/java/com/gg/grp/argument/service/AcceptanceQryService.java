// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\service\AcceptanceQryService.java
package com.gg.grp.argument.service;

import com.gg.grp.argument.param.AcceptanceQueryParams;
import com.github.pagehelper.PageInfo;

/**
 * @author: WangPeng
 * @createTime: 2025/11/29 11:08
 * @description: 验收论证管理查询服务类
 * @version: v1.0
 */
public interface AcceptanceQryService {
    /**
     * 查询个人验收论证信息列表
     * @param params 查询参数
     * @return 结果
     */
    PageInfo queryAcceptanceList(AcceptanceQueryParams params);

    /**
     * 查询汇总验收论证信息列表
     * @param params 搜索参数
     * @return 搜索结果
     */
    PageInfo queryAcceptanceSummaryList(AcceptanceQueryParams params);

    /**
     * 查询会议纪要的验收论证单
     * @param params 搜索参数
     * @return 搜索结果
     */
    PageInfo querySupplementedMeetingSummary(AcceptanceQueryParams params);

    /**
     * 查询未补充会议纪要的验收论证单
     * @param params 搜索参数
     * @return 搜索结果
     */
    PageInfo notSupplementedMeetingSummary(AcceptanceQueryParams params);

    /**
     * 查询已经补充会议纪要的验收论证单
     * @param params 搜索参数
     * @return 搜索结果
     */
    PageInfo alreadySupplementedMeetingSummary(AcceptanceQueryParams params);

    /**
     * 查询归口项目列表
     * @param params 搜索参数
     * @return 搜索结果
     */
    PageInfo queryGuiKouProjectList(AcceptanceQueryParams params);
}
