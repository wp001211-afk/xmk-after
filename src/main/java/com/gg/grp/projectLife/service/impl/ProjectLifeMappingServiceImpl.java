package com.gg.grp.projectLife.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.utils.BeanConvertUtils;
import com.gg.grp.projectLife.model.pojo.ProjectLifecycleMapping;
import com.gg.grp.projectLife.model.vo.ProjectLifeNode;
import com.gg.grp.projectLife.model.vo.ProjectLifePlanVO;
import com.gg.grp.projectLife.service.IProjectLifePlanService;
import com.gg.grp.projectLife.service.IProjectLifecycleMappingService;
import com.gg.grp.projectLife.service.ProjectLifeMappingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProjectLifeMappingServiceImpl implements ProjectLifeMappingService {
    private final IProjectLifecycleMappingService projectLifecycleMappingService;
    private final IProjectLifePlanService projectLifePlanService;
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
        //取出没有父节点的节点
//        Map<Long, List<ProjectLifeNode>> childMap = projectLifeNodes.stream()
//                .filter(projectLifeNode -> projectLifeNode.getParentStageId() == null)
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



}
