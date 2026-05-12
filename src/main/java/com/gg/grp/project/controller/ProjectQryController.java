package com.gg.grp.project.controller;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.convert.LocalDateTimeConverter;
import com.gg.grp.base.model.pojo.PubBmxx;
import com.gg.grp.base.service.BmxxService;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.mapStruct.PmsXmxxDVMapStruct;
import com.gg.grp.project.param.ProjectPanoramaStatisticsQueryParams;
import com.gg.grp.project.param.ProjectQueryParams;
import com.gg.grp.project.service.ProjectQryService;
import com.gg.grp.project.vo.ProjectPanoramaStatisticsResultVO;
import com.gg.grp.project.vo.ProjectProgressVO;
import com.gg.grp.project.vo.PmsXmxxVO;
import com.gg.grp.system.annotation.Log;
import com.gg.grp.system.enums.BusinessType;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;
import java.util.Objects;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 17:25
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/project/qry")
@Tag(name = "项目申报查询", description = "项目申报查询接口")
@RequiredArgsConstructor
public class ProjectQryController {
    private  final ProjectQryService service;
    private final PmsXmxxDVMapStruct mapStruct;
    private final BmxxService bmxxService;

    /**
     * 1.查询项目列表
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "queryProjectList",method = RequestMethod.POST)
    public Result<PageInfo<PmsXmxxVO>> queryProjectList(@RequestBody ProjectQueryParams params){
        String employeeCode = LoginInfo.getCurrEmployeeCode();
        String deptCode = LoginInfo.getCurrDeptCode();
        PubBmxx pubBmxx = bmxxService.getByDeptCode(deptCode);
        PageInfo<PmsXmxxDTO> xmxxDTOPageInfo;
        if (pubBmxx != null && Objects.equals(employeeCode, pubBmxx.getFzrdm())){
             xmxxDTOPageInfo = service.queryProjectDeptSummaryList(params);
        }else {
             xmxxDTOPageInfo = service.queryProjectList(params);
        }
        PageInfo<PmsXmxxVO> voPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(xmxxDTOPageInfo, voPageInfo);
        voPageInfo.setList(mapStruct.toVO(xmxxDTOPageInfo.getList()));
        return Result.success(voPageInfo);
    }

    /**
     * 2.查询项目申报汇总表--列表展示
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "queryProjectSummaryList",method = RequestMethod.POST)
    @SuppressWarnings("unchecked")
    public Result<PageInfo<PmsXmxxVO>> queryProjectSummaryList(@RequestBody ProjectQueryParams params){
        PageInfo pageInfo = service.queryProjectSummaryList(params);
        pageInfo.setList(mapStruct.toVO(pageInfo.getList()));
        return Result.success(pageInfo);
    }

    /**
     * 3.查询项目申报汇总表--图表展示
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "queryProjectSummaryListShow",method = RequestMethod.POST)
    @SuppressWarnings("unchecked")
    public Result<PageInfo<PmsXmxxVO>> queryProjectSummaryListShow(@RequestBody ProjectQueryParams params){
        PageInfo pageInfo = service.queryProjectSummaryListShow(params);
        pageInfo.setList(mapStruct.toVO(pageInfo.getList()));
        return Result.success(pageInfo);
    }

    /**
     * 4.查询部门项目申报
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "queryProjectDeptSummaryList",method = RequestMethod.POST)
    @SuppressWarnings("unchecked")
    public Result<PageInfo<PmsXmxxVO>> queryProjectDeptSummaryList(@RequestBody ProjectQueryParams params){
        PageInfo pageInfo = service.queryProjectDeptSummaryList(params);
        pageInfo.setList(mapStruct.toVO(pageInfo.getList()));
        return Result.success(pageInfo);
    }

    /**
     * 5.查询待审核项目列表
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "queryProjectCheckList",method = RequestMethod.POST)
    @SuppressWarnings("unchecked")
    public Result<PageInfo<PmsXmxxVO>> queryProjectCheckList(@RequestBody ProjectQueryParams params){
        PageInfo pageInfo = service.queryProjectCheckList(params);
        pageInfo.setList(mapStruct.toVO(pageInfo.getList()));
        return Result.success(pageInfo);
    }

    /**
     * 6.查询已审核项目列表
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "queryProjectCheckedList",method = RequestMethod.POST)
    @SuppressWarnings("unchecked")
    public Result<PageInfo<PmsXmxxVO>> queryProjectCheckedList(@RequestBody ProjectQueryParams params){
        PageInfo pageInfo = service.queryProjectCheckedList(params);
        pageInfo.setList(mapStruct.toVO(pageInfo.getList()));
        return Result.success(pageInfo);
    }

    /**
     * 7.查询项目审核日志列表
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "queryCheckLogList",method = RequestMethod.POST)
    @SuppressWarnings("unchecked")
    public Result<PageInfo<PmsXmxxVO>> queryCheckLogList(@RequestBody ProjectQueryParams params){
        PageInfo pageInfo = service.queryCheckLogList(params);
        pageInfo.setList(mapStruct.toVO(pageInfo.getList()));
        return Result.success(pageInfo);
    }

    /**
     * 查询项目进度明细列表
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "queryProjectProgress",method = RequestMethod.POST)
    public Result<PageInfo<ProjectProgressVO>> queryProjectProgress(@RequestBody ProjectQueryParams params){
        PageInfo<ProjectProgressVO> pageInfo = service.queryProjectProgress(params);
        return Result.success(pageInfo);
    }

    /**
     * 查询全景项目统计
     *
     * @param params 查询参数
     * @return 全景统计结果
     */
    @ResponseBody
    @RequestMapping(value = "queryProjectPanoramaStatistics", method = RequestMethod.POST)
    public Result<ProjectPanoramaStatisticsResultVO> queryProjectPanoramaStatistics(@RequestBody ProjectPanoramaStatisticsQueryParams params) {
        return Result.success(service.queryProjectPanoramaStatistics(params));
    }

    /***
     * 导出Excel
     * @param params
     * @param response
     */
    @PostMapping("/exportExcel")
    @ResponseBody
    @Log(title = "导出项目进度明细", businessType = BusinessType.EXPORT)
    public void download(@RequestBody ProjectQueryParams params, HttpServletResponse response) throws IOException {
        try {
            PageInfo<ProjectProgressVO> pageInfo = service.queryProjectProgress(params);
            List<ProjectProgressVO> list = pageInfo.getList();

            // 设置响应头
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            
            // 防止中文乱码
            String fileName = URLEncoder.encode("项目进度明细", "UTF-8").replaceAll("\\+", "%20");
            response.addHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

            EasyExcel.write(response.getOutputStream(), ProjectProgressVO.class)
                    .registerConverter(new LocalDateTimeConverter()) // 注册LocalDateTime转换器
                    .sheet("项目进度明细")
                    .doWrite(list);
        } catch (Exception e) {
            // 重置response
            response.reset();
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            throw new GlobalException("导出失败!" + e.getMessage());
        }
    }
}
