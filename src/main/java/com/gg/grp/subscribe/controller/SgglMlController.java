package com.gg.grp.subscribe.controller;

import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.mapStruct.LzglXmxxDVMapStruct;
import com.gg.grp.argument.model.LzglXmxxEntity;
import com.gg.grp.argument.service.LzglXmxxEntityService;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.budget.dto.YssqZjysmxDTO;
import com.gg.grp.budget.mapStruct.YssqZjysmxDVMapStrcut;
import com.gg.grp.budget.service.YssqZjysmxEntityService;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.procurement.model.dto.ConfirmationNoticeDTO;
import com.gg.grp.procurement.model.vo.ConfirmationNoticeVO;
import com.gg.grp.project.dto.*;
import com.gg.grp.project.mapStruct.*;
import com.gg.grp.project.param.ProjectBillParam;
import com.gg.grp.project.service.*;
import com.gg.grp.project.vo.*;
import com.gg.grp.subscribe.dto.SgProcurementInformationDTO;
import com.gg.grp.subscribe.dto.SgZjysmxDTO;
import com.gg.grp.subscribe.dto.SgglMlDTO;
import com.gg.grp.subscribe.mapStrust.SgProcurementInformationDVMapStruct;
import com.gg.grp.subscribe.mapStrust.SgZjysmxDVMapStrcut;
import com.gg.grp.subscribe.mapStrust.SgglMlDVMapStruct;
import com.gg.grp.subscribe.mapStrust.YssqZjysmxDToSgZjysmxVMapStruct;
import com.gg.grp.subscribe.param.SubscribeBillParam;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.gg.grp.subscribe.service.SgProcurementInformationEntityService;
import com.gg.grp.subscribe.service.SgZjysmxEntityService;
import com.gg.grp.subscribe.service.SgglMlEntityService;
import com.gg.grp.subscribe.vo.SgProcurementInformationVO;
import com.gg.grp.subscribe.vo.SgZjysmxVO;
import com.gg.grp.subscribe.vo.SgglMlVO;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * @author: WangPeng
 * @createTime: 2025/12/10 14:00
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/subscribe")
@Tag(name = "申购管理", description = "申购管理接口")
@RequiredArgsConstructor
public class SgglMlController {

