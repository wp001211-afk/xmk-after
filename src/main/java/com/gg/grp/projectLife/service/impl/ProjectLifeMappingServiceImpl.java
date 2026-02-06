package com.gg.grp.projectLife.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.BeanUtils;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.base.utils.BeanConvertUtils;
import com.gg.grp.check.model.PubObjFlowEntity;
import com.gg.grp.check.model.PubWorkFlowEntity;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.service.PubObjFlowEntityService;
import com.gg.grp.check.service.PubWorkFlowEntityService;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.contract.model.ContractProjectGlmxEntity;
import com.gg.grp.contract.model.ContractProjectMlEntity;
import com.gg.grp.contract.service.ContractProjectGlmxEntityService;
import com.gg.grp.contract.service.ContractProjectMlEntityService;
import com.gg.grp.procurement.model.pojo.BidWinInfo;
import com.gg.grp.procurement.model.pojo.ConfirmationNotice;
import com.gg.grp.procurement.service.IBidWinInfoService;
import com.gg.grp.procurement.service.IConfirmationNoticeService;
import com.gg.grp.projectLife.constant.FileConstant;
import com.gg.grp.projectLife.model.pojo.ProjectLifecycleMapping;
import com.gg.grp.projectLife.model.vo.*;
import com.gg.grp.projectLife.service.IProjectLifePlanService;
import com.gg.grp.projectLife.service.IProjectLifecycleMappingService;
import com.gg.grp.projectLife.service.ProjectLifeMappingService;
import com.gg.grp.subscribe.model.SgProcurementInformationEntity;
import com.gg.grp.subscribe.service.SgProcurementInformationEntityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.alibaba.fastjson.JSON;
import java.util.HashMap;
import java.util.Map;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.Comparator;

import static com.gg.grp.projectLife.constant.FileConstant.*;

