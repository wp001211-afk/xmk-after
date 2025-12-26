package com.gg.grp.projectLife.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.utils.BeanConvertUtils;
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.model.PubWorkFlowEntity;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.service.PubObjFlowEntityService;
import com.gg.grp.check.service.PubWorkFlowEntityService;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.projectLife.model.pojo.ProjectLifecycleMapping;
import com.gg.grp.projectLife.model.vo.ProjectLifeNode;
import com.gg.grp.projectLife.model.vo.ProjectLifePlanVO;
import com.gg.grp.projectLife.model.vo.ProjectProcessVO;
import com.gg.grp.projectLife.service.IProjectLifePlanService;
import com.gg.grp.projectLife.service.IProjectLifecycleMappingService;
import com.gg.grp.projectLife.service.ProjectLifeMappingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProjectLifeMappingServiceImpl implements ProjectLifeMappingService {
    private final IProjectLifecycleMappingService projectLifecycleMappingService;
    private final IProjectLifePlanService projectLifePlanService;
    private final PubObjFlowEntityService pubObjFlowEntityService;
    private final PubWorkFlowEntityService pubWorkFlowEntityService;
    //获取审核相关的接口
    private final Map<String, CheckBillMet> checkBillMetMap;
    /**
     * 获取项目生命周期进度(树形结构)
     * @param projectBh 项目编号
     * @return  项目生命周期进度
     */
    @Override
    public List<ProjectLifeNode> getProLife(String projectBh) {
        List<ProjectLifecycleMapping> lifecycleMappings = projectLifecycleMappingService.getListByProjectId(projectBh);
        //转换成节点
        List<ProjectLifeNode> projectLifeNodes = BeanConvertUtils.convertList(lifecycleMappings, ProjectLifeNode.class);
        List<Long> idList = projectLifeNodes.stream().map(ProjectLifeNode::getProjectId).collect(Collectors.toList());
        if (Objects.isNull(idList)||idList.size()<0){
            return new ArrayList<>();
        }
        //分离父子节点，true为父节点，false为子节点--暂时用不上 修复原来没有子节点，进行分组为null报错的bug
//        Map<Boolean, List<ProjectLifeNode>> partMap = projectLifeNodes.stream()
//                .collect(Collectors.partitioningBy(node->node.getParentStageId() == null));
//        Map<Long, List<ProjectLifeNode>> childMap = partMap.get(false).stream()
//                .collect(Collectors.groupingBy(ProjectLifeNode::getParentStageId));
//        childMap.forEach((parentId, children) -> {
//            children.sort(Comparator.comparing(ProjectLifeNode::getSortOrder));
//        });
        //查询项目计划表
        List<ProjectLifePlanVO> projectLifePlanVOS =  projectLifePlanService.getBatchByProjectId(idList);
        Map<Long, List<ProjectLifePlanVO>> planMap = projectLifePlanVOS.stream().collect(Collectors.groupingBy(ProjectLifePlanVO::getProjectLifeId));

        projectLifeNodes.forEach(projectLifeNode -> {
//                projectLifeNode.setChildren(childMap.get(projectLifeNode.getId()));
                projectLifeNode.setPlans(planMap.get(projectLifeNode.getId()));
        });
        List<ProjectLifeNode> rootNode = projectLifeNodes.stream()
                .filter(node -> node.getParentStageId() == null)
                .sorted(Comparator.comparing(ProjectLifeNode::getSortOrder))
                .collect(Collectors.toList());
        return rootNode;
    }

    @Override
    public List<ProjectProcessVO> getProProcess(String projectBh) {
        //获取生命周期中所有单据号
        List<ProjectLifecycleMapping> lifecycleMappings = projectLifecycleMappingService.getListByProjectId(projectBh);
        //所有节点的编号
        Set<String> moduleBhS = lifecycleMappings.stream().map(ProjectLifecycleMapping::getModuleBh).collect(Collectors.toSet());
        //查询节点的最后一项的审核数据
        List<PubObjFlowEntity> pubObjFlowEntities = pubObjFlowEntityService.selectBatchByDjh(moduleBhS);
        //查询流程配置信息--获取审核节点名称--如果表中数据过多，请先收集单据modcode，在进行批量查询
        //如 --》lifecycleMappings.stream().map(ProjectLifecycleMapping::getStageCode).collect(Collectors.toList());
        List<PubWorkFlowEntity> list = pubWorkFlowEntityService.list();//注意当表中数据过多，此操作会严重拖慢接口响应时间
        //阶段名称map
        Map<String, String> flowMap = list.stream().collect(Collectors.toMap(PubWorkFlowEntity::getFlowCode, PubWorkFlowEntity::getFlowName));
        //开始时间map
        Map<String, LocalDateTime> moduleTableMap = lifecycleMappings.stream()
                .filter(item->item.getStartTime()!=null)
                .collect(Collectors.toMap(
                        ProjectLifecycleMapping::getStageCode,
                        ProjectLifecycleMapping::getStartTime,
                        (existing, replacement) -> replacement ));

        //构建返回数据
        List<ProjectProcessVO> voList = pubObjFlowEntities.stream().map(item -> {
            String serviceName = DocumentStatus.findByModeCode(item.getModcode()).getServiceName();
            CheckBillMet checkBillService = checkBillMetMap.get(serviceName);
            QueryCheckParam queryCheckParam = new QueryCheckParam()
                    .setBillNo(item.getDjh())
                    .setPageNum(1)
                    .setPageSize(1);
            List<CheckBillVO> checkBillVOS=null;
            if ("1".equals(item.getIsaudit())){
                checkBillVOS= checkBillService.queryCheckedBill(queryCheckParam);
            }else{
                checkBillVOS= checkBillService.queryCheckBill(queryCheckParam);
            }
            ProjectProcessVO vo = new ProjectProcessVO()
                    .setDjh(item.getDjh())
                    .setZt("1".equals(item.getIsaudit()) ? "审核通过" : "审核中")
                    .setStartTime(moduleTableMap.get(item.getModcode()))
                    .setLcm(flowMap.get(item.getFlowcode()));
            if (checkBillVOS!=null&&checkBillVOS.size() > 0){
                vo.setZhaiYaoList(checkBillVOS.get(0).getZhaiYaoList());
            }
            return vo;
        }).collect(Collectors.toList());
        return voList;
    }
}
