package com.gg.grp.project.service;

import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.param.ProjectPanoramaStatisticsQueryParams;
import com.gg.grp.project.param.ProjectQueryParams;
import com.gg.grp.project.vo.ProjectPanoramaStatisticsResultVO;
import com.gg.grp.project.vo.ProjectProgressVO;
import com.github.pagehelper.PageInfo;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 17:26
 * @description:
 * @version: v1.0
 */
public interface ProjectQryService {

    /**
     * 1.查询登录人项目列表
     * @return
     */
    PageInfo<PmsXmxxDTO> queryProjectList(ProjectQueryParams params);

    /**
     * 2.查询项目申报汇总表--列表展示
     * @return
     */
    PageInfo<PmsXmxxDTO> queryProjectSummaryList(ProjectQueryParams params);
    /**
     * 3.查询项目申报汇总表--图表展示
     * @return
     */
    PageInfo<PmsXmxxDTO> queryProjectSummaryListShow(ProjectQueryParams queryParams) throws RuntimeException;

    /**
     * 4.查询部门项目申报
     * @param params
     * @return
     */
    PageInfo<PmsXmxxDTO> queryProjectDeptSummaryList(ProjectQueryParams params);

    /**
     * 5.查询待审核项目列表
     * @return
     */
    PageInfo<PmsXmxxDTO> queryProjectCheckList(ProjectQueryParams params);

    /**
     * 6.查询已审核项目列表
     * @return
     */
    PageInfo<PmsXmxxDTO> queryProjectCheckedList(ProjectQueryParams params);

    /**
     * 7.查询项目审核日志列表
     * @param params
     * @return
     */
    PageInfo<PmsXmxxDTO> queryCheckLogList(ProjectQueryParams params);

    PageInfo<ProjectProgressVO> queryProjectProgress(ProjectQueryParams params);

    /**
     * 查询全景项目统计
     *
     * @param params 查询参数
     * @return 全景统计结果
     */
    ProjectPanoramaStatisticsResultVO queryProjectPanoramaStatistics(ProjectPanoramaStatisticsQueryParams params);

    /**
     * 8.批量审核操作
     * @param
     * @return
     */
//    public Object batchCheckBill(BatchCheckParams data);



}

