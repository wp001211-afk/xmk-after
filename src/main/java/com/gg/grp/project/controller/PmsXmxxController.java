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
import com.gg.grp.project.dto.*;
import com.gg.grp.project.mapStruct.*;
import com.gg.grp.project.param.ProjectBillParam;
import com.gg.grp.project.service.*;
import com.gg.grp.project.vo.*;
import com.gg.grp.system.annotation.Log;
import com.gg.grp.system.enums.BusinessType;
import com.github.pagehelper.PageInfo;
import com.sun.org.apache.bcel.internal.generic.NEW;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * @author: WangPeng
 * @createTime: 2025/11/12 16:18
 * @description:
 * @version: v1.0
 */

@RestController
@RequestMapping("/project")
@RequiredArgsConstructor
@Tag(name = "项目申报管理", description = "项目申报管理接口")
public class PmsXmxxController {

    private final PmsXmxxEntityService pmsXmxxEntityService;
    private final PmsFundsSourceEntityService pmsFundsSourceEntityService;
    private final PmsGroupMemberEntityService pmsGroupMemberEntityService;
    private final PmsXmxxDVMapStruct pmsXmxxDVMapStruct;
    private final PmsFundsSourceDVMapStruct pmsFundsSourceDVMapStruct;
    private final PmsGroupMemberDVMapStruct pmsGroupMemberDVMapStruct;
    private final PmsXmylxEntityService pmsXmylxEntityService;
    private final AttachmentService attachmentService;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final PmsCsyjmxEntityService pmsCsyjmxEntityService;
    private final PmsCsyjDVMapStruct pmsCsyjDVMapStruct;
    private final PmsNdjxEntityService pmsNdjxEntityService;
    private final PmsNdJxDVMaPStruct pmsNdJxDVMaPStruct;
    private final PmsXmjxzbEntityService pmsXmjxzbEntityService;
    private final PmsXmjxzbDVMapStruct pmsXmjxzbDVMapStruct;
    /**
     * 保存项目信息
     * @param param 项目信息参数
     * @return 保存结果
     */
    @RequestMapping(value = "/save",method = {RequestMethod.POST})
    @Log(title = "保存项目申报", businessType = BusinessType.INSERT)
    public Result<ProjectBillParam> saveOne(@RequestBody ProjectBillParam param){
        String gsdm = LoginInfo.getCurrCorpCode();
        String kjnd = LoginInfo.getCurrAccountantYear();
        String newXmbh = "";
        Integer newXmlsh =0;
        List<PmsFundsSourceVO> fundsSourceList = param.getFundsSourceList();
//        if (fundsSourceList.isEmpty()){
//            throw new RuntimeException("请填写资金来源");
//        }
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

        List<PmsCsyjVO> csyjList = param.getCsyjList();
        List<PmsCsyjVO> csyjVOS = null;
        if (!Objects.isNull(csyjList)||!csyjList.isEmpty()){
            List<PmsCsyjDTO> csyjDTOS = pmsCsyjDVMapStruct.toDTO(csyjList);
            List<PmsCsyjDTO> pmsCsyjDTOS = pmsCsyjmxEntityService.insertList(csyjDTOS, newXmbh);
             csyjVOS = pmsCsyjDVMapStruct.toVO(pmsCsyjDTOS);
        }

        PmsNdjxVO ndjxVO = param.getNdjxVO();
        PmsNdJxDTO ndjxDTO = pmsNdJxDVMaPStruct.toDTO(ndjxVO);
        PmsNdJxDTO pmsNdjxDTO = pmsNdjxEntityService.saveOne(ndjxDTO, newXmbh);
        PmsNdjxVO pmsNdjxVO = pmsNdJxDVMaPStruct.toVO(pmsNdjxDTO);

        List<PmsXmjxzbVO> xmjxzbList = param.getXmjxzbList();
        if (Objects.isNull(xmjxzbList)||xmjxzbList.isEmpty()){
            throw new RuntimeException("请填写项目绩效指标");
        }
        List<PmsXmjxzbDTO> xmjxzbDTOS = pmsXmjxzbDVMapStruct.toDTO(xmjxzbList);
        List<PmsXmjxzbDTO> pmsXmjxzbDTOS = pmsXmjxzbEntityService.insertList(xmjxzbDTOS, newXmbh);
        List<PmsXmjxzbVO> xmjxzbVOS = pmsXmjxzbDVMapStruct.toVO(pmsXmjxzbDTOS);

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
        param.setCsyjList(csyjVOS);
        param.setNdjxVO(pmsNdjxVO);
        param.setXmjxzbList(xmjxzbVOS);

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

        List<PmsCsyjDTO> pmsCsyjDTOS = pmsCsyjmxEntityService.findByDjbh(xmbh);
        List<PmsCsyjVO> csyjVOS = pmsCsyjDVMapStruct.toVO(pmsCsyjDTOS);

        PmsNdJxDTO pmsNdjxDTO = pmsNdjxEntityService.findByDjbh(xmbh);
        PmsNdjxVO pmsNdjxVO = pmsNdJxDVMaPStruct.toVO(pmsNdjxDTO);

        List<PmsXmjxzbDTO> pmsXmjxzbDTOS = pmsXmjxzbEntityService.findByDjbh(xmbh);
        List<PmsXmjxzbVO> xmjxzbVOS = pmsXmjxzbDVMapStruct.toVO(pmsXmjxzbDTOS);


        ProjectBillParam param = new ProjectBillParam();
        param.setPmsXmxxVO(pmsXmxxVO);
        param.setFundsSourceList(fundsSourceVOS);
        param.setGroupMemberList(groupMemberVOS);
        param.setCsyjList(csyjVOS==null?new ArrayList<PmsCsyjVO>():csyjVOS);
        param.setNdjxVO(pmsNdjxVO==null?new PmsNdjxVO():pmsNdjxVO);
        param.setXmjxzbList(xmjxzbVOS==null?new ArrayList<PmsXmjxzbVO>():xmjxzbVOS);
        return Result.success(param);

    }