import javax.servlet.http.HttpServletResponse;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.IOException;
import java.io.FileInputStream;
import java.io.File;
import java.net.URLEncoder;
import javax.servlet.ServletOutputStream;
import javax.servlet.WriteListener;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProjectLifeMappingServiceImpl implements ProjectLifeMappingService {
    private final IProjectLifecycleMappingService projectLifecycleMappingService;
    private final IProjectLifePlanService projectLifePlanService;
    private final PubObjFlowEntityService pubObjFlowEntityService;
    private final PubWorkFlowEntityService pubWorkFlowEntityService;
    //采购方案信息
    private final SgProcurementInformationEntityService procurementInformationEntityService;
    private final IBidWinInfoService bidWinInfoService;
    //获取审核相关的接口
    private final Map<String, CheckBillMet> checkBillMetMap;
    //附件服务
    private final AttachmentService attachmentService;
    //合同服务
    private final ContractProjectMlEntityService contractProjectMlEntityService;
    private final ContractProjectGlmxEntityService contractProjectGlmxEntityService;
    //确认书服务
    private final IConfirmationNoticeService confirmationNoticeService;
    
    @Value("${file.upload.path:${user.home}/upload}")
    private String uploadPath;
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
        List<PubWorkFlowEntity> list = pubWorkFlowEntityService.list(
                Wrappers.<PubWorkFlowEntity>lambdaQuery()
                        .eq(PubWorkFlowEntity::getKjnd, LoginInfo.getCurrAccountantYear())
                        .eq(PubWorkFlowEntity::getGsdm, LoginInfo.getCurrCorpCode())
        );//注意当表中数据过多，此操作会严重拖慢接口响应时间
        //阶段名称map
        Map<String, String> flowMap = list.stream().collect(Collectors.toMap(PubWorkFlowEntity::getFlowCode, PubWorkFlowEntity::getFlowName));
        //开始时间map
        Map<String, LocalDateTime> moduleTableMap = lifecycleMappings.stream()
                .filter(item->item.getStartTime()!=null)
                .collect(Collectors.toMap(
                        ProjectLifecycleMapping::getStageCode,
                        ProjectLifecycleMapping::getStartTime,
                        (existing, replacement) -> replacement )
                );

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
                vo.setZhaiYaoList( checkBillVOS.get(0).getZhaiYaoList());
            }
            return vo;
        })
        .sorted(Comparator.comparing(ProjectProcessVO::getStartTime, Comparator.nullsLast(Comparator.reverseOrder())))
        .collect(Collectors.toList());
        return voList;
    }

    /**
     * 获取项目的采购方案
     * @param projectBh
     * @return
     */
    @Override
    public List<ProjectProcurementPlanVO> getProcurementPlan(String projectBh) {
        List<SgProcurementInformationEntity> list = procurementInformationEntityService.list(
                Wrappers.<SgProcurementInformationEntity>lambdaQuery()
                        .eq(SgProcurementInformationEntity::getXmbh,projectBh)
        );
        if (Objects.isNull(list)||list.size()<=0){
            return Collections.emptyList();
        }
        //获取采购相关的附件名称
        List<ProjectProcurementPlanVO> planVOS = list.stream().map(item -> {
            List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(PURCHASE_FILE_DJLX, item.getCgfabh()
                    , PURCHASE_FILE_LEVELONETYPE, PURCHASE_FILE_LEVELTWOTYPE);
            ProjectProcurementPlanVO projectProcurementPlanVO = BeanUtil.copyProperties(item, ProjectProcurementPlanVO.class);
            if (!Objects.isNull(attachmentVOS) && attachmentVOS.size() > 0){
                AttachmentVO vo = attachmentVOS.get(0);
                projectProcurementPlanVO.setDownloadUrl(vo.getDownloadUrl());
                projectProcurementPlanVO.setPreviewUrl(vo.getPreviewUrl());
                projectProcurementPlanVO.setFileName(vo.getName());
            }
            return projectProcurementPlanVO;
        }).collect(Collectors.toList());
        return planVOS;
    }

    @Override
    public List<ProjectTendersVO> getTenders(String projectBh) {
        List<BidWinInfo> list = bidWinInfoService.list(
                Wrappers.<BidWinInfo>lambdaQuery()
                        .eq(BidWinInfo::getXmbh, projectBh)
        );
        if (Objects.isNull(list)||list.size()<=0){
            return Collections.emptyList();
        }

        List<ProjectTendersVO> projectTendersVOS = BeanConvertUtils.convertList(list, ProjectTendersVO.class);
        projectTendersVOS.forEach(item -> {
            if (org.apache.commons.lang3.StringUtils.isNotBlank(item.getDjbh())) {
                item.setKbjg("已开标");
            }else {
                item.setKbjg("未开标");
            }
        });
        return projectTendersVOS;
    }

    @Override
    public List<ProjectContractVO> getContracts(String projectBh) {
        //查询项目绑定的合同项目单
        List<ContractProjectMlEntity> mlEntities = contractProjectMlEntityService.list(
                Wrappers.<ContractProjectMlEntity>lambdaQuery()
                        .eq(ContractProjectMlEntity::getXmbh, projectBh)
        );
        if (Objects.isNull(mlEntities)||mlEntities.size()<=0){
            return Collections.emptyList();
        }
        List<String> djbhList = mlEntities.stream().map(ContractProjectMlEntity::getDjbh).collect(Collectors.toList());
        //通过合同项目单据，查询除合同备案信息
        List<ContractProjectGlmxEntity> contractProjectGlmxEntities = contractProjectGlmxEntityService.getBatchListByDjbh(djbhList);

        Map<String, List<ContractProjectMlEntity>> mlEntityMap = mlEntities.stream().collect(Collectors.groupingBy(ContractProjectMlEntity::getDjbh));

        List<ProjectContractVO> voList = contractProjectGlmxEntities.stream().map(item -> {
            List<ContractProjectMlEntity> contractProjectMlEntities = mlEntityMap.get(item.getDjbh());
            ProjectContractVO projectContractVO = BeanUtil.copyProperties(item, ProjectContractVO.class);
            if (Objects.nonNull(contractProjectMlEntities) &&  !contractProjectMlEntities.isEmpty()) {
                projectContractVO.setCgfamc(contractProjectMlEntities.get(0).getCgfamc());
            }
            return projectContractVO;
        }).collect(Collectors.toList());

        return voList;
    }

    /**
     * 获取项目确认书信息
     * @param projectBh
     * @return
     */
    @Override
    public List<ProjectConfitmationsVO> getConfirmations(String projectBh) {
        List<ConfirmationNotice> noticeList = confirmationNoticeService.list(
                Wrappers.<ConfirmationNotice>lambdaQuery()
                        .eq(ConfirmationNotice::getXmbh, projectBh)
        );

        if (Objects.isNull(noticeList)||noticeList.isEmpty()){
            return Collections.emptyList();
        }

        List<ProjectConfitmationsVO> confitmationsVOS = BeanConvertUtils.convertList(noticeList, ProjectConfitmationsVO.class);
        //获取文件下载地址
        confitmationsVOS.forEach(item -> {
            List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.XDD.getModCode(), item.getCgfabh(), "确认书下达","相关确认书");
            JSONArray jsonArray = new JSONArray();
            attachmentVOS.forEach(attachmentVO -> {
                JSONObject json1 = new JSONObject();
                json1.put("label",attachmentVO.getName());
                json1.put("value",attachmentVO.getDownloadUrl());
                jsonArray.add(json1);
            });
            item.setFileDownloadList(jsonArray);
        });

        return confitmationsVOS;
    }

    @Override
    public List<ProjectFildVO> getProjectFiles(String projectBh) {
//public List<AttachmentVO> queryAttachmentsByBill(String djlx, String djh, String levelOneType,String levelTwoType)
        List<ProjectLifecycleMapping> lifecycleMappings = projectLifecycleMappingService.getListByProjectId(projectBh);

        if (Objects.isNull(lifecycleMappings) || lifecycleMappings.isEmpty()) {
            return Collections.emptyList();
        }
        List<String> bhList = lifecycleMappings.stream().filter(item -> StringUtils.isNotBlank(item.getModuleTable()))
                .map(ProjectLifecycleMapping::getModuleBh).collect(Collectors.toList());
        //根据编号查询所有文件
        List<AttachmentVO> attachmentVOS = attachmentService.queryBatchAttachmentsBybhList(bhList);

        List<ProjectFildVO> result = BeanConvertUtils.convertList(attachmentVOS, ProjectFildVO.class);

        return result;
    }

    @Override
    public void downloadProjectFilesAsZip(String projectBh, HttpServletResponse response) {
        if (projectBh == null || projectBh.trim().isEmpty()) {
            throw new GlobalException("项目编号不能为空");
        }
        try {
            // 获取项目所有相关文件
            List<ProjectFildVO> projectFiles = getProjectFiles(projectBh);
            
            if (projectFiles == null || projectFiles.isEmpty()) {
                // 没有找到文件，返回空响应或提示
                response.setStatus(HttpServletResponse.SC_NO_CONTENT);
                response.getWriter().write("该项目没有相关文件可供下载");
                return;
            }

            // 设置响应头
            String fileName = "项目_" + projectBh + "_相关文件.zip";
            fileName = URLEncoder.encode(fileName, "UTF-8").replace("+", "%20"); // 解决中文文件名问题
            response.setContentType("application/zip");
            response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

            // 创建ZIP输出流
            try (ZipOutputStream zipOut = new ZipOutputStream(response.getOutputStream())) {

                // 用于避免重复文件名
                Set<String> usedFileNames = new HashSet<>();

                for (ProjectFildVO fileVO : projectFiles) {
                    String filePath = fileVO.getFjlj(); // 文件路径
                    String originalFileName = fileVO.getFjmc(); // 原始文件名

                    if (StringUtils.isBlank(filePath) || StringUtils.isBlank(originalFileName)) {
                        continue; // 跳过无效文件
                    }

                    // 为了防止ZIP中的文件名重复，我们需要确保唯一性
                    String uniqueFileName = getUniqueFileName(originalFileName, usedFileNames);
                    
                    try {
                        // 构建完整文件路径（拼接配置文件中upload.path前缀）
                        String fullPath = getFullFilePath(filePath);
                        File file = new File(fullPath);
                        
                        if (file.exists() && file.isFile()) {
                            // 创建文件输入流并添加到ZIP
                            try (FileInputStream fileInputStream = new FileInputStream(file)) {
                                ZipEntry zipEntry = new ZipEntry(uniqueFileName);
                                zipOut.putNextEntry(zipEntry);
                                
                                byte[] buffer = new byte[8192];
                                int bytesRead;
                                while ((bytesRead = fileInputStream.read(buffer)) != -1) {
                                    zipOut.write(buffer, 0, bytesRead);
                                }
                                
                                zipOut.closeEntry();
                            }
                        } else {
                            log.warn("文件不存在或不是有效文件: {}", fullPath);
                        }
                    } catch (Exception e) {
                        log.error("处理文件时出现错误，文件路径: {}, 文件名: {}", filePath, originalFileName, e);
                        // 记录错误但继续处理下一个文件
                    }
                }

                zipOut.finish();
            }
        } catch (Exception e) {
            log.error("下载项目文件压缩包时发生异常，项目编号: {}", projectBh, e);
            try {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("下载失败: " + e.getMessage());
            } catch (Exception ex) {
                log.error("发送错误响应时发生异常", ex);
            }
        }
    }

    /**
     * 构建完整的文件路径（拼接配置文件中upload.path前缀）
     * @param filePath 相对路径
     * @return 完整的文件路径
     */
    private String getFullFilePath(String filePath) {
        // 获取项目根目录路径
        String projectRootPath = System.getProperty("user.dir");
        // 如果数据库中的路径不包含"attachment"，需要添加该路径段
        String fullFilePath;
        if (!filePath.contains("attachment")) {
            // 数据库路径是 /001/2026/xxx.pdf 的格式，需要在中间插入attachment
            String normalizedFilePath = filePath.startsWith("/") ? filePath.substring(1) : filePath;
            fullFilePath = projectRootPath + File.separator + "upload" + File.separator + "attachment" + File.separator + normalizedFilePath;
        } else {
            String normalizedFilePath = filePath.startsWith("/") ? filePath.substring(1) : filePath;
            fullFilePath = projectRootPath + File.separator + "upload" + File.separator + normalizedFilePath;
        }
        return fullFilePath;
    }

    /**
     * 获取唯一的文件名以避免重复
     * @param originalFileName 原始文件名
     * @param usedFileNames 已使用的文件名集合
     * @return 唯一的文件名
     */
    private String getUniqueFileName(String originalFileName, Set<String> usedFileNames) {
        String uniqueFileName = originalFileName;
        int counter = 1;
        String baseName = "";
        String extension = "";

        // 分离文件名和扩展名
        int lastDotIndex = originalFileName.lastIndexOf('.');
        if (lastDotIndex > 0) {
            baseName = originalFileName.substring(0, lastDotIndex);
            extension = originalFileName.substring(lastDotIndex);
        } else {
            baseName = originalFileName;
            extension = "";
        }

        // 检查是否已存在相同文件名
        while (usedFileNames.contains(uniqueFileName)) {
            uniqueFileName = baseName + "_" + counter + extension;
            counter++;
        }

        usedFileNames.add(uniqueFileName);
        return uniqueFileName;
    }
}
