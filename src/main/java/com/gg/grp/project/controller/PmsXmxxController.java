package com.gg.grp.project.controller;

import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.model.vo.AttachmentVO;
import com.gg.grp.base.service.AttachmentService;
import com.gg.grp.base.utils.UpdateAttachmentRelUtils;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.mapStruct.PmsFundsSourceDVMapStruct;
import com.gg.grp.project.mapStruct.PmsGroupMemberDVMapStruct;
import com.gg.grp.project.mapStruct.PmsXmxxDVMapStruct;
import com.gg.grp.project.param.ProjectBillParam;
import com.gg.grp.project.service.*;
import com.gg.grp.project.vo.PmsFundsSourceVO;
import com.gg.grp.project.vo.PmsGroupMemberVO;
import com.gg.grp.project.vo.PmsXmxxVO;
import com.github.pagehelper.PageInfo;
import com.sun.org.apache.bcel.internal.generic.NEW;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 16:18
 * @description:
 * @version: v1.0
 */

@RestController
@RequestMapping("/project")
@Tag(name = "项目申报管理", description = "项目申报管理接口")
public class PmsXmxxController {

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
    private PmsXmylxEntityService pmsXmylxEntityService;
    @Autowired
    private AttachmentService attachmentService;
    @Autowired
    private ProjectChangeEntityService projectChangeEntityService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    /**
     * 保存项目信息
     * @param param 项目信息参数
     * @return 保存结果
     */
    @RequestMapping(value = "/save",method = {RequestMethod.POST})
    public Result<ProjectBillParam> saveOne(@RequestBody ProjectBillParam param){
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String newXmbh = "";
        Integer newXmlsh =0;
        List<PmsFundsSourceVO> fundsSourceList = param.getFundsSourceList();
        if (fundsSourceList.isEmpty()){
            throw new RuntimeException("请填写资金来源");
        }
        List<PmsFundsSourceDTO> fundsSourceDTOS = pmsFundsSourceDVMapStruct.toDTO(fundsSourceList);
        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = new ArrayList<>();
        if (param.getSblx()==1){
            newXmbh = param.getPmsXmxxVO().getXmbh();
            newXmlsh = param.getPmsXmxxVO().getXmlsh();
            pmsFundsSourceDTOS = pmsFundsSourceEntityService.updateList(fundsSourceDTOS, newXmlsh, newXmbh);
        }
       if (param.getSblx()==2){
           newXmbh = pmsXmxxEntityService.getNewXmbh(gsdm, kjnd);
           pmsFundsSourceDTOS = pmsFundsSourceEntityService.saveList(fundsSourceDTOS, newXmlsh, newXmbh);
       }
        List<PmsFundsSourceVO> fundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
        PmsXmxxDTO dto = pmsXmxxDVMapStruct.toDTO(param.getPmsXmxxVO());
        dto = pmsXmxxEntityService.saveOne(dto, newXmlsh, newXmbh);

//        List<PmsFundsSourceVO> fundsSourceList = param.getFundsSourceList();
//        if (fundsSourceList.isEmpty()){
//            throw new RuntimeException("请填写资金来源");
//        }
//        List<PmsFundsSourceDTO> fundsSourceDTOS = pmsFundsSourceDVMapStruct.toDTO(fundsSourceList);
//        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.saveList(fundsSourceDTOS, newXmlsh, newXmbh);
//        List<PmsFundsSourceVO> fundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);

        List<PmsGroupMemberVO> groupMemberList = param.getGroupMemberList();
        if (groupMemberList.isEmpty()){
            throw new RuntimeException("项目建设小组成员及分工");
        }
        List<PmsGroupMemberDTO> groupMemberDTOS = pmsGroupMemberDVMapStruct.toDTO(groupMemberList);
        List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.saveList(groupMemberDTOS, newXmlsh, newXmbh);
        List<PmsGroupMemberVO> groupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);

