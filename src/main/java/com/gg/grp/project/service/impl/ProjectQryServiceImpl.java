package com.gg.grp.project.service.impl;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.tool.StringTool;
import com.gg.grp.check.model.PubWorkFlowEntity;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillFactory;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.service.PubWorkFlowEntityService;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.mapStruct.PmsXmxxEDMapStruct;
import com.gg.grp.project.mapper.PmsXmxxEntityMapper;
import com.gg.grp.project.model.PmsXmxxEntity;
import com.gg.grp.project.param.ProjectQueryParams;
import com.gg.grp.project.service.ProjectQryService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 17:26
 * @description:
 * @version: v1.0
 */
@Transactional
@Service
public class ProjectQryServiceImpl implements ProjectQryService, CheckBillMet {

    @Autowired
    private PmsXmxxEntityMapper pmsXmxxMapper;
    @Autowired
    private PmsXmxxEDMapStruct pmsXmxxMapStruct;
    @Autowired
    private PubWorkFlowEntityService pubworkflowEntityService;

    private void buildCommonQueryParams(Map<String, Object> params, ProjectQueryParams queryParams) {
        // 通用参数处理逻辑
        if (queryParams.getStartTime() != null && queryParams.getEndTime() != null) {
            params.put("startTime", queryParams.getStartTime());
            params.put("endTime", queryParams.getEndTime());
        }
        // 项目编号
        if(StringUtils.isNotEmpty(queryParams.getXmbh())){
            params.put("xmbh", queryParams.getXmbh());
        }
        //申报部门
        if(StringUtils.isNotEmpty(queryParams.getSbbm())){
            params.put("sbbm", queryParams.getSbbm());
        }
        //项目名称
        if(StringUtils.isNotEmpty(queryParams.getXmmc())){
            params.put("xmmc", StringTool.getFHString(queryParams.getXmmc()));
        }
        //项目负责人
        if(StringUtils.isNotEmpty(queryParams.getXmfzr())){
            params.put("xmfzr",StringTool.getFHString(queryParams.getXmfzr()));
        }
        //审核状态
        if(StringUtils.isNotEmpty(queryParams.getZt())){
            params.put("shzt",queryParams.getZt());
        }
        //专项名称
        if(StringUtils.isNotEmpty(queryParams.getZxmc())){
            params.put("zxmc",queryParams.getZxmc());
        }
        //专项类型
        if(StringUtils.isNotEmpty(queryParams.getZxlx())){
            params.put("zxlx",queryParams.getZxlx());
        }
        //项目性质
        if(StringUtils.isNotEmpty(queryParams.getXmxz())){
            params.put("xmxz",queryParams.getXmxz());
        }
        //年度
        if(StringUtils.isNotEmpty(queryParams.getKjnd())){
            params.put("sbnd",queryParams.getKjnd());
        }
        //流程状态
        if(StringUtils.isNotEmpty(queryParams.getLczt())){
            params.put("lczt",queryParams.getLczt());
        }
    }
    private PageInfo<PmsXmxxDTO> executePagedQuery(Map<String, Object> params, ProjectQueryParams queryParams) {
        PageHelper.startPage(queryParams.getPageNum(), queryParams.getPageSize());
        List<PmsXmxxEntity> entities = pmsXmxxMapper.queryProjectList(params);
        PageInfo pageInfo = new PageInfo<>(entities);
        pageInfo.setList(pmsXmxxMapStruct.toDTO(entities));
        return pageInfo;
    }
    @Override
    public PageInfo<PmsXmxxDTO> queryProjectList(ProjectQueryParams queryParams) {
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", LoginInfo.getCurrCorpCode());
        params.put("sbrdm", LoginInfo.getCurrEmployeeCode());
        buildCommonQueryParams(params, queryParams);
        return executePagedQuery(params, queryParams);
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryProjectSummaryList(ProjectQueryParams queryParams) {
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", LoginInfo.getCurrCorpCode());
        buildCommonQueryParams(params, queryParams);
        return executePagedQuery(params, queryParams);
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryProjectSummaryListShow(ProjectQueryParams queryParams) throws RuntimeException {
        return null;
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryProjectDeptSummaryList(ProjectQueryParams queryParams) {
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", LoginInfo.getCurrCorpCode());
        params.put("sbbm",LoginInfo.getCurrDeptCode());
        buildCommonQueryParams(params, queryParams);
        return executePagedQuery(params, queryParams);
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryProjectCheckList(ProjectQueryParams queryParams) {
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", LoginInfo.getCurrCorpCode());
        params.put("proposer", LoginInfo.getCurrEmployeeCode());
        params.put("zyxm", LoginInfo.getCurrEmployeeName());
        buildCommonQueryParams(params, queryParams);
        PageHelper.startPage(queryParams.getPageNum(), queryParams.getPageSize());
        List<PmsXmxxEntity> entities = pmsXmxxMapper.queryProjectCheckList(params);
        PageInfo pageInfo = new PageInfo<>(entities);
        pageInfo.setList(pmsXmxxMapStruct.toDTO(entities));
        return pageInfo;
    }
    @Override
    public PageInfo<PmsXmxxDTO> queryProjectCheckedList(ProjectQueryParams queryParams) {
        PubWorkFlowEntity pubworkflow = pubworkflowEntityService.findByCon(BillnoType.PMS.getModCode(), BillnoType.PMS.getCode());
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", LoginInfo.getCurrCorpCode());
        params.put("kjnd", LoginInfo.getCurrAccountantYear());
        params.put("auditorId", LoginInfo.getCurrEmployeeCode());
        params.put("flowCode", pubworkflow.getFlowCode());
        params.put("modeName", "PMS");
        buildCommonQueryParams(params, queryParams);
        PageHelper.startPage(queryParams.getPageNum(), queryParams.getPageSize());
        List<PmsXmxxEntity> entities = pmsXmxxMapper.queryProjectCheckedList(params);
        PageInfo pageInfo = new PageInfo<>(entities);
        pageInfo.setList(pmsXmxxMapStruct.toDTO(entities));
        return pageInfo;
    }

    @Override
    public PageInfo<PmsXmxxDTO> queryCheckLogList(ProjectQueryParams queryParams) {
        PubWorkFlowEntity pubworkflow = pubworkflowEntityService.findByCon(BillnoType.PMS.getModCode(), BillnoType.PMS.getCode());
        Map<String, Object> params = new HashMap<>();
        params.put("gsdm", LoginInfo.getCurrCorpCode());
        params.put("flowCode", pubworkflow.getFlowCode());
        params.put("modeName", "PMS");
        buildCommonQueryParams(params, queryParams);
        PageHelper.startPage(queryParams.getPageNum(), queryParams.getPageSize());
        List<PmsXmxxEntity> entities = pmsXmxxMapper.queryCheckLogList(params);
        PageInfo pageInfo = new PageInfo<>(entities);
        pageInfo.setList(pmsXmxxMapStruct.toDTO(entities));
        return pageInfo;

    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param) {
        return queryCheckBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
        List<CheckBillVO> list = pmsXmxxMapper.queryCheckBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(), LoginInfo.getCurrEmployeeName()).stream()
                .peek(item -> item.setBillType(BillnoType.PMS.getModCode())).collect(Collectors.toList());
        return pmsXmxxMapper.queryCheckBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .peek(item -> item.setBillType(BillnoType.PMS.getModCode())).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return 0L;
    }
}
