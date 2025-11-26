package com.gg.grp.project.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.base.utils.UpdateAttachmentRelUtils;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.mapStruct.PmsFundsSourceDVMapStruct;
import com.gg.grp.project.mapStruct.PmsGroupMemberDVMapStruct;
import com.gg.grp.project.mapStruct.PmsXmxxDVMapStruct;
import com.gg.grp.project.mapStruct.PmsXmxxEDMapStruct;
import com.gg.grp.project.param.ProjectBillParam;
import com.gg.grp.project.service.PmsFundsSourceEntityService;
import com.gg.grp.project.service.PmsGroupMemberEntityService;
import com.gg.grp.project.service.PmsXmxxEntityService;
import com.gg.grp.project.service.PmsXmylxEntityService;
import com.gg.grp.project.vo.PmsFundsSourceVO;
import com.gg.grp.project.vo.PmsGroupMemberVO;
import com.gg.grp.project.vo.PmsXmxxVO;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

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
        PmsXmxxVO pmsXmxxVO = pmsXmxxDVMapStruct.toVO(dto);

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
        param.setPmsXmxxVO(pmsXmxxVO);
        param.setFundsSourceList(fundsSourceVOS);
        param.setGroupMemberList(groupMemberVOS);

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
            pmsXmxxEntityService.del(xmbh);
            pmsFundsSourceEntityService.del(xmbh);
            pmsGroupMemberEntityService.del(xmbh);
            return Result.success("删除成功");
        } catch (Exception e) {
            throw new GlobalException("系统异常，删除失败!");
        }
    }


}
