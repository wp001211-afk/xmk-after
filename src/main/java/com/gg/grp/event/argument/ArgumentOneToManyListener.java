package com.gg.grp.event.argument;

import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.event.model.BillOneToManyEvent;
import com.gg.grp.projectLife.model.pojo.ProjectLifecycleMapping;
import com.gg.grp.projectLife.service.IProjectLifecycleMappingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class ArgumentOneToManyListener {
    private final IProjectLifecycleMappingService projectLifecycleMappingService;
    @EventListener(condition = "#event.type==T(com.gg.grp.base.common.enums.BillEventType).LZDCHECK")
    private void handlerBillCheck(BillOneToManyEvent event) {
        log.info("监听到通用一对多审核事件，开始审核项目过程节点");
        Long id = event.getId();
        String bh = event.getBh();
        Optional<List<String>> projectBhs = Optional.ofNullable(event.getProjectBhs());
        Map<String, Object> context = event.getContext();
        DocumentStatus status = event.getStatus();
        String parentStatusCode = event.getParentStatusCode();
        if(StringUtils.isNotBlank(parentStatusCode)){
            projectBhs.ifPresent(list -> {//第一层
                list.stream()
                        .filter(Objects::nonNull)  // 过滤空元素
                        .forEach(item -> {
                            //处理父级
                            Optional.ofNullable(projectLifecycleMappingService.getListByProjectIdAndStageCode(item, parentStatusCode))
                                    .ifPresent(item1->{
                                        item1.forEach(mapping -> {
                                            if (!mapping.getStatus().equals("节点完结")){
                                                mapping.setEndTime(LocalDateTime.now());
                                                mapping.setStatus("节点完结");
                                                projectLifecycleMappingService.updateById(mapping);
                                            }
                                        });
                                        List<ProjectLifecycleMapping> listSdshz = projectLifecycleMappingService.getListByProjectIdAndStageCode(item, status.getModeCode());
                                        if (listSdshz==null||listSdshz.isEmpty()){
                                            ProjectLifecycleMapping projectLifecycleMapping = ProjectLifecycleMapping.builder()
                                                    .projectBh(item)
                                                    .moduleId(id)
                                                    .moduleBh(bh)
                                                    .stageCode(status.getModeCode())
                                                    .stageName("审定审核中")
                                                    .moduleTable(status.getServiceName()) // 查询详情的服务
                                                    .parentStageId(null)
                                                    .status("节点完结")
                                                    .projectId(null)
                                                    .sortOrder(status.getSortOrder())
                                                    .startTime(LocalDateTime.now())
                                                    .endTime(LocalDateTime.now())
                                                    .build();
                                            projectLifecycleMappingService.save(projectLifecycleMapping);
                                        }
                                    });
                        });
            });
        }
    }


    @EventListener(condition = "#event.type==T(com.gg.grp.base.common.enums.BillEventType).LZDCHECKED")
    private void handlerBillChecked(BillOneToManyEvent event) {
        log.info("监听到通用一对多审核事件，开始审核项目过程节点");
        Long id = event.getId();
        String bh = event.getBh();
        Optional<List<String>> projectBhs = Optional.ofNullable(event.getProjectBhs());
        Map<String, Object> context = event.getContext();
        DocumentStatus status = event.getStatus();
        String parentStatusCode = event.getParentStatusCode();
        if(StringUtils.isNotBlank(parentStatusCode)){
            projectBhs.ifPresent(list -> {//第一层
                list.stream()
                        .filter(Objects::nonNull)  // 过滤空元素
                        .forEach(item -> {
//                            //处理父级
//                            Optional.ofNullable(projectLifecycleMappingService.getListByProjectIdAndStageCode(item, parentStatusCode))
//                                    .ifPresent(item1->{
//                                        item1.forEach(mapping -> {
//                                            if (!mapping.getStatus().equals("审核完结")){
//                                                mapping.setEndTime(LocalDateTime.now());
//                                                mapping.setStatus("审核完结");
//                                                projectLifecycleMappingService.updateById(mapping);
//                                            }
//                                        });
//                                    });
                            //处理自己
                            Optional.ofNullable(projectLifecycleMappingService.getListByProjectIdAndStageCode(item, status.getModeCode()))
                                    .ifPresent(item1->{
                                        item1.forEach(mapping -> {
                                            mapping.setEndTime(LocalDateTime.now());
                                            mapping.setStatus("审核完结");
                                            projectLifecycleMappingService.updateById(mapping);
                                        });
                                    });
                        });
            });
        }
    }
}
