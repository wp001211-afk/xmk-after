package com.gg.grp.contract.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.contract.dto.ContractBasicDTO;
import com.gg.grp.contract.mapStruct.ContractBasicEDMapStruct;
import com.gg.grp.contract.mapper.ContractBasicEntityMapper;
import com.gg.grp.contract.model.ContractBasicEntity;
import com.gg.grp.contract.param.ContractBasicQryParam;
import com.gg.grp.contract.service.ContractBasicEntityService;
import com.gg.grp.project.service.PmsXmylxEntityService;
import com.gg.grp.project.vo.ProjectStatisticsVO;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2026/01/26 9:57
 * @description:
 * @version: v1.0
 */
@Service
@RequiredArgsConstructor
public class ContractBasicEntityServiceImpl extends ServiceImpl<ContractBasicEntityMapper, ContractBasicEntity>
        implements ContractBasicEntityService {

    private final ContractBasicEDMapStruct contractBasicEDMapStruct;
    private final PmsXmylxEntityService pmsXmylxEntityService;
    @Override
    public PageInfo<ContractBasicDTO> queryList(ContractBasicQryParam queryParams) {


        LambdaQueryWrapper<ContractBasicEntity> qw = new LambdaQueryWrapper<>();
// 判断参数类是否为空
        if (queryParams != null) {
            // 合同编号模糊查询
            if (queryParams.getHtbh() != null && !queryParams.getHtbh().trim().isEmpty()) {
                qw.like(ContractBasicEntity::getContractNo, queryParams.getHtbh());
            }

            // 合同名称模糊查询
            if (queryParams.getHtmc() != null && !queryParams.getHtmc().trim().isEmpty()) {
                qw.like(ContractBasicEntity::getContractName, queryParams.getHtmc());
            }
            qw.like(ContractBasicEntity::getHandler, LoginInfo.getCurrEmployeeName());
//            // 合同经办人模糊查询
//            if (queryParams.getHtjbr() != null && !queryParams.getHtjbr().trim().isEmpty()) {
//                qw.like(ContractBasicEntity::getHandler, queryParams.getHtjbr());
//            }

            // 合同所在部门模糊查询
            if (queryParams.getHtszbm() != null && !queryParams.getHtszbm().trim().isEmpty()) {
                qw.like(ContractBasicEntity::getDepartmentCollege, queryParams.getHtszbm());
            }

            // 合同签约方模糊查询
            if (queryParams.getHtqyf() != null && !queryParams.getHtqyf().trim().isEmpty()) {
                qw.and(wrapper -> wrapper.like(ContractBasicEntity::getFirstParty, queryParams.getHtqyf())
                        .or()
                        .like(ContractBasicEntity::getSecondParty, queryParams.getHtqyf())
                        .or()
                        .like(ContractBasicEntity::getThirdParty, queryParams.getHtqyf())
                        );
            }

            // 构建时间范围查询 - 申请日期范围
            if (queryParams.getHtsqBeginDate() != null) {
                qw.ge(ContractBasicEntity::getApplyDate, queryParams.getHtsqBeginDate());
            }
            if (queryParams.getHtsqEndDate() != null) {
                qw.le(ContractBasicEntity::getApplyDate, queryParams.getHtsqEndDate());
            }
            List<ProjectStatisticsVO> stats = pmsXmylxEntityService.queryProjectStatistics();
            List<String> ndzxCodeList = stats.stream().map(stat -> stat.getProjectTypeCode()).collect(Collectors.toList());


            // 根据ndzxCodeList集合参数查询合同类型
            if (ndzxCodeList != null && !ndzxCodeList.isEmpty()) {
                qw.and(wrapper -> {
                    boolean has01 = ndzxCodeList.contains("01");
                    boolean has02 = ndzxCodeList.contains("02");
                    boolean has03 = ndzxCodeList.contains("03");
                    boolean has04 = ndzxCodeList.contains("04");
                    boolean has05 = ndzxCodeList.contains("05");
                    boolean has06 = ndzxCodeList.contains("06");
                    boolean has07 = ndzxCodeList.contains("07");

                    boolean addedCondition = false;

                    // 01代表查询信息化合同
                    if (has01) {
                        wrapper.eq(ContractBasicEntity::getContractType, "信息化合同");
                        addedCondition = true;
                    }

                    // 03查询实训合同
                    if (has03) {
                        if (addedCondition) {
                            wrapper.or();
                        }
                        wrapper.eq(ContractBasicEntity::getContractType, "实训合同");
                        addedCondition = true;
                    }

                    // 04查询维修合同
                    if (has04) {
                        if (addedCondition) {
                            wrapper.or();
                        }
                        wrapper.eq(ContractBasicEntity::getContractType, "维修合同");
                        addedCondition = true;
                    }

                    // 05查询信息化合同
                    if (has05) {
                        if (addedCondition) {
                            wrapper.or();
                        }
                        wrapper.eq(ContractBasicEntity::getContractType, "信息化合同");
                        addedCondition = true;
                    }

                    // 06和07不确定，查询其他类型合同（包括基建合同、其他合同、非经济类合同）
                    if (has02 || has06 || has07) {
                        if (addedCondition) {
                            wrapper.or();
                        }
                        // 查询基建合同、其他合同、非经济类合同
                        wrapper.eq(ContractBasicEntity::getContractType, "基建合同")
                                .or()
                                .eq(ContractBasicEntity::getContractType, "其他合同")
                                .or()
                                .eq(ContractBasicEntity::getContractType, "非经济类合同");
                        addedCondition = true;
                    }
                });
            }else {
                throw new GlobalException("当前用户未授权年度专项，请联系管理员授权！！！");
            }
        }

        PageHelper.startPage(queryParams.getPageNum(), queryParams.getPageSize());
        List<ContractBasicEntity> entityList = baseMapper.selectList(qw);
        PageInfo<ContractBasicEntity> entityPageInfo = new PageInfo<>(entityList);
        PageInfo<ContractBasicDTO> dtoPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(entityPageInfo, dtoPageInfo);
        dtoPageInfo.setList(contractBasicEDMapStruct.toDTO(entityPageInfo.getList()));
        return dtoPageInfo;
    }
}