        if (param.getSblx()==2){
            UpdateAttachmentRelUtils.updateRel(BillnoType.PMS, newXmbh);
        }
        pmsXmylxEntityService.updateSbzt(newXmbh, "已申报");
        List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), newXmbh, null,null);
        // 初始化标识字段为false
        boolean sfscsbs = false;
        boolean sfscjsfa = false;
        // 使用或逻辑设置标识字段，避免后续遍历覆盖之前的结果
        for (AttachmentVO model : attachmentVOS){
            if ("申报书".equals(model.getLevelTwoType())) {
                sfscsbs = true ;
            }
            if ("建设方案".equals(model.getLevelTwoType())) {
                sfscjsfa = true;
            }
        }
        dto.setSfscjsfa(sfscjsfa);
        dto.setSfscsbs(sfscsbs);
        PmsXmxxDTO pmsXmxxDTO = pmsXmxxEntityService.updateOne(dto, newXmbh);
        PmsXmxxVO pmsXmxxVO = pmsXmxxDVMapStruct.toVO(pmsXmxxDTO);

        param.setPmsXmxxVO(pmsXmxxVO);
        param.setFundsSourceList(fundsSourceVOS);
        param.setGroupMemberList(groupMemberVOS);

        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.PMS,
                BillEventType.PMSSAVE, pmsXmxxDTO.getId()
                , pmsXmxxDTO.getXmbh(), pmsXmxxDTO.getXmbh(), pmsXmxxDTO.getId(),null);
        //默认为1 ，如果扩展的项目过程可以跳过部分，请求该此部分
        Long configId = Optional.ofNullable(param.getPmsXmxxVO().getConfigId()).orElse(1L);
        billCommonEvent.addExtention("configId",configId);
        applicationEventPublisher.publishEvent(billCommonEvent);

        return Result.success(param);
    }

    /**
     * 根据项目编号查询项目信息
     * @param xmbh 项目编号
     * @return 项目信息
     */
    @RequestMapping(value = "/findByXmbh",method = {RequestMethod.POST})
    public Result<ProjectBillParam> findByXmbh(String xmbh){
        PmsXmxxDTO dto = pmsXmxxEntityService.findByXmbh(xmbh);
        PmsXmxxVO pmsXmxxVO = pmsXmxxDVMapStruct.toVO(dto);

        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(xmbh);
        List<PmsFundsSourceVO> fundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);

        List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(xmbh);
        List<PmsGroupMemberVO> groupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);

        ProjectBillParam param = new ProjectBillParam();
        param.setPmsXmxxVO(pmsXmxxVO);
        param.setFundsSourceList(fundsSourceVOS);
        param.setGroupMemberList(groupMemberVOS);
        return Result.success(param);

    }

    /**
     * 修改项目信息
     * @param param 项目信息参数
     * @return 修改结果
     */
    @RequestMapping(value = "/update",method = {RequestMethod.POST})
    public Result<ProjectBillParam> updateOne(@RequestBody ProjectBillParam param){
        PmsXmxxDTO dto = pmsXmxxDVMapStruct.toDTO(param.getPmsXmxxVO());
        List<AttachmentVO> attachmentVOS = attachmentService.queryAttachmentsByBill(BillnoType.PMS.getModCode(), param.getPmsXmxxVO().getXmbh(), null,null);
        // 初始化标识字段为false
        boolean sfscsbs = false;
        boolean sfscjsfa = false;
        // 使用或逻辑设置标识字段，避免后续遍历覆盖之前的结果
        for (AttachmentVO model : attachmentVOS){
            if ("申报书".equals(model.getLevelTwoType())) {
                sfscsbs = true ;
            }
            if ("建设方案".equals(model.getLevelTwoType())) {
                sfscjsfa = true;
            }
        }
        dto.setSfscjsfa(sfscjsfa);
        dto.setSfscsbs(sfscsbs);
        dto = pmsXmxxEntityService.updateOne(dto, param.getPmsXmxxVO().getXmbh());
        PmsXmxxVO pmsXmxxVO = pmsXmxxDVMapStruct.toVO(dto);
        param.setPmsXmxxVO(pmsXmxxVO);

        List<PmsFundsSourceDTO> fundsSourceDTOS = pmsFundsSourceDVMapStruct.toDTO(param.getFundsSourceList());
        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.updateList(fundsSourceDTOS, param.getPmsXmxxVO().getXmlsh(), param.getPmsXmxxVO().getXmbh());
        List<PmsFundsSourceVO> fundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
        param.setFundsSourceList(fundsSourceVOS);

        UpdateAttachmentRelUtils.updateRel(BillnoType.PMS, param.getPmsXmxxVO().getXmbh());
        List<PmsGroupMemberDTO> groupMemberDTOS = pmsGroupMemberDVMapStruct.toDTO(param.getGroupMemberList());
        List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.updateList(groupMemberDTOS, param.getPmsXmxxVO().getXmlsh(), param.getPmsXmxxVO().getXmbh());
        List<PmsGroupMemberVO> groupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);
        param.setGroupMemberList(groupMemberVOS);

        return Result.success(param);
    }

    /**
     * 删除项目信息
     * @param xmbh 项目编号
     * @return 删除结果
     */
    @RequestMapping(value = "/delete",method = {RequestMethod.POST})
    public Result<ProjectBillParam> deleteOne(String xmbh){
        try {
            PmsXmxxDTO pmsXmxxDTO = pmsXmxxEntityService.findByXmbh(xmbh);
            pmsXmxxEntityService.del(xmbh);
            pmsFundsSourceEntityService.del(xmbh);
            pmsGroupMemberEntityService.del(xmbh);
            BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.PMS,
                    BillEventType.COMMONDELETE, pmsXmxxDTO.getId()
                    , pmsXmxxDTO.getXmbh(), pmsXmxxDTO.getXmbh(), pmsXmxxDTO.getId(),null);
            //默认为1 ，如果扩展的项目过程可以跳过部分，请求该此部分
            applicationEventPublisher.publishEvent(billCommonEvent);

            return Result.success("删除成功");
        } catch (Exception e) {
            throw new GlobalException("系统异常，删除失败!");
        }
    }

    /**
     * 根据流程状态查询项目信息
     *lczt 2 ---》查询待论证的项目
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "queryXmxxByLczt/{lczt}",method = RequestMethod.POST)
    @SuppressWarnings("unchecked")
    public Result<PageInfo<PmsXmxxVO>> queryXmxxByLczt(@PathVariable Integer lczt, @RequestBody QueryCheckParam param){
        PageInfo pageInfo = pmsXmxxEntityService.queryXmxxByLczt(lczt,param);
        pageInfo.setList(pmsXmxxDVMapStruct.toVO(pageInfo.getList()));
        return Result.success(pageInfo);
    }


    /**
     * 查询待论证的项目列表
     * @param dto 查询参数
     * @return 项目列表
     */
    @Operation(summary = "分页查询待论证的项目列表")
    @PostMapping("/queryDlzList")
    public Result<PageInfo<PmsXmxxVO>> queryDlzList(@RequestBody QueryCheckParam dto) {
        PageInfo<PmsXmxxDTO> page = pmsXmxxEntityService.queryDlzList(dto);
        PageInfo<PmsXmxxVO> VOPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(page, VOPageInfo);
        VOPageInfo.setList(pmsXmxxDVMapStruct.toVO(page.getList()));
        return Result.success(VOPageInfo);
    }


}
