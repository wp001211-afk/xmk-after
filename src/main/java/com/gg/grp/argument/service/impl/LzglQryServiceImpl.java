package com.gg.grp.argument.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONPObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gg.grp.argument.dto.LzglMlDTO;
import com.gg.grp.argument.mapStruct.LzglMlEDMapStruct;
import com.gg.grp.argument.mapper.LzglMlEntityMapper;
import com.gg.grp.argument.model.LzglMlEntity;
import com.gg.grp.argument.model.LzglXmxxEntity;
import com.gg.grp.argument.param.LzglQueryParams;
import com.gg.grp.argument.service.LzglMlEntityService;
import com.gg.grp.argument.service.LzglQryService;
import com.gg.grp.base.common.consts.AuditStatusConstants;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillCheckStatusEnum;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.model.pojo.PubBmxx;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.BmxxService;
import com.gg.grp.check.mapper.CommonAuditMapper;
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.service.PubObjFlowEntityService;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.model.PmsXmxxEntity;
import com.gg.grp.project.vo.PmsXmxxVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.intellij.lang.annotations.PrintFormat;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2025/11/29 15:05
 * @description:
 * @version: v1.0
 */
@RequiredArgsConstructor
@Service("LzglQryServiceImpl")
public class LzglQryServiceImpl implements LzglQryService,CheckBillMet {

    private final BmxxService bmxxService;
    private final LzglMlEntityService lzglMlEntityService;
    private final  LzglMlEntityMapper baseMapper;
    private final LzglMlEntityMapper lzglMlEntityMapper;
    private final LzglMlEDMapStruct lzglMlEDMapStruct;
    private final PubObjFlowEntityService pubObjFlowEntityService;
    private final CommonAuditMapper commonAuditMapper;

    private LambdaQueryWrapper<LzglMlEntity> buildCommonQueryWrapper(LzglQueryParams param, boolean needUserFilter) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();

        LambdaQueryWrapper<LzglMlEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(LzglMlEntity::getGsdm, gsdm)
//               .eq(LzglMlEntity::getKjnd, kjnd)
               .eq(LzglMlEntity::isDel, false);

        if (needUserFilter) {
            String zydm = LoginInfo.getCurEmployeeCode();
            String deptCode = LoginInfo.getCurrDeptCode();
            PubBmxx pubBmxx = bmxxService.getByDeptCode(deptCode);

            if (pubBmxx.getFzrdm() != null && pubBmxx.getFzrdm().equals(zydm)) {
                wrapper.eq(LzglMlEntity::getTbbmdm, deptCode);
            } else {
                wrapper.eq(LzglMlEntity::getTbrdm, zydm);
            }
        }

        if (StringUtils.isNotBlank(param.getKjnd())){
            wrapper.eq(LzglMlEntity::getKjnd, param.getKjnd());
        }
        if (param.getStartTime() != null) {
            wrapper.ge(LzglMlEntity::getCreateTime, param.getStartTime());
        }
        if (param.getEndTime() != null) {
            wrapper.le(LzglMlEntity::getCreateTime, param.getEndTime());
        }
        if (StringUtils.isNotBlank(param.getCondition())) {
            wrapper.like(LzglMlEntity::getDjbh, param.getCondition());
        }
        if (StringUtils.isNotBlank(param.getHybt())) {
            wrapper.like(LzglMlEntity::getHybt, param.getHybt());
        }
        if (param.getBillnoType()!= null ){
            wrapper.eq(LzglMlEntity::getDjlx, param.getBillnoType().getCode());
        }
        wrapper.orderByDesc(LzglMlEntity::getCreateTime);