    private final SgglMlEntityService sgglMlEntityService;
    private final SgProcurementInformationEntityService sgProcurementInformationEntityService;
    private final SgZjysmxEntityService sgZjysmxEntityService;
    private final SgglMlDVMapStruct sgglMlDVMapStruct;
    private final SgProcurementInformationDVMapStruct sgProcurementInformationDVMapStruct;
    private final SgZjysmxDVMapStrcut sgZjysmxDVMapStrcut;
    private final PmsXmxxEntityService pmsXmxxEntityService;
    private final PmsXmxxDVMapStruct pmsXmxxDVMapStruct;
    private final LzglXmxxEntityService lzglXmxxEntityService;
    private final PmsFundsSourceEntityService pmsFundsSourceEntityService;
    private final PmsGroupMemberEntityService pmsGroupMemberEntityService;
    private final PmsFundsSourceDVMapStruct pmsFundsSourceDVMapStruct;
    private final PmsGroupMemberDVMapStruct pmsGroupMemberDVMapStruct;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final PmsCsyjmxEntityService pmsCsyjmxEntityService;
    private final PmsCsyjDVMapStruct pmsCsyjDVMapStruct;
    private final PmsNdjxEntityService pmsNdjxEntityService;
    private final PmsNdJxDVMaPStruct pmsNdJxDVMaPStruct;
    private final PmsXmjxzbEntityService pmsXmjxzbEntityService;
    private final PmsXmjxzbDVMapStruct pmsXmjxzbDVMapStruct;
    private final YssqZjysmxEntityService yssqZjysmxEntityService;
    private final YssqZjysmxDToSgZjysmxVMapStruct yssqZjysmxDToSgZjysmxVMapStruct;


//    /**
//     * 根据项目编号查询项目详情
//     * @param xmbh 项目编号
//     * @return 申购管理详情
//     */
//    @Schema(description = "根据项目编号查询项目详情")
//    @RequestMapping(value = "/queryDetails",method = {RequestMethod.POST})
//    public Result<SubscribeBillParam> queryDetails(String xmbh) {
//        SgglMlDTO sgglMlDTO = sgglMlEntityService.findByXmbh(xmbh);
//
//        if (sgglMlDTO == null) {
//            SgglMlVO returnSgglMlVO = new SgglMlVO();
//            //查询项目项目信息补充表头信息
//            PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(xmbh);
//            PmsXmxxVO xmxxVO = pmsXmxxDVMapStruct.toVO(xmxxDTO);
//            BeanUtils.copyProperties(xmxxVO, returnSgglMlVO);
//            //查询论证阶段补充的项目信息
//            LzglXmxxDTO  lzglXmxxDTO = lzglXmxxEntityService.findByXmbh(xmbh);
//            returnSgglMlVO.setIsdwhsd(lzglXmxxDTO.isIsdwhsd());
//            returnSgglMlVO.setIsYbghsd(lzglXmxxDTO.isYbghsd());
//            returnSgglMlVO.setShzt(1);
//            returnSgglMlVO.setState("1");
//            List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(xmbh);
//            List<PmsFundsSourceVO> returnFundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
//            List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(xmbh);
//            List<PmsGroupMemberVO> returnGroupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);
//
//            SubscribeBillParam param = new SubscribeBillParam();
//            param.setSgglMlVO(returnSgglMlVO);
//            param.setFundsSourceList(returnFundsSourceVOS);
//            param.setGroupMemberList(returnGroupMemberVOS);
//            return Result.success( param);
//        }else {
//            SgglMlVO returnSgglMlVO = sgglMlDVMapStruct.toVO(sgglMlDTO);
//
//            //查询项目项目信息补充表头信息
//            PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(sgglMlDTO.getXmbh());
//            PmsXmxxVO xmxxVO = pmsXmxxDVMapStruct.toVO(xmxxDTO);
//
//            BeanUtils.copyProperties(xmxxVO, returnSgglMlVO);
//            //查询论证阶段补充的项目信息
//            LzglXmxxDTO  lzglXmxxDTO = lzglXmxxEntityService.findByXmbh(sgglMlDTO.getXmbh());
//            returnSgglMlVO.setIsdwhsd(lzglXmxxDTO.isIsdwhsd());
//            returnSgglMlVO.setIsYbghsd(lzglXmxxDTO.isYbghsd());
//            returnSgglMlVO.setShzt(sgglMlDTO.getShzt());
//            returnSgglMlVO.setState(String.valueOf(sgglMlDTO.getShzt()));
//
//
//            List<SgProcurementInformationDTO> sgProcurementInformationDTOS = sgProcurementInformationEntityService.findByDjbh(sgglMlDTO.getDjbh());
//            List<SgProcurementInformationVO> returnSgProcurementInformationVOList = sgProcurementInformationDVMapStruct.toVO(sgProcurementInformationDTOS);
//
//            List<SgZjysmxDTO> sgZjysmxDTOS = sgZjysmxEntityService.findByDjbh(sgglMlDTO.getDjbh());
//            List<SgZjysmxVO> returnSgZjysmxVOList = sgZjysmxDVMapStrcut.toVO(sgZjysmxDTOS);
//
//            List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(sgglMlDTO.getXmbh());
//            List<PmsFundsSourceVO> returnFundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
//            List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(sgglMlDTO.getXmbh());
//            List<PmsGroupMemberVO> returnGroupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);
//
//            SubscribeBillParam param = new SubscribeBillParam();
//            param.setSgglMlVO(returnSgglMlVO);
//            param.setSgProcurementInformationVOList(returnSgProcurementInformationVOList);
//            param.setSgZjysmxVOList(returnSgZjysmxVOList);
//            param.setFundsSourceList(returnFundsSourceVOS);
//            param.setGroupMemberList(returnGroupMemberVOS);
//            return Result.success( param);
//        }
//    }

