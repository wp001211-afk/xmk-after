package com.gg.grp.project.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.project.dto.*;
import com.gg.grp.project.mapStruct.*;
import com.gg.grp.project.model.ProjectChangeEntity;
import com.gg.grp.project.param.ProjectBillParam;
import com.gg.grp.project.param.ProjectChangeBillParam;
import com.gg.grp.project.param.ProjectPreQueryParams;
import com.gg.grp.project.service.*;
import com.gg.grp.project.vo.*;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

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
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    @Autowired
    private  PmsCsyjmxEntityService pmsCsyjmxEntityService;
    @Autowired
    private  PmsCsyjDVMapStruct pmsCsyjDVMapStruct;
    @Autowired
    private  PmsNdjxEntityService pmsNdjxEntityService;
    @Autowired
    private  PmsNdJxDVMaPStruct pmsNdJxDVMaPStruct;
    @Autowired
    private  PmsXmjxzbEntityService pmsXmjxzbEntityService;
    @Autowired
    private  PmsXmjxzbDVMapStruct pmsXmjxzbDVMapStruct;

    /**
     * 查询待修订的项目列表
     * @param params 项目信息
     * @return 项目信息
     */
    @RequestMapping(value = "/queryList",method = {RequestMethod.POST})
    public Result<Object> queryDxdList(@RequestBody ProjectPreQueryParams params){
        PageInfo<DxdProjectVO> pageInfo = projectChangeEntityService.queryDxdList(params);
        return Result.success(pageInfo);
    }


    /**
     * 保存修订项目信息
     * @param projectChangeBillParam 项目信息
     * @return 项目信息
     */
    @RequestMapping(value = "/save",method = {RequestMethod.POST})
    public Result<ProjectChangeBillParam> save(@RequestBody ProjectChangeBillParam projectChangeBillParam){
        ProjectChangeDTO projectChangeDTO = projectChangeDVMapStruct.toDTO(projectChangeBillParam.getProjectChangeVO());
        ProjectChangeDTO cahngedto = projectChangeEntityService.insert(projectChangeDTO);

//        List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), projectChangeBillParam.getProjectChangeVO().getXmbh(), null,null);
//        projectFileChangeEntityService.insertList(attachmentVOS, cahngedto.getDjbh());

//        ProjectChangeVO projectChangeVO = new ProjectChangeVO();
        ProjectChangeVO projectChangeVO = projectChangeDVMapStruct.toVO(cahngedto);
        PmsXmxxDTO dto = pmsXmxxEntityService.findByXmbh(projectChangeDTO.getXmbh());
        BeanUtils.copyProperties(dto,cahngedto);
        projectChangeVO.setShzt(cahngedto.getShzt());
        projectChangeVO.setState(String.valueOf(cahngedto.getShzt()));
//        projectChangeVO = projectChangeDVMapStruct.toVO(cahngedto);

        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(projectChangeDTO.getXmbh());
        List<PmsFundsSourceVO> fundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
        List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(projectChangeDTO.getXmbh());
        List<PmsGroupMemberVO> groupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);

        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.PCB,
                BillEventType.PCBSAVE, Long.valueOf(projectChangeDTO.getId())
                , projectChangeDTO.getDjbh(), projectChangeDTO.getXmbh(), null,DocumentStatus.XDJD.getModeCode());
        applicationEventPublisher.publishEvent(billCommonEvent);


        ProjectChangeBillParam param = new ProjectChangeBillParam();
        param.setProjectChangeVO(projectChangeVO);
        param.setFundsSourceList(fundsSourceVOS);
        param.setGroupMemberList(groupMemberVOS);
        return Result.success(param);

    }
    /**
     * 根据单据编号查询项目信息
     * @param djbh 单据编号
     * @return 项目信息
     */
    @RequestMapping(value = "/findByDJBH",method = {RequestMethod.POST})
    public Result<ProjectChangeBillParam> findByDjbh(String djbh){
        ProjectChangeDTO projectChangeDTO = projectChangeEntityService.selectByDjbh(djbh);
        ProjectChangeVO projectChangeVO = projectChangeDVMapStruct.toVO(projectChangeDTO);

        PmsXmxxDTO dto = pmsXmxxEntityService.findByXmbh(projectChangeDTO.getXmbh());
        PmsXmxxVO pmsXmxxVO = pmsXmxxDVMapStruct.toVO(dto);

        BeanUtils.copyProperties(pmsXmxxVO,projectChangeVO);
        projectChangeVO.setShzt(projectChangeDTO.getShzt());
        projectChangeVO.setState(String.valueOf(projectChangeDTO.getShzt()));
        projectChangeVO.setDjbh(projectChangeDTO.getDjbh());
        projectChangeVO.setXmjj(pmsXmxxVO.getXmjj());

        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(projectChangeDTO.getXmbh());
        List<PmsFundsSourceVO> fundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
        List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(projectChangeDTO.getXmbh());
        List<PmsGroupMemberVO> groupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);

        ProjectChangeBillParam param = new ProjectChangeBillParam();
        param.setProjectChangeVO(projectChangeVO);
        param.setFundsSourceList(fundsSourceVOS);
        param.setGroupMemberList(groupMemberVOS);

        //新添加测算依据等
        String xmbh = projectChangeDTO.getXmbh();

        List<PmsCsyjDTO> pmsCsyjDTOS = pmsCsyjmxEntityService.findByDjbh(xmbh);
        List<PmsCsyjVO> csyjVOS = pmsCsyjDVMapStruct.toVO(pmsCsyjDTOS);

        PmsNdJxDTO pmsNdjxDTO = pmsNdjxEntityService.findByDjbh(xmbh);
        PmsNdjxVO pmsNdjxVO = pmsNdJxDVMaPStruct.toVO(pmsNdjxDTO);

        List<PmsXmjxzbDTO> pmsXmjxzbDTOS = pmsXmjxzbEntityService.findByDjbh(xmbh);
        List<PmsXmjxzbVO> xmjxzbVOS = pmsXmjxzbDVMapStruct.toVO(pmsXmjxzbDTOS);

        param.setCsyjList(csyjVOS==null?new ArrayList<PmsCsyjVO>():csyjVOS);
        param.setNdjxVO(pmsNdjxVO==null?new PmsNdjxVO():pmsNdjxVO);
        param.setXmjxzbList(xmjxzbVOS==null?new ArrayList<PmsXmjxzbVO>():xmjxzbVOS);

        return Result.success(param);
    }


    /**
     * 修改项目修订信息
     * @param param 项目编号
     * @return 项目信息
     */
    @RequestMapping(value = "/update",method = {RequestMethod.POST})
    public Result<ProjectChangeBillParam> update(@RequestBody ProjectChangeBillParam param){
        ProjectChangeDTO projectChangeDTO = projectChangeEntityService.update(projectChangeDVMapStruct.toDTO(param.getProjectChangeVO()));
//        projectFileChangeEntityService.delBydjbh(projectChangeDTO.getDjbh());
//        List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), param.getProjectChangeVO().getXmbh(), null,null);
//        projectFileChangeEntityService.insertList(attachmentVOS, projectChangeDTO.getDjbh());

        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.PCB,
                BillEventType.PCBSAVE, Long.valueOf(projectChangeDTO.getId())
                , projectChangeDTO.getDjbh(), projectChangeDTO.getXmbh(), null,DocumentStatus.XDJD.getModeCode());
        applicationEventPublisher.publishEvent(billCommonEvent);

        return findByDjbh(param.getProjectChangeVO().getDjbh());
    }
    /**
     * 删除项目修订信息
     * @param djbh 项目编号
     * @return 项目信息
     */
    @RequestMapping(value = "/delete",method = {RequestMethod.POST})
    public Result<ProjectChangeBillParam> delete( String  djbh){

        Optional.ofNullable(projectChangeEntityService.selectByDjbh(djbh)).ifPresent(item->{
            //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
            BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.PCB,
                    BillEventType.COMMONDELETE,Long.valueOf(item.getId())
                    , item.getDjbh(),item.getXmbh(), null,DocumentStatus.PCB.getModeCode());
            applicationEventPublisher.publishEvent(billCommonEvent);
        });
        projectChangeEntityService.deleteByDjbh(djbh);
        projectFileChangeEntityService.delBydjbh(djbh);
        return Result.success("删除成功");
    }
}
