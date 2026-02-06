// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\service\impl\AcceptanceQryServiceImpl.java
package com.gg.grp.argument.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gg.grp.argument.dto.AcceptanceMlDTO;
import com.gg.grp.argument.dto.LzglMlDTO;
import com.gg.grp.argument.mapStruct.AcceptanceMlDVMapStruct;
import com.gg.grp.argument.mapStruct.AcceptanceMlEDMapStruct;
import com.gg.grp.argument.mapper.AcceptanceMlEntityMapper;
import com.gg.grp.argument.model.AcceptanceMlEntity;
import com.gg.grp.argument.model.LzglMlEntity;
import com.gg.grp.argument.param.AcceptanceQueryParams;
import com.gg.grp.argument.param.LzglQueryParams;
import com.gg.grp.argument.service.AcceptanceMlEntityService;
import com.gg.grp.argument.service.AcceptanceQryService;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.model.pojo.PubBmxx;
import com.gg.grp.base.service.BmxxService;
import com.gg.grp.check.mapper.CommonAuditMapper;
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.service.PubObjFlowEntityService;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.project.vo.PmsXmxxVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2025/11/29 11:08
 * @description: 验收论证管理查询服务实现类
 * @version: v1.0
 */
@Service
@RequiredArgsConstructor
public class AcceptanceQryServiceImpl implements AcceptanceQryService, CheckBillMet {
    private final AcceptanceMlEntityService acceptanceMlEntityService;
    private final AcceptanceMlEntityMapper acceptanceMlEntityMapper;
    private final AcceptanceMlEDMapStruct acceptanceMlEDMapStruct;
    private final BmxxService bmxxService;
    //pubObjFlowEntityService
    private final PubObjFlowEntityService pubObjFlowEntityService;
    private final CommonAuditMapper commonAuditMapper;

    @Override
    public PageInfo queryAcceptanceList(AcceptanceQueryParams params) {
        LambdaQueryWrapper<AcceptanceMlEntity> wrapper = buildCommonQueryWrapper(params, true);
        return executeQueryWithPagination(params, wrapper);
    }

    @Override
    public PageInfo queryAcceptanceSummaryList(AcceptanceQueryParams params) {
        LambdaQueryWrapper<AcceptanceMlEntity> wrapper = buildCommonQueryWrapper(params, false);
        return executeQueryWithPagination(params, wrapper);
    }

    @Override
    public PageInfo querySupplementedMeetingSummary(AcceptanceQueryParams params) {
        LambdaQueryWrapper<AcceptanceMlEntity> wrapper = buildCommonQueryWrapper(params, true);
        wrapper.eq(AcceptanceMlEntity::getShzt, BillCheckStatusEnum.AUDIT.getStatus())
                //TODO 先写死节点 目前的审核流程配置是3节点补充会议纪要 以为补充会议纪要的同时会审核一步 所以当前节点是3就是已补充会议纪要的论证单
                .ge(AcceptanceMlEntity::getNextShjd, 3);
        PageInfo<AcceptanceMlDTO> pageInfo = executeQueryWithPagination(params, wrapper);
        pageInfo.getList().forEach(item -> {
            Integer nextShjd = item.getNextShjd();
            PubObjFlowEntity pubObjFlow = pubObjFlowEntityService.selectNowNodeByCon(item.getFlowCode(), String.valueOf(BillnoType.LZD.getCode()), item.getDjbh(), nextShjd);
            item.setNodeName(pubObjFlow.getNodeName());
            if (item.getNextShjd() == 3) {
                item.setBchyjyzt("未补充");
            }
            if (item.getNextShjd() > 3) {
                item.setBchyjyzt("已补充");
            }
        });
        return pageInfo;
    }

    @Override
    public PageInfo notSupplementedMeetingSummary(AcceptanceQueryParams params) {
        LambdaQueryWrapper<AcceptanceMlEntity> wrapper = buildCommonQueryWrapper(params, true);
        wrapper.eq(AcceptanceMlEntity::getShzt, BillCheckStatusEnum.AUDIT.getStatus())
                //TODO 先写死节点 目前的审核流程配置是3节点补充会议纪要 下一节点是3就是未补充会议纪要的论证单
                .eq(AcceptanceMlEntity::getNextShjd, 3);
        return executeQueryWithPagination(params, wrapper);
    }

    @Override
    public PageInfo alreadySupplementedMeetingSummary(AcceptanceQueryParams params) {
        LambdaQueryWrapper<AcceptanceMlEntity> wrapper = buildCommonQueryWrapper(params, true);
        wrapper.eq(AcceptanceMlEntity::getShzt, BillCheckStatusEnum.AUDIT.getStatus())
                //TODO 先写死节点 目前的审核流程配置是3节点补充会议纪要 以为补充会议纪要的同时会审核一步 所以当前节点是3就是已补充会议纪要的论证单
                .eq(AcceptanceMlEntity::getCurrentShjd, 3);
        return executeQueryWithPagination(params, wrapper);
    }

    @Override
    public PageInfo queryGuiKouProjectList(AcceptanceQueryParams params) {
        PageHelper.startPage(params.getPageNum(), params.getPageSize());
        List<PmsXmxxVO> xmxxVOList = acceptanceMlEntityMapper.acceptanceMlEntityMapper(LoginInfo.getCurrCorpCode(),params);
        return new PageInfo<>(xmxxVOList);
    }