    /**
     * 根据项目编号查询项目详情
     * @param xmbh 项目编号
     * @return 申购管理详情
     */
    @Schema(description = "根据项目编号查询项目详情")
    @RequestMapping(value = "/queryDetails", method = {RequestMethod.POST})
    public Result<SubscribeBillParam> queryDetails(String xmbh) {
        SgglMlDTO sgglMlDTO = sgglMlEntityService.findByXmbh(xmbh);

        if (sgglMlDTO == null) {
            SgglMlVO sgglMlVO = new SgglMlVO();
            sgglMlVO.setXmbh(xmbh);
            return Result.success(assembleSubscribeBillParam(null, sgglMlVO));
        } else {
            return Result.success(assembleSubscribeBillParam(sgglMlDTO, null));
        }
    }

    /**
     * 根据单据编号查询项目申购单详情
     * @param djbh 单据编号
     * @return 申购单据详情信息
     */
    @Schema(description = "根据单据编号查询项目申购单详情")
    @RequestMapping(value = "/queryDetailsByDjbh", method = {RequestMethod.POST})
    public Result<SubscribeBillParam> queryDetailsByDjbh(String djbh) {
        SgglMlDTO sgglMlDTO = sgglMlEntityService.findByDjbh(djbh);
            return Result.success(assembleSubscribeBillParam(sgglMlDTO, null));
    }

    /**
     * 组装申购管理详情数据
     * @param sgglMlDTO 申购管理主表数据
     * @param sgglMlVO 申购管理VO对象
     * @return 封装完整的申购管理VO对象
     */
    private SgglMlVO assembleSgglDetailData(SgglMlDTO sgglMlDTO, SgglMlVO sgglMlVO) {
        // 查询项目项目信息补充表头信息
        PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(sgglMlDTO != null ? sgglMlDTO.getXmbh() : sgglMlVO.getXmbh());
        PmsXmxxVO xmxxVO = pmsXmxxDVMapStruct.toVO(xmxxDTO);
//

        SgglMlVO resultVO =  sgglMlVO != null ? sgglMlVO :sgglMlDVMapStruct.toVO(sgglMlDTO);
        if (xmxxVO != null) {
            BeanUtils.copyProperties(xmxxVO, resultVO);
        }

        // 查询论证阶段补充的项目信息
        LzglXmxxDTO lzglXmxxDTO1 = lzglXmxxEntityService.findByXmbh(resultVO.getXmbh(),203);
        LzglXmxxDTO lzglXmxxDTO2 = lzglXmxxEntityService.findByXmbh(resultVO.getXmbh(),204);
        if (lzglXmxxDTO2 != null) {
            resultVO.setIsdwhsd(lzglXmxxDTO2.isIsdwhsd());
        }
        if (lzglXmxxDTO1 != null) {
            resultVO.setIsYbghsd(lzglXmxxDTO1.isYbghsd());
        }
        if (xmxxDTO != null) {
            resultVO.setXmjj(xmxxDTO.getXmjj());
        }
        if (sgglMlDTO != null) {
            resultVO.setDjbh(sgglMlDTO.getDjbh());
            resultVO.setShzt(sgglMlDTO.getShzt());
            resultVO.setState(String.valueOf(sgglMlDTO.getShzt()));
        } else {
            resultVO.setShzt(1);
            resultVO.setState("1");
        }

        return resultVO;
    }

    /**
     * 组装完整的申购管理返回参数
     * @param sgglMlDTO 申购管理主表数据
     * @param sgglMlVO 申购管理VO对象（可为空）
     * @return 完整的返回参数
     */
    private SubscribeBillParam assembleSubscribeBillParam(SgglMlDTO sgglMlDTO, SgglMlVO sgglMlVO) {
        SgglMlVO returnSgglMlVO = assembleSgglDetailData(sgglMlDTO, sgglMlVO);

        List<SgProcurementInformationVO> returnSgProcurementInformationVOList = Collections.emptyList();
        List<SgZjysmxVO> returnSgZjysmxVOList = Collections.emptyList();
        List<SgZjysmxDTO> sgZjysmxDTOS = Collections.emptyList();
        String xmbh = sgglMlDTO != null ? sgglMlDTO.getXmbh() : sgglMlVO.getXmbh();

        if (sgglMlDTO != null && sgglMlDTO.getDjbh() != null) {
            List<SgProcurementInformationDTO> sgProcurementInformationDTOS = sgProcurementInformationEntityService.findByDjbh(sgglMlDTO.getDjbh());
            returnSgProcurementInformationVOList = sgProcurementInformationDVMapStruct.toVO(sgProcurementInformationDTOS);

            sgZjysmxDTOS = sgZjysmxEntityService.findByDjbh(sgglMlDTO.getDjbh());
            returnSgZjysmxVOList = sgZjysmxDVMapStrcut.toVO(sgZjysmxDTOS);
        }else {
            List<YssqZjysmxDTO> zjysmxDTOS = yssqZjysmxEntityService.findByXmbh(xmbh);
            returnSgZjysmxVOList = yssqZjysmxDToSgZjysmxVMapStruct.toVO(zjysmxDTOS);
        }


        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(xmbh);
        List<PmsFundsSourceVO> returnFundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
        List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(xmbh);
        List<PmsGroupMemberVO> returnGroupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);

