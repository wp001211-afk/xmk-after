package com.gg.grp.event.common;

import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.event.model.BillCommonEvent;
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
import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class CommonListener {
    private final IProjectLifecycleMappingService projectLifecycleMappingService;

    /**
     * 通用删除事件，删除项目生命周期节点，如本删除方法不符合你的删除需求，
     * 请自行添加event删除事件，自定义删除事件监听器，来实现自己的删除逻辑,且把节点绑定逻辑复制过去
     * @param event 监听事件
     */
    @EventListener(condition = "#event.type==T(com.gg.grp.base.common.enums.BillEventType).COMMONDELETE")
    private void handlerBillDelete(BillCommonEvent event){
        log.info("监听到通用删除事件事件，开始删除项目过程节点");
        Long id = event.getId();
        String bh = event.getBh();
        String projectBh = event.getProjectBh();
        Map<String, Object> context = event.getContext();
        DocumentStatus status = event.getStatus();
        if (DocumentStatus.PMS.getModeCode().equals(status.getModeCode())){
            projectLifecycleMappingService.deleteProjectLife(projectBh);
        }else {
            projectLifecycleMappingService.deleteProjectLife(projectBh,id,bh);
        }
    }

    /**
     * 通用单据保存绑定事件，如本保存方法不符合你的保存需求，
     * 请自行实现保存逻辑，且把节点绑定逻辑复制过去
     * @param event 通用保存事件
     */
    @EventListener(condition = "#event.type==T(com.gg.grp.base.common.enums.BillEventType).COMMONSAVE")
    private void handlerBillSave(BillCommonEvent event){
        log.info("监听到通用保存事件，开始保存项目过程节点");
        Long id = event.getId();
        String bh = event.getBh();
        String projectBh = event.getProjectBh();
        Long projectId = event.getProjectId();
        Map<String, Object> context = event.getContext();
        DocumentStatus status = event.getStatus();
        String parentStatusCode = event.getParentStatusCode();

        Long parentId = null;
        if (StringUtils.isNotBlank(parentStatusCode)){
            //查询父节点
            List<ProjectLifecycleMapping> listByProjectIdAndStageCode = projectLifecycleMappingService
                    .getListByProjectIdAndStageCode(projectBh, parentStatusCode);
            if (listByProjectIdAndStageCode!=null&&listByProjectIdAndStageCode.size()>0){
                ProjectLifecycleMapping mapping = listByProjectIdAndStageCode.get(0);
                if (!mapping.getStatus().equals("审核完结")){
                    mapping.setStartTime(LocalDateTime.now());
                    mapping.setStatus("进行中");
                    projectLifecycleMappingService.updateById(mapping);
                }
                parentId = listByProjectIdAndStageCode.get(0).getId();
            }
        }
        ProjectLifecycleMapping projectLifecycleMapping = projectLifecycleMappingService.addProjectLife(status,
                null, projectBh, projectId, id, bh, parentId);
    }


    @EventListener(condition = "#event.type==T(com.gg.grp.base.common.enums.BillEventType).COMMONCHECK")
    private void handlerBillCheck(BillCommonEvent event){

        log.info("监听到通用审核事件，开始审核项目过程节点");
        Long id = event.getId();
        String bh = event.getBh();
        String projectBh = event.getProjectBh();
        Long projectId = event.getProjectId();
        Map<String, Object> context = event.getContext();
        DocumentStatus status = event.getStatus();
        String parentStatusCode = event.getParentStatusCode();

        if (StringUtils.isNotBlank(parentStatusCode)){
            //查询父节点
            List<ProjectLifecycleMapping> listByProjectIdAndStageCode = projectLifecycleMappingService
                    .getListByProjectIdAndStageCode(projectBh, parentStatusCode);
            if (listByProjectIdAndStageCode!=null&&listByProjectIdAndStageCode.size()>0){
                ProjectLifecycleMapping mapping = listByProjectIdAndStageCode.get(0);
                if (!mapping.getStatus().equals("审核完结")){
                    mapping.setStartTime(LocalDateTime.now());
                    mapping.setStatus("审核完结");
                    projectLifecycleMappingService.updateById(mapping);
                }
            }
        }
        Optional.ofNullable(projectLifecycleMappingService.findProjectLife(projectBh, id, bh, status.getModeCode()))
                .ifPresent(item->{
                    item.setEndTime(LocalDateTime.now());
                    item.setStatus("审核完结");
                    projectLifecycleMappingService.updateById(item);
                })
        ;
    }
}