    /**
     * 修改项目信息
     * @param param 项目信息参数
     * @return 修改结果
     */
    @RequestMapping(value = "/update",method = {RequestMethod.POST})
    @Log(title = "更新项目", businessType = BusinessType.UPDATE)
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

        List<PmsCsyjDTO> csyjDTOS = pmsCsyjDVMapStruct.toDTO(param.getCsyjList());
        List<PmsCsyjDTO> pmsCsyjDTOS = pmsCsyjmxEntityService.updateList(csyjDTOS, param.getPmsXmxxVO().getXmbh());
        List<PmsCsyjVO> csyjVOS = pmsCsyjDVMapStruct.toVO(pmsCsyjDTOS);
        param.setCsyjList(csyjVOS);

        PmsNdJxDTO pmsNdjxDTO = pmsNdJxDVMaPStruct.toDTO(param.getNdjxVO());
        pmsNdjxDTO = pmsNdjxEntityService.updateOne(pmsNdjxDTO, param.getPmsXmxxVO().getXmbh());
        PmsNdjxVO pmsNdjxVO = pmsNdJxDVMaPStruct.toVO(pmsNdjxDTO);
        param.setNdjxVO(pmsNdjxVO);

        List<PmsXmjxzbDTO> xmjxzbDTOS = pmsXmjxzbDVMapStruct.toDTO(param.getXmjxzbList());
        List<PmsXmjxzbDTO> pmsXmjxzbDTOS = pmsXmjxzbEntityService.updateList(xmjxzbDTOS, param.getPmsXmxxVO().getXmbh());
        List<PmsXmjxzbVO> xmjxzbVOS = pmsXmjxzbDVMapStruct.toVO(pmsXmjxzbDTOS);
        param.setXmjxzbList(xmjxzbVOS);

