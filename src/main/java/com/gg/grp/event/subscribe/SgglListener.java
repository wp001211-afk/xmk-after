//package com.gg.grp.event.subscribe;
//
//import com.gg.grp.base.common.enums.DocumentStatus;
//import com.gg.grp.event.model.BillCommonEvent;
//import com.gg.grp.projectLife.model.pojo.ProjectLifecycleMapping;
//import com.gg.grp.projectLife.service.IProjectLifecycleMappingService;
//import com.gg.grp.subscribe.dto.SgProcurementInformationDTO;
//import com.gg.grp.subscribe.service.SgProcurementInformationEntityService;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.context.event.EventListener;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//
///**
// * 监听项目申购审核事件
// */
////@Component
////@RequiredArgsConstructor
////@Slf4j
//public class SgglListener {
//
//    private final IProjectLifecycleMappingService projectLifecycleMappingService;
//
//    private final SgProcurementInformationEntityService sgProcurementInformationEntityService;
//
//    /**
//     * 监听项目申购审核事件
//     * 如果想要父节点提前出现 那么就要在上一阶段的最后一个单据终审时生产
//     * @param event 监听项目修订保存事件
//     */
//    @EventListener(condition = "#event.type==T(com.gg.grp.base.common.enums.BillEventType).SGBCHECK")
//    private void handlerProjectSave(BillCommonEvent event){
//
//        log.info("监听到通用审核事件，开始审核项目过程节点");
//        Long id = event.getId();
//        String bh = event.getBh();
//        String projectBh = event.getProjectBh();
//        Long projectId = event.getProjectId();
//        Map<String, Object> context = event.getContext();
//        DocumentStatus status = event.getStatus();
//        String parentStatusCode = event.getParentStatusCode();
//        //根据采购单据编号查询采购信息列表
//        List<SgProcurementInformationDTO> informationDTOS = sgProcurementInformationEntityService.findByDjbh(bh);
//
//        if (StringUtils.isNotBlank(parentStatusCode)){
//            //查询父节点
//            List<ProjectLifecycleMapping> listByProjectIdAndStageCode = projectLifecycleMappingService
//                    .getListByProjectIdAndStageCode(projectBh, parentStatusCode);
//            if (listByProjectIdAndStageCode!=null&&listByProjectIdAndStageCode.size()>0){
//                ProjectLifecycleMapping mapping = listByProjectIdAndStageCode.get(0);
//                if (!mapping.getStatus().equals("审核完结")){
//                    mapping.setStartTime(LocalDateTime.now());
//                    mapping.setStatus("审核完结");
//                    projectLifecycleMappingService.updateById(mapping);
//                }
//            }
//        }
//        Optional.ofNullable(projectLifecycleMappingService.findProjectLife(projectBh, id, bh, status.getModeCode()))
//                .ifPresent(item->{
//                    item.setEndTime(LocalDateTime.now());
//                    item.setStatus("审核完结");
//                    projectLifecycleMappingService.updateById(item);
//                    //循环遍历采购信息列表 如果有采购类型为学院集中采购 则添加采购招标节点
//                    for (SgProcurementInformationDTO informationDTO : informationDTOS) {
//                        if ("学院集中采购".equals(informationDTO.getCglxmc())){
//                            projectLifecycleMappingService.addProjectLife(DocumentStatus.CGZBJG, null, projectBh, projectId,
//                                    null, null, null);
//                            break;
//                        }
//                    }
//                })
//        ;
//
//    }
//
//
//}
