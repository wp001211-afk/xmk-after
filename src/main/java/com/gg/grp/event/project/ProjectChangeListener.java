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
import java.util.Optional;

/**
 * 监听项目修订保存事件
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class ProjectChangeListener {
    private final IProjectLifecycleMappingService projectLifecycleMappingService;

    /**
     * 监听项目修订保存事件
     * 如果想要父节点提前出现 那么就要在上一阶段的最后一个单据终审时生产
     * @param event 监听项目修订保存事件
     */
    @EventListener(condition = "#event.type==T(com.gg.grp.base.common.enums.BillEventType).PCBSAVE")
    private void handlerProjectSave(BillCommonEvent event){
        log.info("监听项目修订保存事件");
        Long id = event.getId();
        String bh = event.getBh();
        String projectBh = event.getProjectBh();
        Long projectId = event.getProjectId();
        Map<String, Object> context = event.getContext();



        //XDJD id和bh对应的是这个单据的主键ID和单据编号 当这个单据被删除是 这个阶段会一起被删掉的
        //如果业务需求有改变 删除时保留阶段 那就传空值即可
        Optional.ofNullable(projectLifecycleMappingService
                .addProjectLife(DocumentStatus.XDJD, null, projectBh, projectId, id, bh, null))
                .ifPresent(item->{
                    projectLifecycleMappingService
                            .addProjectLife(DocumentStatus.PCB, null, projectBh, projectId, id, bh, item.getId());
                });

    }


}