        return wrapper;
    }
    private PageInfo<LzglMlDTO> executeQueryWithPagination(LzglQueryParams param, LambdaQueryWrapper<LzglMlEntity> wrapper) {
        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<LzglMlEntity> list = lzglMlEntityService.list(wrapper);
        PageInfo<LzglMlEntity> pageInfo = new PageInfo<>(list);

        PageInfo<LzglMlDTO> result = new PageInfo<>();
        BeanUtils.copyProperties(pageInfo, result);
        result.setList(lzglMlEDMapStruct.toDTO(list));

        return result;
    }
    @Override
    public PageInfo<LzglMlDTO> queryArgumentList(LzglQueryParams param) {
        LambdaQueryWrapper<LzglMlEntity> wrapper = buildCommonQueryWrapper(param, true);
        return executeQueryWithPagination(param, wrapper);
    }

    @Override
    public PageInfo<LzglMlDTO> queryPrincipalOfficeMeetingList(LzglQueryParams param) {
        LambdaQueryWrapper<LzglMlEntity> wrapper = buildCommonQueryWrapper(param, true);
        return executeQueryWithPagination(param, wrapper);
    }

    @Override
    public PageInfo<LzglMlDTO> queryPartyCommitteeOfficeMeetingList(LzglQueryParams param) {
        LambdaQueryWrapper<LzglMlEntity> wrapper = buildCommonQueryWrapper(param, true);
        return executeQueryWithPagination(param, wrapper);
    }

    @Override
    public PageInfo<LzglMlDTO> queryArgumentSummaryList(LzglQueryParams param) {
        LambdaQueryWrapper<LzglMlEntity> wrapper = buildCommonQueryWrapper(param, false);
        return executeQueryWithPagination(param, wrapper);
    }

    @Override
    public PageInfo<LzglMlDTO> notSupplementedMeetingSummary(LzglQueryParams param) {
        LambdaQueryWrapper<LzglMlEntity> wrapper = buildCommonQueryWrapper(param, true);
        wrapper.eq(LzglMlEntity::getShzt, BillCheckStatusEnum.AUDIT.getStatus())
               //TODO 先写死节点 目前的审核流程配置是3节点补充会议纪要 下一节点是3就是未补充会议纪要的论证单
                .eq(LzglMlEntity::getNextShjd, 3);
        return executeQueryWithPagination(param, wrapper);
    }

    @Override
    @SuppressWarnings("unchecked")
    public PageInfo<LzglMlDTO> alreadySupplementedMeetingSummary(LzglQueryParams param) {
        LambdaQueryWrapper<LzglMlEntity> wrapper = buildCommonQueryWrapper(param, true);
        wrapper.eq(LzglMlEntity::getShzt, BillCheckStatusEnum.AUDIT.getStatus())
               //TODO 先写死节点 目前的审核流程配置是3节点补充会议纪要 以为补充会议纪要的同时会审核一步 所以当前节点是3就是已补充会议纪要的论证单
               .eq(LzglMlEntity::getCurrentShjd, 3);
        return executeQueryWithPagination(param, wrapper);
    }

    @Override
    public PageInfo<LzglMlDTO> querySupplementedMeetingSummary(LzglQueryParams param) {
        LambdaQueryWrapper<LzglMlEntity> wrapper = buildCommonQueryWrapper(param, true);
        wrapper.eq(LzglMlEntity::getShzt, BillCheckStatusEnum.AUDIT.getStatus())
                //TODO 先写死节点 目前的审核流程配置是3节点补充会议纪要 以为补充会议纪要的同时会审核一步 所以当前节点是3就是已补充会议纪要的论证单
                .ge(LzglMlEntity::getNextShjd, 3);
        PageInfo<LzglMlDTO> pageInfo = executeQueryWithPagination(param, wrapper);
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
    public PageInfo<LzglMlDTO> queryNeedSchoolOrPartyMeeting(LzglQueryParams param) {
        LambdaQueryWrapper<LzglMlEntity> wrapper = buildCommonQueryWrapper(param, true);
        wrapper.eq(LzglMlEntity::getShzt, BillCheckStatusEnum.AUDIT.getStatus())
                //TODO 先写死节点 目前的审核流程配置是5节点补充上会资料
                // 因为补充会议纪要的同时会审核一步 所以当前节点是5就是已补充会议纪要的论证单
                .ge(LzglMlEntity::getNextShjd, 5);
        PageInfo<LzglMlDTO> pageInfo = executeQueryWithPagination(param, wrapper);
        pageInfo.getList().forEach(item -> {
            Integer nextShjd = item.getNextShjd();
            PubObjFlowEntity pubObjFlow = pubObjFlowEntityService.selectNowNodeByCon(item.getFlowCode(), String.valueOf(BillnoType.LZD.getCode()), item.getDjbh(), nextShjd);
            item.setNodeName(pubObjFlow.getNodeName());
            if (item.getNextShjd() == 5) {
                item.setBchyjyzt("未上传");
            }
            if (item.getNextShjd() > 5) {
                item.setBchyjyzt("已上传");
            }
        });
        return pageInfo;
    }

    @Override
    public PageInfo<PmsXmxxVO> queryGuiKouProjectList(LzglQueryParams param) {
        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<PmsXmxxVO> xmxxVOList = baseMapper.queryGuiKouProjectList(LoginInfo.getCurrCorpCode(),param);
        return new PageInfo<>(xmxxVOList);
    }

//    @Override
//    @SuppressWarnings("unchecked")
//    public PageInfo<LzglMlDTO> queryArgumentList(LzglQueryParams param) {
//        String gsdm = LoginInfo.getCurrCorpCode();
//        String kjnd = LoginInfo.getCurrAccountantYear();
//        String zydm = LoginInfo.getCurEmployeeCode();
//        String deptCode = LoginInfo.getCurrDeptCode();
//        PubBmxx pubBmxx = bmxxService.getByDeptCode(deptCode);
//        LambdaQueryWrapper<LzglMlEntity> wrapper = new LambdaQueryWrapper<>();
//        wrapper.eq(LzglMlEntity::getGsdm, gsdm)
//                .eq(LzglMlEntity::getKjnd, kjnd)
//                .eq(LzglMlEntity::isDel, false);
//        if ( pubBmxx.getFzrdm()!=null && pubBmxx.getFzrdm().equals(zydm)){
//            wrapper.eq(LzglMlEntity::getTbbmdm,deptCode);
//        }else {
//            wrapper.eq(LzglMlEntity::getTbrdm, zydm);
//        }
//        if(param.getStartTime()!= null){
//            wrapper.ge(LzglMlEntity::getCreateTime, param.getStartTime());
//        }
//        if(param.getEndTime()!= null){
//            wrapper.le(LzglMlEntity::getCreateTime, param.getEndTime());
//        }
//        if (StringUtils.isNotBlank(param.getDjbh())){
//            wrapper.like(LzglMlEntity::getDjbh, param.getDjbh());
//        }
//        if (StringUtils.isNotBlank(param.getHybt())){
//            wrapper.like(LzglMlEntity::getHybt, param.getHybt());
//        }
//        PageHelper.startPage(param.getPageNum(), param.getPageSize());
//        List<LzglMlEntity> list = lzglMlEntityService.list(wrapper);
//        PageInfo pageInfo = new PageInfo<>(list);
//        pageInfo.setList(lzglMlEDMapStruct.toDTO(list));
//        return pageInfo;
//    }
//
//    @Override
//    @SuppressWarnings("unchecked")
//    public PageInfo<LzglMlDTO> queryArgumentSummaryList(LzglQueryParams param) {
//        String gsdm = LoginInfo.getCurrCorpCode();
//        String kjnd = LoginInfo.getCurrAccountantYear();
//        LambdaQueryWrapper<LzglMlEntity> wrapper = new LambdaQueryWrapper<>();
//        wrapper.eq(LzglMlEntity::getGsdm, gsdm)
//                .eq(LzglMlEntity::getKjnd, kjnd)
//                .eq(LzglMlEntity::isDel, false);
//        if(param.getStartTime()!= null){
//            wrapper.ge(LzglMlEntity::getCreateTime, param.getStartTime());
//        }
//        if(param.getEndTime()!= null){
//            wrapper.le(LzglMlEntity::getCreateTime, param.getEndTime());
//        }
//        if (StringUtils.isNotBlank(param.getDjbh())){
//            wrapper.like(LzglMlEntity::getDjbh, param.getDjbh());
//        }
//        if (StringUtils.isNotBlank(param.getHybt())){
//            wrapper.like(LzglMlEntity::getHybt, param.getHybt());
//        }
//        PageHelper.startPage(param.getPageNum(), param.getPageSize());
//        List<LzglMlEntity> list = lzglMlEntityService.list(wrapper);
//        PageInfo pageInfo = new PageInfo<>(list);
//        pageInfo.setList(lzglMlEDMapStruct.toDTO(list));
//        return pageInfo;
//    }
//
//    @Override
//    @SuppressWarnings("unchecked")
//    public PageInfo<LzglMlDTO> notSupplementedMeetingSummary(LzglQueryParams param) {
//        String gsdm = LoginInfo.getCurrCorpCode();
//        String kjnd = LoginInfo.getCurrAccountantYear();
//        String zydm = LoginInfo.getCurEmployeeCode();
//        String deptCode = LoginInfo.getCurrDeptCode();
//        PubBmxx pubBmxx = bmxxService.getByDeptCode(deptCode);
//        LambdaQueryWrapper<LzglMlEntity> wrapper = new LambdaQueryWrapper<>();
//        wrapper.eq(LzglMlEntity::getGsdm, gsdm)
//                .eq(LzglMlEntity::getKjnd, kjnd)
//                .eq(LzglMlEntity::isDel, false)
//                .eq(LzglMlEntity::getShzt,BillCheckStatusEnum.AUDIT.getStatus())
//                //TODO 先写死节点 目前的审核流程配置是3节点补充会议纪要 下一节点是3就是未补充会议纪要的论证单
//                .eq(LzglMlEntity::getCurrentShjd,3);
//        if ( pubBmxx.getFzrdm()!=null && pubBmxx.getFzrdm().equals(zydm)){
//            wrapper.eq(LzglMlEntity::getTbbmdm,deptCode);
//        }else {
//            wrapper.eq(LzglMlEntity::getTbrdm, zydm);
//        }
//        if(param.getStartTime()!= null){
//            wrapper.ge(LzglMlEntity::getCreateTime, param.getStartTime());
//        }
//        if(param.getEndTime()!= null){
//            wrapper.le(LzglMlEntity::getCreateTime, param.getEndTime());
//        }
//        if (StringUtils.isNotBlank(param.getDjbh())){
//            wrapper.like(LzglMlEntity::getDjbh, param.getDjbh());
//        }
//        if (StringUtils.isNotBlank(param.getHybt())){
//            wrapper.like(LzglMlEntity::getHybt, param.getHybt());
//        }
//        PageHelper.startPage(param.getPageNum(), param.getPageSize());
//        List<LzglMlEntity> list = lzglMlEntityService.list(wrapper);
//        PageInfo pageInfo = new PageInfo<>(list);
//        pageInfo.setList(lzglMlEDMapStruct.toDTO(list));
//        return pageInfo;
//    }
//
//    @Override
//    @SuppressWarnings("unchecked")
//    public PageInfo<LzglMlDTO> alreadySupplementedMeetingSummary(LzglQueryParams param) {
//        String gsdm = LoginInfo.getCurrCorpCode();
//        String kjnd = LoginInfo.getCurrAccountantYear();
//        String zydm = LoginInfo.getCurEmployeeCode();
//        String deptCode = LoginInfo.getCurrDeptCode();
//        PubBmxx pubBmxx = bmxxService.getByDeptCode(deptCode);
//        LambdaQueryWrapper<LzglMlEntity> wrapper = new LambdaQueryWrapper<>();
//        wrapper.eq(LzglMlEntity::getGsdm, gsdm)
//                .eq(LzglMlEntity::getKjnd, kjnd)
//                .eq(LzglMlEntity::isDel, false)
//                .eq(LzglMlEntity::getShzt,BillCheckStatusEnum.AUDIT.getStatus())
//                //TODO 先写死节点 目前的审核流程配置是3节点补充会议纪要 以为补充会议纪要的同时会审核一步 所以当前节点是3就是已补充会议纪要的论证单
//                .eq(LzglMlEntity::getCurrentShjd,3);
//        if ( pubBmxx.getFzrdm()!=null && pubBmxx.getFzrdm().equals(zydm)){
//            wrapper.eq(LzglMlEntity::getTbbmdm,deptCode);
//        }else {
//            wrapper.eq(LzglMlEntity::getTbrdm, zydm);
//        }
//        if(param.getStartTime()!= null){
//            wrapper.ge(LzglMlEntity::getCreateTime, param.getStartTime());
//        }
//        if(param.getEndTime()!= null){
//            wrapper.le(LzglMlEntity::getCreateTime, param.getEndTime());
//        }
//        if (StringUtils.isNotBlank(param.getDjbh())){
//            wrapper.like(LzglMlEntity::getDjbh, param.getDjbh());
//        }
//        if (StringUtils.isNotBlank(param.getHybt())){
//            wrapper.like(LzglMlEntity::getHybt, param.getHybt());
//        }
//        PageHelper.startPage(param.getPageNum(), param.getPageSize());
//        List<LzglMlEntity> list = lzglMlEntityService.list(wrapper);
//        PageInfo pageInfo = new PageInfo<>(list);
//        pageInfo.setList(lzglMlEDMapStruct.toDTO(list));
//        return pageInfo;
//    }


    @Override
    public Long findCheckBillTotal(QueryCheckParam param) {
        return baseMapper.findCheckBillTotal(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param) {
        return queryCheckBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckBill(QueryCheckParam param, Long rn, Long total) {
        return lzglMlEntityMapper.queryCheckBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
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
                        BillnoType billnoType = BillnoType.findByCode(param.getDjlx());
                        checkBillVO.setBillType(billnoType.getComment());
                        checkBillVO.setBillTypeId(billnoType.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }

    @Override
    public Long findLogTotal(QueryCheckParam param) {
        return baseMapper.findLogTotal(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
                LoginInfo.getCurrEmployeeCode());
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param) {
        return queryCheckedBill(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryCheckedBill(QueryCheckParam param, Long rn, Long total) {
        return lzglMlEntityMapper.queryCheckedBill(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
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
                        BillnoType billnoType = BillnoType.findByCode(param.getDjlx());
                        checkBillVO.setBillType(billnoType.getComment());
                        checkBillVO.setBillTypeId(billnoType.getBillType());
                        return checkBillVO;
                    }
                    return null;
                }).collect(Collectors.toList());
    }


    @Override
    public Long findMyApplicationsTotal(QueryCheckParam param) {
        return commonAuditMapper.findMyApplicationsTotal("JSXMK.LZGL_ML",LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(),
                param,LoginInfo.getCurrEmployeeCode(),LoginInfo.getCurrEmployeeName());
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param) {
        return queryMyApplications(param, 0L, 0L);
    }

    @Override
    public List<CheckBillVO> queryMyApplications(QueryCheckParam param, Long rn, Long total) {
        return lzglMlEntityMapper.queryMyApplications(LoginInfo.getCurrCorpCode(), LoginInfo.getCurrAccountantYear(), param,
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
                        BillnoType billnoType = BillnoType.findByCode(param.getDjlx());
                        checkBillVO.setBillType(billnoType.getComment());
                        checkBillVO.setBillTypeId(billnoType.getBillType());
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
