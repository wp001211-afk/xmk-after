package com.gg.grp.project.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.dto.ProjectChangeDTO;
import com.gg.grp.project.mapStruct.*;
import com.gg.grp.project.model.ProjectChangeEntity;
import com.gg.grp.project.param.ProjectBillParam;
import com.gg.grp.project.param.ProjectChangeBillParam;
import com.gg.grp.project.service.*;
import com.gg.grp.project.vo.PmsFundsSourceVO;
import com.gg.grp.project.vo.PmsGroupMemberVO;
import com.gg.grp.project.vo.PmsXmxxVO;
import com.gg.grp.project.vo.ProjectChangeVO;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/06 15:31
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/project/change")
@Schema(name = "项目修订管理", description = "项目修订")
public class ProjectChangeController {

    @Autowired
    private PmsXmxxEntityService pmsXmxxEntityService;
    @Autowired
    private PmsFundsSourceEntityService pmsFundsSourceEntityService;
    @Autowired
    private PmsGroupMemberEntityService pmsGroupMemberEntityService;
    @Autowired
    private PmsXmxxDVMapStruct pmsXmxxDVMapStruct;
    @Autowired
    private PmsFundsSourceDVMapStruct pmsFundsSourceDVMapStruct;
    @Autowired
    private PmsGroupMemberDVMapStruct pmsGroupMemberDVMapStruct;
    @Autowired
    private AttachmentService attachmentService;
    @Autowired
    private ProjectChangeEntityService projectChangeEntityService;
    @Autowired
    private ProjectChangeDVMapStruct projectChangeDVMapStruct;
    @Autowired
    private ProjectFileChangeEntityService projectFileChangeEntityService;

    /**
     * 保存修订项目信息
     * @param projectChangeBillParam 项目信息
     * @return 项目信息
     */
    @RequestMapping(value = "/save",method = {RequestMethod.POST})
    public Result<ProjectChangeBillParam> save(@RequestBody ProjectChangeBillParam projectChangeBillParam){
        ProjectChangeDTO projectChangeDTO = projectChangeDVMapStruct.toDTO(projectChangeBillParam.getProjectChangeVO());
        ProjectChangeDTO cahngedto = projectChangeEntityService.insert(projectChangeDTO);

        List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), projectChangeBillParam.getProjectChangeVO().getXmbh(), null,null);
        projectFileChangeEntityService.insertList(attachmentVOS, cahngedto.getDjbh());

        ProjectChangeVO projectChangeVO = new ProjectChangeVO();
        PmsXmxxDTO dto = pmsXmxxEntityService.findByXmbh(projectChangeDTO.getXmbh());
        BeanUtils.copyProperties(dto,projectChangeVO);
        projectChangeVO = projectChangeDVMapStruct.toVO(cahngedto);

        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(projectChangeDTO.getXmbh());
        List<PmsFundsSourceVO> fundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
        List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(projectChangeDTO.getXmbh());
        List<PmsGroupMemberVO> groupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);

        ProjectChangeBillParam param = new ProjectChangeBillParam();
        param.setProjectChangeVO(projectChangeVO);
        param.setFundsSourceList(fundsSourceVOS);
        param.setGroupMemberList(groupMemberVOS);
        return Result.success(param);

    }
    /**
     * 根据项目编号查询项目信息
     * @param djbh 项目编号
     * @return 项目信息
     */
    @RequestMapping(value = "/findByDJBH",method = {RequestMethod.POST})
    public Result<ProjectChangeBillParam> findByXmbh(String djbh){

        ProjectChangeVO projectChangeVO = new ProjectChangeVO();
        ProjectChangeDTO projectChangeDTO = projectChangeEntityService.selectByDjbh(djbh);
        PmsXmxxDTO dto = pmsXmxxEntityService.findByXmbh(projectChangeDTO.getXmbh());
        PmsXmxxVO pmsXmxxVO = pmsXmxxDVMapStruct.toVO(dto);
        BeanUtils.copyProperties(pmsXmxxVO,projectChangeVO);
        projectChangeVO = projectChangeDVMapStruct.toVO(projectChangeDTO);

        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(projectChangeDTO.getXmbh());
        List<PmsFundsSourceVO> fundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
        List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(projectChangeDTO.getXmbh());
        List<PmsGroupMemberVO> groupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);


        ProjectChangeBillParam param = new ProjectChangeBillParam();
        param.setProjectChangeVO(projectChangeVO);
        param.setFundsSourceList(fundsSourceVOS);
        param.setGroupMemberList(groupMemberVOS);
        return Result.success(param);
    }


    /**
     * 根据项目编号查询项目信息
     * @param param 项目编号
     * @return 项目信息
     */
    @RequestMapping(value = "/update",method = {RequestMethod.POST})
    public Result<ProjectChangeBillParam> update(@RequestBody ProjectChangeBillParam param){
        ProjectChangeDTO projectChangeDTO = projectChangeEntityService.update(projectChangeDVMapStruct.toDTO(param.getProjectChangeVO()));
        projectFileChangeEntityService.delBydjbh(projectChangeDTO.getDjbh());
        List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), param.getProjectChangeVO().getXmbh(), null,null);
        projectFileChangeEntityService.insertList(attachmentVOS, projectChangeDTO.getDjbh());
        return findByXmbh(param.getProjectChangeVO().getXmbh());
    }
    /**
     * 根据项目编号查询项目信息
     * @param param 项目编号
     * @return 项目信息
     */
    @RequestMapping(value = "/delete",method = {RequestMethod.POST})
    public Result<ProjectChangeBillParam> delete(@RequestBody ProjectChangeBillParam param){
        projectChangeEntityService.deleteByDjbh(param.getProjectChangeVO().getDjbh());
        projectFileChangeEntityService.delBydjbh(param.getProjectChangeVO().getDjbh());
        return Result.success("删除成功");
    }
}