        SubscribeBillParam param = new SubscribeBillParam();
        param.setSgglMlVO(returnSgglMlVO);
        param.setSgProcurementInformationVOList(returnSgProcurementInformationVOList);
        param.setSgZjysmxVOList(returnSgZjysmxVOList);
        param.setFundsSourceList(returnFundsSourceVOS);
        param.setGroupMemberList(returnGroupMemberVOS);


        //新添加测算依据，年度绩效，指标绩效
        List<PmsCsyjDTO> pmsCsyjDTOS = pmsCsyjmxEntityService.findByDjbh(xmbh);
        List<PmsCsyjVO> csyjVOS = pmsCsyjDVMapStruct.toVO(pmsCsyjDTOS);

        PmsNdJxDTO pmsNdjxDTO = pmsNdjxEntityService.findByDjbh(xmbh);
        PmsNdjxVO pmsNdjxVO = pmsNdJxDVMaPStruct.toVO(pmsNdjxDTO);

        List<PmsXmjxzbDTO> pmsXmjxzbDTOS = pmsXmjxzbEntityService.findByDjbh(xmbh);
        List<PmsXmjxzbVO> xmjxzbVOS = pmsXmjxzbDVMapStruct.toVO(pmsXmjxzbDTOS);

        param.setCsyjList(csyjVOS==null?new ArrayList<PmsCsyjVO>():csyjVOS);
        param.setNdjxVO(pmsNdjxVO==null?new PmsNdjxVO():pmsNdjxVO);
        param.setXmjxzbList(xmjxzbVOS==null?new ArrayList<PmsXmjxzbVO>():xmjxzbVOS);
        return param;
    }

    /**
     * 保存申购信息
     * @param param 申购信息
     * @return 保存结果
     */
    @Schema(description = "保存申购信息")
    @RequestMapping(value = "/save",method = {RequestMethod.POST})
    public Result<SubscribeBillParam> saveOne(@RequestBody SubscribeBillParam param) {
        String newDjbh = sgglMlEntityService.selectMaxDjbh();
        SgglMlVO sgglMlVO = param.getSgglMlVO();
        SgglMlDTO dto = sgglMlDVMapStruct.toDTO(sgglMlVO);
        SgglMlDTO sgglMlDTO = sgglMlEntityService.saveOne(dto, newDjbh);

        List<SgProcurementInformationVO> sgProcurementInformationVOList = param.getSgProcurementInformationVOList();
        List<SgProcurementInformationDTO> sgProcurementInformationDTOList = sgProcurementInformationDVMapStruct.toDTO(sgProcurementInformationVOList);
        List<SgProcurementInformationDTO> sgProcurementInformationDTOS = sgProcurementInformationEntityService.saveList(sgProcurementInformationDTOList, newDjbh, sgglMlVO.getXmbh());

        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.SGB,
                BillEventType.COMMONSAVE,Long.valueOf(sgglMlDTO.getId())
                , sgglMlDTO.getDjbh(),sgglMlDTO.getXmbh(), null,DocumentStatus.SGJD.getModeCode());
        applicationEventPublisher.publishEvent(billCommonEvent);

        List<SgZjysmxVO> sgZjysmxVOList = param.getSgZjysmxVOList();
        List<SgZjysmxDTO> sgZjysmxDTOList = sgZjysmxDVMapStrcut.toDTO(sgZjysmxVOList);
        List<SgZjysmxDTO> sgZjysmxDTOS = sgZjysmxEntityService.saveList(sgZjysmxDTOList, newDjbh, sgglMlVO.getXmbh());

        sgglMlVO.setDjbh(newDjbh);
        return Result.success(assembleSubscribeBillParam(sgglMlDTO, sgglMlVO));
    }

    /**
     * 修改申购信息
     * @param param 申购信息
     * @return 保存结果
     */
    @Schema(description = "修改申购信息")
    @RequestMapping(value = "/update",method = {RequestMethod.POST})
    public Result<SubscribeBillParam> update(@RequestBody SubscribeBillParam param) {

        SgglMlVO sgglMlVO = param.getSgglMlVO();
        SgglMlDTO dto = sgglMlDVMapStruct.toDTO(sgglMlVO);
        SgglMlDTO sgglMlDTO = sgglMlEntityService.updateOne(dto,sgglMlVO.getDjbh());

        List<SgProcurementInformationVO> sgProcurementInformationVOList = param.getSgProcurementInformationVOList();
        List<SgProcurementInformationDTO> sgProcurementInformationDTOList = sgProcurementInformationDVMapStruct.toDTO(sgProcurementInformationVOList);
        List<SgProcurementInformationDTO> sgProcurementInformationDTOS = sgProcurementInformationEntityService.updateList(sgProcurementInformationDTOList, sgglMlVO.getDjbh(), sgglMlVO.getXmbh());

        List<SgZjysmxVO> sgZjysmxVOList = param.getSgZjysmxVOList();
        List<SgZjysmxDTO> sgZjysmxDTOList = sgZjysmxDVMapStrcut.toDTO(sgZjysmxVOList);
        List<SgZjysmxDTO> sgZjysmxDTOS = sgZjysmxEntityService.updateList(sgZjysmxDTOList, sgglMlVO.getDjbh(), sgglMlVO.getXmbh());

        return Result.success(assembleSubscribeBillParam(sgglMlDTO, sgglMlVO));

    }

    /**
     * 查询申购信息详情
     * @param djbh djbh
     * @return 保存结果
     */
    @Schema(description = "查询申购信息详情")
    @RequestMapping(value = "/findByDjbh",method = {RequestMethod.POST})
    public Result<SubscribeBillParam> findByDjbh(String djbh) {

        SgglMlDTO sgglMlDTO = sgglMlEntityService.findByDjbh(djbh);
        SgglMlVO returnSgglMlVO = sgglMlDVMapStruct.toVO(sgglMlDTO);

        return Result.success(assembleSubscribeBillParam(sgglMlDTO, returnSgglMlVO));

    }


    /**
     * 删除申购信息
     * @param djbh djbh
     * @return 保存结果
     */
    @Schema(description = "删除申购信息")
    @RequestMapping(value = "/deleteByDjbh",method = {RequestMethod.POST})
    public Result<SubscribeBillParam> deleteByDjbh(String djbh) {

        try {
            Optional.ofNullable(sgglMlEntityService.findByDjbh(djbh)).ifPresent(item->{
                //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
                BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.SGB,
                        BillEventType.COMMONDELETE,Long.valueOf(item.getId())
                        , item.getDjbh(),item.getXmbh(), null,DocumentStatus.SGJD.getModeCode());
                applicationEventPublisher.publishEvent(billCommonEvent);
            });
            sgglMlEntityService.del(djbh);
            sgProcurementInformationEntityService.del(djbh);
            sgZjysmxEntityService.del(djbh);
            return Result.success("删除成功");
        } catch (Exception e) {
            throw new GlobalException("系统异常，删除失败！");
        }
    }

    /**
     * 查询待申购列表信息
     * @param param 参数
     * @return 保存结果
     */
    @Schema(description = "查询待申购列表信息")
    @RequestMapping(value = "/findSgList", method = {RequestMethod.POST})
    public Result<PageInfo<SgglMlVO>> findSgList(@RequestBody SubscribeQryParam param) {
        PageInfo<SgglMlVO> list = sgglMlEntityService.findSgList(param);
        return Result.success(list);
    }
}
