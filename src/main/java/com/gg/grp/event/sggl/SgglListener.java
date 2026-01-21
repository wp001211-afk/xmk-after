package com.gg.grp.event.sggl;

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
public class SgglListener {
    private final IProjectLifecycleMappingService projectLifecycleMappingService;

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
                if (!mapping.getStatus().equals("节点完结")){
                    mapping.setEndTime(LocalDateTime.now());
                    mapping.setStatus("节点完结");
                    projectLifecycleMappingService.updateById(mapping);
                }
                ProjectLifecycleMapping projectLife = projectLifecycleMappingService.findProjectLife(projectBh, id, bh, DocumentStatus.YTJCG.getServiceName());
                if (projectLife==null) {
                    ProjectLifecycleMapping projectLifecycleMapping = ProjectLifecycleMapping.builder()
                            .projectBh(projectBh)
                            .moduleId(id)
                            .moduleBh(bh)
                            .stageCode(status.getModeCode())
                            .stageName(DocumentStatus.YTJCG.getModeName())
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
            }
        }
    }
}