        return Result.success(param);
    }

    /**
     * 删除项目信息
     * @param xmbh 项目编号
     * @return 删除结果
     */
    @RequestMapping(value = "/delete",method = {RequestMethod.POST})
    @Log(title = "删除项目", businessType = BusinessType.DELETE)
    public Result<ProjectBillParam> deleteOne(String xmbh){
        try {
            PmsXmxxDTO pmsXmxxDTO = pmsXmxxEntityService.findByXmbh(xmbh);
            pmsXmxxEntityService.del(xmbh);
            pmsFundsSourceEntityService.del(xmbh);
            pmsGroupMemberEntityService.del(xmbh);
            pmsCsyjmxEntityService.del(xmbh);
            pmsNdjxEntityService.del(xmbh);
            pmsXmjxzbEntityService.del(xmbh);
            BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.PMS,
                    BillEventType.COMMONDELETE, pmsXmxxDTO.getId()
                    , pmsXmxxDTO.getXmbh(), pmsXmxxDTO.getXmbh(), pmsXmxxDTO.getId(),null);
            //默认为1 ，如果扩展的项目过程可以跳过部分，请求该此部分
            applicationEventPublisher.publishEvent(billCommonEvent);

            return Result.success("删除成功");
        } catch (Exception e) {
            e.printStackTrace();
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
        PageInfo<PmsXmxxDTO> dtoPageInfo = pmsXmxxEntityService.queryXmxxByLczt(lczt,param);
        PageInfo<PmsXmxxVO> voPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(dtoPageInfo, voPageInfo);
        voPageInfo.setList(pmsXmxxDVMapStruct.toVO(dtoPageInfo.getList()));
        return Result.success(voPageInfo);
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

    /**
     * 查询储备库的项目列表
     * @param dto 查询参数
     * @return 项目列表
     */
    @Operation(summary = "分页查询储备库的项目列表")
    @PostMapping("/queryReserveList")
    public Result<PageInfo<PmsXmxxVO>> queryReserveList(@RequestBody QueryCheckParam dto) {
        PageInfo<PmsXmxxDTO> page = pmsXmxxEntityService.queryReserveList(dto);
        PageInfo<PmsXmxxVO> VOPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(page, VOPageInfo);
        VOPageInfo.setList(pmsXmxxDVMapStruct.toVO(page.getList()));
        return Result.success(VOPageInfo);
    }

    /**
     * 查询立项库的项目列表
     * @param dto 查询参数 Establish a project library
     * @return 项目列表
     */
    @Operation(summary = "分页查询立项库项目列表")
    @PostMapping("/queryEstablishList")
    public Result<PageInfo<PmsXmxxVO>> queryEstablishList(@RequestBody QueryCheckParam dto) {
        PageInfo<PmsXmxxDTO> page = pmsXmxxEntityService.queryEstablishList(dto);
        PageInfo<PmsXmxxVO> VOPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(page, VOPageInfo);
        VOPageInfo.setList(pmsXmxxDVMapStruct.toVO(page.getList()));
        return Result.success(VOPageInfo);
    }

    /**
     * 查询执行库的项目列表
     * @param dto 查询参数 Establish a project library
     * @return 项目列表
     */
    @Operation(summary = "分页查询执行库的项目列表")
    @PostMapping("/queryExecutionList")
    public Result<PageInfo<PmsXmxxVO>> queryExecutionList(@RequestBody QueryCheckParam dto) {
        PageInfo<PmsXmxxDTO> page = pmsXmxxEntityService.queryExecutionList(dto);
        PageInfo<PmsXmxxVO> VOPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(page, VOPageInfo);
        VOPageInfo.setList(pmsXmxxDVMapStruct.toVO(page.getList()));
        return Result.success(VOPageInfo);
    }

    /**
     * 查询完结库的项目列表
     * @param dto 查询参数
     * @return 项目列表
     */
    @Operation(summary = "分页查询完结库的项目列表")
    @PostMapping("/queryDoneList")
    public Result<PageInfo<PmsXmxxVO>> queryDoneList(@RequestBody QueryCheckParam dto) {
        PageInfo<PmsXmxxDTO> page = pmsXmxxEntityService.queryDoneList(dto);
        PageInfo<PmsXmxxVO> VOPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(page, VOPageInfo);
        VOPageInfo.setList(pmsXmxxDVMapStruct.toVO(page.getList()));
        return Result.success(VOPageInfo);
    }

}
