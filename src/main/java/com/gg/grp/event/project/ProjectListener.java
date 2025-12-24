package com.gg.grp.event.project;

import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.projectLife.model.dto.ProjectConfigDTO;
import com.gg.grp.projectLife.model.dto.ProjectNodeConfigDTO;
import com.gg.grp.projectLife.model.pojo.ProjectLifecycleMapping;
import com.gg.grp.projectLife.service.IProjectLifecycleMappingService;
import com.gg.grp.projectLife.service.ProjectProcessConfigService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 项目的监听时间
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class ProjectListener {
    private final ProjectProcessConfigService projectProcessConfigService;
    private final IProjectLifecycleMappingService projectLifecycleMappingService;

    /**
     * 监听项目保存的事件
     * @param event 项目保存的事件
     */
    @EventListener(condition = "#event.type==T(com.gg.grp.base.common.enums.BillEventType).PMSSAVE")
    private void handlerProjectSave(BillCommonEvent event){
        log.info("监听项目保存事件，开始构建项目过程");
        Long id = event.getId();
        String bh = event.getBh();
        String projectBh = event.getProjectBh();
        Long projectId = event.getProjectId();
        Map<String, Object> context = event.getContext();
        Long configId = (Long) context.get("configId");

        //获取项目流程配置-未指定流程模板-需要传默认值1
        ProjectConfigDTO config = projectProcessConfigService.getConfigById(configId);

        //这个配置中的流程节点
        List<ProjectNodeConfigDTO> projectNodeConfigDTOS = config.getProjectNodeConfigDTOS();
        //根据流程节点，进行构建项目过程记录
        projectNodeConfigDTOS.forEach(item -> {
            DocumentStatus modeCode = DocumentStatus.findByModeCode(item.getNodeCode());
            ProjectLifecycleMapping projectLifecycleMapping = ProjectLifecycleMapping.builder()
                    .projectBh(projectBh)
                    .moduleId(projectId)
                    .moduleBh(projectBh)
                    .stageCode(modeCode.getModeCode())
                    .stageName(modeCode.getModeName())
                    .moduleTable(modeCode.getServiceName()) // 查询详情的服务
                    .parentStageId(null)
                    .status("未开始")
                    .projectId(projectId)
                    .sortOrder(modeCode.getSortOrder())
                    .build();
            if (modeCode.getModeCode().equals(DocumentStatus.PMS.getModeCode())) {
                // 单独对项目申报处理
                projectLifecycleMapping.setStatus("进行中");
                projectLifecycleMapping.setStartTime(LocalDateTime.now());
            }
            // 3. 保存到数据库
            projectLifecycleMappingService.addProjectLife(projectLifecycleMapping);
        });
    }


}
