package com.gg.grp.budget.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gg.grp.argument.model.LzglMlEntity;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.budget.dto.HbgXmmlDTO;
import com.gg.grp.budget.mapStruct.HbgXmmlDVMapStruct;
import com.gg.grp.budget.mapStruct.HbgXmmlEDMapStruct;
import com.gg.grp.budget.mapper.HbgXmmlEntityMapper;
import com.gg.grp.budget.model.HbgXmmlEntity;
import com.gg.grp.budget.param.BudgetQueryParam;
import com.gg.grp.budget.service.BudgetQryService;
import com.gg.grp.budget.vo.CheckBudgetBillVO;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.vo.CheckBillVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springdoc.core.customizers.GlobalOpenApiCustomizer;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2026/01/08 14:45
 * @description:
 * @version: v1.0
 */
@Service
@RequiredArgsConstructor
public class budgetQryServiceImpl implements BudgetQryService{

    private final HbgXmmlEntityMapper baseMapper;
    private final HbgXmmlEDMapStruct mapStruct;
    private final GlobalOpenApiCustomizer orderGlobalOpenApiCustomizer;

    @Override
    public PageInfo<CheckBudgetBillVO> queryCheckBill(QueryCheckParam param) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String zydm = LoginInfo.getCurEmployeeCode();
        String zymc = LoginInfo.getCurrEmployeeName();
        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<CheckBudgetBillVO> checkBudgetBillVOS = baseMapper.queryCheckBill(gsdm, kjnd, param, zydm, zymc)
                .stream().map(item -> {
                    if (item != null) {
                        item.setBillType(BillnoType.GBS.getComment());
                        item.setBillTypeId(BillnoType.GBS.getBillType());
                        return item;
                    }
                    return null;
                }).collect(Collectors.toList());
        return new PageInfo<>(checkBudgetBillVOS);
    }

    @Override
    public PageInfo<CheckBudgetBillVO> queryCheckedBill(QueryCheckParam param) {
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String zydm = LoginInfo.getCurEmployeeCode();
        String zymc = LoginInfo.getCurrEmployeeName();
        PageHelper.startPage(param.getPageNum(), param.getPageSize());
        List<CheckBudgetBillVO> checkBudgetBillVOS = baseMapper.queryCheckedBill(gsdm, kjnd, param, zydm, zymc)
                .stream().map(item -> {
                    if (item != null) {
                        item.setBillType(BillnoType.GBS.getComment());
                        item.setBillTypeId(BillnoType.GBS.getBillType());
                        return item;
                    }
                    return null;
                }).collect(Collectors.toList());
        return new PageInfo<>(checkBudgetBillVOS);
    }
    @Override
    public PageInfo<HbgXmmlDTO> queryBudgetBillList(BudgetQueryParam param) {
        String gsdm = LoginInfo.getCurrCorpCode();
        PageHelper.startPage(param.getPageNum(), param.getPageSize());

        LambdaQueryWrapper<HbgXmmlEntity> wrapper = buildCommonQueryWrapper(param, gsdm, true);
        List<HbgXmmlEntity> list = baseMapper.selectList(wrapper);

        return convertToDTOPageInfo(list);
    }

    @Override
    public PageInfo<HbgXmmlDTO> queryBudgetSummaryBillList(BudgetQueryParam param) {
        String gsdm = LoginInfo.getCurrCorpCode();
        PageHelper.startPage(param.getPageNum(), param.getPageSize());

        LambdaQueryWrapper<HbgXmmlEntity> wrapper = buildCommonQueryWrapper(param, gsdm, false);
        List<HbgXmmlEntity> list = baseMapper.selectList(wrapper);

        return convertToDTOPageInfo(list);
    }

    private LambdaQueryWrapper<HbgXmmlEntity> buildCommonQueryWrapper(BudgetQueryParam param, String gsdm, boolean includeCreator) {
        LambdaQueryWrapper<HbgXmmlEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(HbgXmmlEntity::getGsdm, gsdm)
               .eq(HbgXmmlEntity::getDel, false);

        if (includeCreator) {
            wrapper.eq(HbgXmmlEntity::getCreatePeopleId, LoginInfo.getCurEmployeeCode());
        }

        // 添加时间范围条件
        if (param.getStartTime() != null) {
            wrapper.ge(HbgXmmlEntity::getCreateTime, param.getStartTime());
        }
        if (param.getEndTime() != null) {
            wrapper.le(HbgXmmlEntity::getCreateTime, param.getEndTime());
        }

        // 添加通用搜索条件
        if (StringUtils.isNotBlank(param.getCondition())) {
            wrapper.like(HbgXmmlEntity::getXmmc, param.getCondition())
                   .or()
                   .like(HbgXmmlEntity::getXmbh, param.getCondition());
        }

        // 添加会计年度条件
        if (StringUtils.isNotBlank(param.getKjnd())) {
            wrapper.eq(HbgXmmlEntity::getKjnd, param.getKjnd());
        }

        // 添加部门条件（去重）
        if (StringUtils.isNotBlank(param.getDept())) {
            wrapper.and(deptWrapper -> deptWrapper
                .like(HbgXmmlEntity::getXmsbbmdm, param.getDept())
                .or()
                .like(HbgXmmlEntity::getXmsbbmmc, param.getDept())
                .or()
                .like(HbgXmmlEntity::getYssbbmdm, param.getDept())
                .or()
                .like(HbgXmmlEntity::getYssbbmmc, param.getDept())
            );
        }

        // 添加状态条件
        if (param.getStatus() != null){
            wrapper.eq(HbgXmmlEntity::getShzt, param.getStatus());
        }

        // 添加项目分类条件
        if (StringUtils.isNotBlank(param.getXmfl())) {
            wrapper.and(xmflWrapper -> xmflWrapper
                .like(HbgXmmlEntity::getXmfldm, param.getXmfl())
                .or()
                .like(HbgXmmlEntity::getXmflmc, param.getXmfl())
                .or()
                .like(HbgXmmlEntity::getXmlbdm, param.getXmfl())
                .or()
                .like(HbgXmmlEntity::getXmlbmc, param.getXmfl())
                .or()
                .like(HbgXmmlEntity::getXmsxdm, param.getXmfl())
                .or()
                .like(HbgXmmlEntity::getXmsxmc, param.getXmfl()));
        }

    return wrapper;
}
    private PageInfo<HbgXmmlDTO> convertToDTOPageInfo(List<HbgXmmlEntity> entityList) {
        PageInfo<HbgXmmlEntity> pageInfo = new PageInfo<>(entityList);
        PageInfo<HbgXmmlDTO> pageInfoDTO = new PageInfo<>();
        BeanUtils.copyProperties(pageInfo, pageInfoDTO);
        List<HbgXmmlDTO> dtoList = mapStruct.toDTO(entityList);
        pageInfoDTO.setList(dtoList);
        return pageInfoDTO;
    }

}
