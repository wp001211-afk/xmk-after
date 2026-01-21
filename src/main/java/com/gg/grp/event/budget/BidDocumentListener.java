package com.gg.grp.event.budget;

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
public class BidDocumentListener {
    private final IProjectLifecycleMappingService projectLifecycleMappingService;


    @EventListener(condition = "#event.type==T(com.gg.grp.base.common.enums.BillEventType).CGZBCHECKED")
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
                    mapping.setEndTime(LocalDateTime.now());
                    mapping.setStatus("审核完结");
                    projectLifecycleMappingService.updateById(mapping);
                }
                ProjectLifecycleMapping projectLife = projectLifecycleMappingService.findProjectLife(projectBh, id, bh, DocumentStatus.ZBWJQR.getServiceName());
                if (projectLife==null){
                    ProjectLifecycleMapping projectLifecycleMapping = ProjectLifecycleMapping.builder()
                            .projectBh(projectBh)
                            .moduleId(id)
                            .moduleBh(bh)
                            .stageCode(DocumentStatus.ZBWJQR.getModeCode())
                            .stageName(DocumentStatus.ZBWJQR.getModeName())
                            .moduleTable(DocumentStatus.ZBWJQR.getServiceName()) // 查询详情的服务
                            .parentStageId(null)
                            .status("节点完结")
                            .projectId(null)
                            .sortOrder(DocumentStatus.ZBWJQR.getSortOrder())
                            .startTime(LocalDateTime.now())
                            .endTime(LocalDateTime.now())
                            .build();
                    projectLifecycleMappingService.save(projectLifecycleMapping);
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
