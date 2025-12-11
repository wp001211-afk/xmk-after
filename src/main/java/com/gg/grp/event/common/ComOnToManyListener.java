package com.gg.grp.event.common;

import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.event.model.BillCommonEvent;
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
public class ComOnToManyListener {
    private final IProjectLifecycleMappingService projectLifecycleMappingService;

    /**
     * 通用删除事件，删除项目生命周期节点，如本删除方法不符合你的删除需求，
     * 请自行添加event删除事件，自定义删除事件监听器，来实现自己的删除逻辑,且把节点绑定逻辑复制过去
     * @param event 监听事件
     */
    @EventListener(condition = "#event.type==T(com.gg.grp.base.common.enums.BillEventType).COMONETOMANYSAVE")
    private void handlerBillSave(BillOneToManyEvent event){
        log.info("监听到通用一对多保存事件，开始添加项目过程节点");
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
                        Optional.ofNullable(projectLifecycleMappingService.getListByProjectIdAndStageCode(item, parentStatusCode))
                                .ifPresent(item1->{
                                    item1.forEach(mapping -> {
                                        if (!mapping.getStatus().equals("审核完结")){
                                            mapping.setStartTime(LocalDateTime.now());
                                            mapping.setStatus("进行中");
                                            projectLifecycleMappingService.updateById(mapping);
                                        }
                                        projectLifecycleMappingService.addProjectLife(status,
                                                null, item, null, id, bh, mapping.getId());
                                    });
                        });

                    });
            });
        }
    }


    @EventListener(condition = "#event.type==T(com.gg.grp.base.common.enums.BillEventType).COMONETOMANDELETE")
    private void handlerBillDelete(BillOneToManyEvent event) {
        log.info("监听到通用一对多删除事件，开始删除项目过程节点");
        Long id = event.getId();
        String bh = event.getBh();
        Optional<List<String>> projectBhs = Optional.ofNullable(event.getProjectBhs());
        Map<String, Object> context = event.getContext();
        DocumentStatus status = event.getStatus();
        projectBhs.ifPresent(list -> {//第一层
            list.stream()
                .filter(Objects::nonNull)  // 过滤空元素
                .forEach(item -> {
                    projectLifecycleMappingService.deleteProjectLife(item,id,bh);
                });
        });
    }

    @EventListener(condition = "#event.type==T(com.gg.grp.base.common.enums.BillEventType).COMONETOMANCHECK")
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
                                            if (!mapping.getStatus().equals("审核完结")){
                                                mapping.setEndTime(LocalDateTime.now());
                                                mapping.setStatus("审核完结");
                                                projectLifecycleMappingService.updateById(mapping);
                                            }
                                        });
                                    });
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