    private PageInfo<AcceptanceMlDTO> executeQueryWithPagination(AcceptanceQueryParams param, LambdaQueryWrapper<AcceptanceMlEntity> wrapper) {
        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<AcceptanceMlEntity> list = acceptanceMlEntityService.list(wrapper);
        PageInfo<AcceptanceMlEntity> pageInfo = new PageInfo<>(list);

        PageInfo<AcceptanceMlDTO> result = new PageInfo<>();
        BeanUtils.copyProperties(pageInfo, result);
        result.setList(acceptanceMlEDMapStruct.toDTO(list));

        return result;
    }

    private LambdaQueryWrapper<AcceptanceMlEntity> buildCommonQueryWrapper(AcceptanceQueryParams param, boolean needUserFilter) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        LambdaQueryWrapper<AcceptanceMlEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AcceptanceMlEntity::getGsdm, gsdm)
//               .eq(LzglMlEntity::getKjnd, kjnd)
                .eq(AcceptanceMlEntity::isDel, false);

        if (needUserFilter) {
            String zydm = LoginInfo.getCurEmployeeCode();
            String deptCode = LoginInfo.getCurrDeptCode();
            PubBmxx pubBmxx = bmxxService.getByDeptCode(deptCode);

            if (pubBmxx.getFzrdm() != null && pubBmxx.getFzrdm().equals(zydm)) {
                wrapper.eq(AcceptanceMlEntity::getTbbmdm, deptCode);
            } else {
                wrapper.eq(AcceptanceMlEntity::getTbrdm, zydm);
            }
        }
//
//        if (StringUtils.isNotBlank(param.getKjnd())){
//            wrapper.eq(AcceptanceMlEntity::getKjnd, param.getKjnd());
//        }
        if (param.getStartTime() != null) {
            wrapper.ge(AcceptanceMlEntity::getCreateTime, param.getStartTime());
        }
        if (param.getEndTime() != null) {
            wrapper.le(AcceptanceMlEntity::getCreateTime, param.getEndTime());
        }
//        if (StringUtils.isNotBlank(param.getCondition())) {
//            wrapper.like(AcceptanceMlEntity::getDjbh, param.getCondition());
//        }
//        if (StringUtils.isNotBlank(param.getHybt())) {
//            wrapper.like(AcceptanceMlEntity::getHybt, param.getHybt());
//        }
        wrapper.orderByDesc(AcceptanceMlEntity::getCreateTime);

        return wrapper;
    }

    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return  commonAuditMapper.findCheckBillTotal("JSXMK.YSSL_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param) {
        return queryCheckBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
        return acceptanceMlEntityMapper.queryCheckBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put("label", "会议时间");
                        json1.put("value", item.getHysj() != null ? item.getHysj() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "会议地点");
                        json2.put("value", item.getHydd() != null ? item.getHydd() : "");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "会议标题");
                        json3.put("value", item.getHybt() != null ? item.getHybt() : "");
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.YSLZD.getComment());
                        checkBillVO.setBillTypeId(BillnoType.YSLZD.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return commonAuditMapper.findLogTotal("JSXMK.YSSL_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                LoginInfo.getCurrEmployeeCode());
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param) {
        return queryCheckedBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param, Long rn, Long total) {
        return acceptanceMlEntityMapper.queryCheckedBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put("label", "会议时间");
                        json1.put("value", item.getHysj() != null ? item.getHysj() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "会议地点");
                        json2.put("value", item.getHydd() != null ? item.getHydd() : "");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "会议标题");
                        json3.put("value", item.getHybt() != null ? item.getHybt() : "");
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.YSLZD.getComment());
                        checkBillVO.setBillTypeId(BillnoType.YSLZD.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findMyApplicationsTotal(QueryCheckParam param) {
        return commonAuditMapper.findMyApplicationsTotal("JSXMK.YSSL_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param) {
        return queryMyApplications(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param, Long rn, Long total) {
        return acceptanceMlEntityMapper.queryMyApplications(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                        rn, total, LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName()).stream()
                .map(item -> {
                    if (item != null) {
                        JSONArray jsonArray = new JSONArray();
                        CheckBillVO checkBillVO = new CheckBillVO();
                        BeanUtils.copyProperties(item, checkBillVO);
                        JSONObject json1 = new JSONObject();
                        json1.put("label", "会议时间");
                        json1.put("value", item.getHysj() != null ? item.getHysj() : "");
                        JSONObject json2 = new JSONObject();
                        json2.put("label", "会议地点");
                        json2.put("value", item.getHydd() != null ? item.getHydd() : "");
                        JSONObject json3 = new JSONObject();
                        json3.put("label", "会议标题");
                        json3.put("value", item.getHybt() != null ? item.getHybt() : "");
                        jsonArray.add(json1);
                        jsonArray.add(json2);
                        jsonArray.add(json3);
                        checkBillVO.setZhaiYaoList(jsonArray);
                        checkBillVO.setBillType(BillnoType.YSLZD.getComment());
                        checkBillVO.setBillTypeId(BillnoType.YSLZD.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findMyPendingTasksTotal(QueryCheckParam param) {
        param.setStatus(BillCheckStatusEnum.SAVE.getStatus());
        return findMyApplicationsTotal( param);
    }

    @Override
    public List<CheckBillVO> queryMyPendingTasks(QueryCheckParam param) {
        param.setStatus(BillCheckStatusEnum.SAVE.getStatus());
        return queryMyApplications(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryMyPendingTasks(QueryCheckParam param, Long rn, Long total) {
        param.setStatus(BillCheckStatusEnum.SAVE.getStatus());
        return queryMyApplications(param, rn, total);
    }
}
