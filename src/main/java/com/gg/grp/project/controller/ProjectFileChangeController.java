package com.gg.grp.project.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.model.dto.AttachmentUploadDTO;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.project.dto.ProjectFileChangeDTO;
import com.gg.grp.project.mapStruct.ProjectFileChangeDVMapStruct;
import com.gg.grp.project.service.ProjectFileChangeEntityService;
import com.gg.grp.project.vo.ProjectFileChangeVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author: WangPeng
 * @createTime: 2025/12/06 16:42
 * @description:
 * @version: v1.0
 */
@Tag(name = "项目修订附件查询",description = "项目修订附件查询")
@RestController
@RequestMapping("/projectFileChange")
@Slf4j
public class ProjectFileChangeController {
    @Autowired
    private ProjectFileChangeEntityService projectFileChangeEntityService;
    @Autowired
    private ProjectFileChangeDVMapStruct projectFileChangeDVMapStruct;

    @Operation(summary = "查询单据关联的附件列表")
    @PostMapping("/findFile")
    public Result<List<ProjectFileChangeVO>> getAttachmentlist(@RequestBody AttachmentUploadDTO attachmentUploadDTO) {
        try {
            log.info("查询单据关联的附件列表，单据类型：{}", attachmentUploadDTO.getDjlx());
                // 调用服务查询附件列表
            List<ProjectFileChangeDTO> projectFileChangeDTOS =  projectFileChangeEntityService.queryAttachmentsByBill(attachmentUploadDTO.getDjlx(), attachmentUploadDTO.getDjh()
                    ,attachmentUploadDTO.getLevelOneType(),attachmentUploadDTO.getLevelTwoType());
            List<ProjectFileChangeVO> projectFileChangeVOS = projectFileChangeDVMapStruct.toVO(projectFileChangeDTOS);
            log.info("查询单据关联的附件列表成功，数量：{}", projectFileChangeVOS.size());
            return Result.success(projectFileChangeVOS);
        } catch (Exception e) {
            log.error("查询单据关联的附件列表异常", e);
            return Result.error("查询单据关联的附件列表失败");
        }
    }
}
