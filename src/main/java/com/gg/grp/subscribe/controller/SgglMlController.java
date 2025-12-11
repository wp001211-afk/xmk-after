package com.gg.grp.subscribe.controller;

import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.mapStruct.LzglXmxxDVMapStruct;
import com.gg.grp.argument.model.LzglXmxxEntity;
import com.gg.grp.argument.service.LzglXmxxEntityService;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.project.dto.PmsFundsSourceDTO;
import com.gg.grp.project.dto.PmsGroupMemberDTO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.gg.grp.project.mapStruct.PmsFundsSourceDVMapStruct;
import com.gg.grp.project.mapStruct.PmsGroupMemberDVMapStruct;
import com.gg.grp.project.mapStruct.PmsXmxxDVMapStruct;
import com.gg.grp.project.param.ProjectBillParam;
import com.gg.grp.project.service.PmsFundsSourceEntityService;
import com.gg.grp.project.service.PmsGroupMemberEntityService;
import com.gg.grp.project.service.PmsXmxxEntityService;
import com.gg.grp.project.vo.PmsFundsSourceVO;
import com.gg.grp.project.vo.PmsGroupMemberVO;
import com.gg.grp.project.vo.PmsXmxxVO;
import com.gg.grp.subscribe.dto.SgProcurementInformationDTO;
import com.gg.grp.subscribe.dto.SgZjysmxDTO;
import com.gg.grp.subscribe.dto.SgglMlDTO;
import com.gg.grp.subscribe.mapStrust.SgProcurementInformationDVMapStruct;
import com.gg.grp.subscribe.mapStrust.SgZjysmxDVMapStrcut;
import com.gg.grp.subscribe.mapStrust.SgglMlDVMapStruct;
import com.gg.grp.subscribe.param.SubscribeBillParam;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.gg.grp.subscribe.service.SgProcurementInformationEntityService;
import com.gg.grp.subscribe.service.SgZjysmxEntityService;
import com.gg.grp.subscribe.service.SgglMlEntityService;
import com.gg.grp.subscribe.vo.SgProcurementInformationVO;
import com.gg.grp.subscribe.vo.SgZjysmxVO;
import com.gg.grp.subscribe.vo.SgglMlVO;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/10 14:00
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/subscribe")
@Tag(name = "申购管理", description = "申购管理接口")
public class SgglMlController {

    @Autowired
    private SgglMlEntityService sgglMlEntityService;
    @Autowired
    private SgProcurementInformationEntityService sgProcurementInformationEntityService;
    @Autowired
    private SgZjysmxEntityService sgZjysmxEntityService;
    @Autowired
    private SgglMlDVMapStruct sgglMlDVMapStruct;
    @Autowired
    private SgProcurementInformationDVMapStruct sgProcurementInformationDVMapStruct;
    @Autowired
    private SgZjysmxDVMapStrcut sgZjysmxDVMapStrcut;
    @Autowired
    private PmsXmxxEntityService pmsXmxxEntityService;
    @Autowired
    private PmsXmxxDVMapStruct pmsXmxxDVMapStruct;
    @Autowired
    private LzglXmxxEntityService lzglXmxxEntityService;
    @Autowired
    private PmsFundsSourceEntityService pmsFundsSourceEntityService;
    @Autowired
    private PmsGroupMemberEntityService pmsGroupMemberEntityService;
    @Autowired
    private PmsFundsSourceDVMapStruct pmsFundsSourceDVMapStruct;
    @Autowired
    private PmsGroupMemberDVMapStruct pmsGroupMemberDVMapStruct;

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
     * 组装申购管理详情数据
     * @param sgglMlDTO 申购管理主表数据
     * @param sgglMlVO 申购管理VO对象
     * @return 封装完整的申购管理VO对象
     */
    private SgglMlVO assembleSgglDetailData(SgglMlDTO sgglMlDTO, SgglMlVO sgglMlVO) {
        // 查询项目项目信息补充表头信息
        PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(sgglMlDTO != null ? sgglMlDTO.getXmbh() : sgglMlVO.getXmbh());
        PmsXmxxVO xmxxVO = pmsXmxxDVMapStruct.toVO(xmxxDTO);

        SgglMlVO resultVO = sgglMlVO != null ? sgglMlVO : sgglMlDVMapStruct.toVO(sgglMlDTO);
        BeanUtils.copyProperties(xmxxVO, resultVO);

        // 查询论证阶段补充的项目信息
        LzglXmxxDTO lzglXmxxDTO = lzglXmxxEntityService.findByXmbh(resultVO.getXmbh());
        resultVO.setIsdwhsd(lzglXmxxDTO.isIsdwhsd());
        resultVO.setIsYbghsd(lzglXmxxDTO.isYbghsd());

        if (sgglMlDTO != null) {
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

        if (sgglMlDTO != null && sgglMlDTO.getDjbh() != null) {
            List<SgProcurementInformationDTO> sgProcurementInformationDTOS = sgProcurementInformationEntityService.findByDjbh(sgglMlDTO.getDjbh());
            returnSgProcurementInformationVOList = sgProcurementInformationDVMapStruct.toVO(sgProcurementInformationDTOS);

            List<SgZjysmxDTO> sgZjysmxDTOS = sgZjysmxEntityService.findByDjbh(sgglMlDTO.getDjbh());
            returnSgZjysmxVOList = sgZjysmxDVMapStrcut.toVO(sgZjysmxDTOS);
        }

        String xmbh = sgglMlDTO != null ? sgglMlDTO.getXmbh() : sgglMlVO.getXmbh();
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
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();
        String newDjbh = sgglMlEntityService.selectMaxDjbh();

        SgglMlVO sgglMlVO = param.getSgglMlVO();
        SgglMlDTO dto = sgglMlDVMapStruct.toDTO(sgglMlVO);
        SgglMlDTO sgglMlDTO = sgglMlEntityService.saveOne(dto, newDjbh);

        //查询项目项目信息补充表头信息
        PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(sgglMlVO.getXmbh());
        PmsXmxxVO xmxxVO = pmsXmxxDVMapStruct.toVO(xmxxDTO);
        SgglMlVO returnSgglMlVO = sgglMlDVMapStruct.toVO(sgglMlDTO);
        BeanUtils.copyProperties(xmxxVO, returnSgglMlVO);
        //查询论证阶段补充的项目信息
        LzglXmxxDTO  lzglXmxxDTO = lzglXmxxEntityService.findByXmbh(sgglMlVO.getXmbh());
        returnSgglMlVO.setIsdwhsd(lzglXmxxDTO.isIsdwhsd());
        returnSgglMlVO.setIsYbghsd(lzglXmxxDTO.isYbghsd());
        returnSgglMlVO.setShzt(sgglMlDTO.getShzt());
        returnSgglMlVO.setState(String.valueOf(sgglMlDTO.getShzt()));


        List<SgProcurementInformationVO> sgProcurementInformationVOList = param.getSgProcurementInformationVOList();
        List<SgProcurementInformationDTO> sgProcurementInformationDTOList = sgProcurementInformationDVMapStruct.toDTO(sgProcurementInformationVOList);
        List<SgProcurementInformationDTO> sgProcurementInformationDTOS = sgProcurementInformationEntityService.saveList(sgProcurementInformationDTOList, newDjbh, sgglMlVO.getXmbh());
        List<SgProcurementInformationVO> returnSgProcurementInformationVOList = sgProcurementInformationDVMapStruct.toVO(sgProcurementInformationDTOS);

        List<SgZjysmxVO> sgZjysmxVOList = param.getSgZjysmxVOList();
        List<SgZjysmxDTO> sgZjysmxDTOList = sgZjysmxDVMapStrcut.toDTO(sgZjysmxVOList);
        List<SgZjysmxDTO> sgZjysmxDTOS = sgZjysmxEntityService.saveList(sgZjysmxDTOList, newDjbh, sgglMlVO.getXmbh());
        List<SgZjysmxVO> returnSgZjysmxVOList = sgZjysmxDVMapStrcut.toVO(sgZjysmxDTOS);

        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(sgglMlVO.getXmbh());
        List<PmsFundsSourceVO> returnFundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
        List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(sgglMlVO.getXmbh());
        List<PmsGroupMemberVO> returnGroupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);

        param.setSgglMlVO(returnSgglMlVO);
        param.setSgProcurementInformationVOList(returnSgProcurementInformationVOList);
        param.setSgZjysmxVOList(returnSgZjysmxVOList);
        param.setFundsSourceList(returnFundsSourceVOS);
        param.setGroupMemberList(returnGroupMemberVOS);
        return Result.success( param);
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

        //查询项目项目信息补充表头信息
        PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(sgglMlVO.getXmbh());
        PmsXmxxVO xmxxVO = pmsXmxxDVMapStruct.toVO(xmxxDTO);
        SgglMlVO returnSgglMlVO = sgglMlDVMapStruct.toVO(sgglMlDTO);
        BeanUtils.copyProperties(xmxxVO, returnSgglMlVO);
        //查询论证阶段补充的项目信息
        LzglXmxxDTO  lzglXmxxDTO = lzglXmxxEntityService.findByXmbh(sgglMlVO.getXmbh());
        returnSgglMlVO.setIsdwhsd(lzglXmxxDTO.isIsdwhsd());
        returnSgglMlVO.setIsYbghsd(lzglXmxxDTO.isYbghsd());
        returnSgglMlVO.setShzt(sgglMlDTO.getShzt());
        returnSgglMlVO.setState(String.valueOf(sgglMlDTO.getShzt()));


        List<SgProcurementInformationVO> sgProcurementInformationVOList = param.getSgProcurementInformationVOList();
        List<SgProcurementInformationDTO> sgProcurementInformationDTOList = sgProcurementInformationDVMapStruct.toDTO(sgProcurementInformationVOList);
        List<SgProcurementInformationDTO> sgProcurementInformationDTOS = sgProcurementInformationEntityService.updateList(sgProcurementInformationDTOList, sgglMlVO.getDjbh(), sgglMlVO.getXmbh());
        List<SgProcurementInformationVO> returnSgProcurementInformationVOList = sgProcurementInformationDVMapStruct.toVO(sgProcurementInformationDTOS);

        List<SgZjysmxVO> sgZjysmxVOList = param.getSgZjysmxVOList();
        List<SgZjysmxDTO> sgZjysmxDTOList = sgZjysmxDVMapStrcut.toDTO(sgZjysmxVOList);
        List<SgZjysmxDTO> sgZjysmxDTOS = sgZjysmxEntityService.updateList(sgZjysmxDTOList, sgglMlVO.getDjbh(), sgglMlVO.getXmbh());
        List<SgZjysmxVO> returnSgZjysmxVOList = sgZjysmxDVMapStrcut.toVO(sgZjysmxDTOS);

        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(sgglMlVO.getXmbh());
        List<PmsFundsSourceVO> returnFundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
        List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(sgglMlVO.getXmbh());
        List<PmsGroupMemberVO> returnGroupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);

        param.setSgglMlVO(returnSgglMlVO);
        param.setSgProcurementInformationVOList(returnSgProcurementInformationVOList);
        param.setSgZjysmxVOList(returnSgZjysmxVOList);
        param.setFundsSourceList(returnFundsSourceVOS);
        param.setGroupMemberList(returnGroupMemberVOS);
        return Result.success( param);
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

        //查询项目项目信息补充表头信息
        PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(sgglMlDTO.getXmbh());
        PmsXmxxVO xmxxVO = pmsXmxxDVMapStruct.toVO(xmxxDTO);

        BeanUtils.copyProperties(xmxxVO, returnSgglMlVO);
        //查询论证阶段补充的项目信息
        LzglXmxxDTO  lzglXmxxDTO = lzglXmxxEntityService.findByXmbh(sgglMlDTO.getXmbh());
        returnSgglMlVO.setIsdwhsd(lzglXmxxDTO.isIsdwhsd());
        returnSgglMlVO.setIsYbghsd(lzglXmxxDTO.isYbghsd());
        returnSgglMlVO.setShzt(sgglMlDTO.getShzt());
        returnSgglMlVO.setState(String.valueOf(sgglMlDTO.getShzt()));


        List<SgProcurementInformationDTO> sgProcurementInformationDTOS = sgProcurementInformationEntityService.findByDjbh(sgglMlDTO.getDjbh());
        List<SgProcurementInformationVO> returnSgProcurementInformationVOList = sgProcurementInformationDVMapStruct.toVO(sgProcurementInformationDTOS);

        List<SgZjysmxDTO> sgZjysmxDTOS = sgZjysmxEntityService.findByDjbh(sgglMlDTO.getDjbh());
        List<SgZjysmxVO> returnSgZjysmxVOList = sgZjysmxDVMapStrcut.toVO(sgZjysmxDTOS);

        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(sgglMlDTO.getXmbh());
        List<PmsFundsSourceVO> returnFundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
        List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(sgglMlDTO.getXmbh());
        List<PmsGroupMemberVO> returnGroupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);

        SubscribeBillParam param = new SubscribeBillParam();
        param.setSgglMlVO(returnSgglMlVO);
        param.setSgProcurementInformationVOList(returnSgProcurementInformationVOList);
        param.setSgZjysmxVOList(returnSgZjysmxVOList);
        param.setFundsSourceList(returnFundsSourceVOS);
        param.setGroupMemberList(returnGroupMemberVOS);
        return Result.success( param);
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
            sgglMlEntityService.del(djbh);
            sgProcurementInformationEntityService.del(djbh);
            sgZjysmxEntityService.del(djbh);
            return Result.success("删除成功");
        } catch (Exception e) {
            throw new GlobalException("系统异常，删除失败！");
        }
    }

//    /**
//     * 组装申购管理详情数据
//     * @param sgglMlDTO 申购管理主表数据
//     * @param sgglMlVO 申购管理VO对象
//     * @return 封装完整的申购管理VO对象
//     */
//    private SgglMlVO assembleSgglDetailData(SgglMlDTO sgglMlDTO, SgglMlVO sgglMlVO) {
//        // 查询项目项目信息补充表头信息
//        PmsXmxxDTO xmxxDTO = pmsXmxxEntityService.findByXmbh(sgglMlDTO.getXmbh());
//        PmsXmxxVO xmxxVO = pmsXmxxDVMapStruct.toVO(xmxxDTO);
//
//        SgglMlVO resultVO = sgglMlVO != null ? sgglMlVO : sgglMlDVMapStruct.toVO(sgglMlDTO);
//        BeanUtils.copyProperties(xmxxVO, resultVO);
//
//        // 查询论证阶段补充的项目信息
//        LzglXmxxDTO lzglXmxxDTO = lzglXmxxEntityService.findByXmbh(sgglMlDTO.getXmbh());
//        resultVO.setIsdwhsd(lzglXmxxDTO.isIsdwhsd());
//        resultVO.setIsYbghsd(lzglXmxxDTO.isYbghsd());
//        resultVO.setShzt(sgglMlDTO.getShzt());
//        resultVO.setState(String.valueOf(sgglMlDTO.getShzt()));
//
//        return resultVO;
//    }

    /**
     * 组装完整的申购管理返回参数
     * @param sgglMlDTO 申购管理主表数据
     * @param sgglMlVO 申购管理VO对象（可为空）
     * @return 完整的返回参数
     */
    private SubscribeBillParam assembleFullReturnParam(SgglMlDTO sgglMlDTO, SgglMlVO sgglMlVO) {
        SgglMlVO returnSgglMlVO = assembleSgglDetailData(sgglMlDTO, sgglMlVO);

        // 查询子表数据
        List<SgProcurementInformationDTO> sgProcurementInformationDTOS = sgProcurementInformationEntityService.findByDjbh(sgglMlDTO.getDjbh());
        List<SgProcurementInformationVO> returnSgProcurementInformationVOList = sgProcurementInformationDVMapStruct.toVO(sgProcurementInformationDTOS);

        List<SgZjysmxDTO> sgZjysmxDTOS = sgZjysmxEntityService.findByDjbh(sgglMlDTO.getDjbh());
        List<SgZjysmxVO> returnSgZjysmxVOList = sgZjysmxDVMapStrcut.toVO(sgZjysmxDTOS);

        // 查询关联数据
        List<PmsFundsSourceDTO> pmsFundsSourceDTOS = pmsFundsSourceEntityService.findByBid(sgglMlDTO.getXmbh());
        List<PmsFundsSourceVO> returnFundsSourceVOS = pmsFundsSourceDVMapStruct.toVO(pmsFundsSourceDTOS);
        List<PmsGroupMemberDTO> pmsGroupMemberDTOS = pmsGroupMemberEntityService.findByBid(sgglMlDTO.getXmbh());
        List<PmsGroupMemberVO> returnGroupMemberVOS = pmsGroupMemberDVMapStruct.toVO(pmsGroupMemberDTOS);

        SubscribeBillParam param = new SubscribeBillParam();
        param.setSgglMlVO(returnSgglMlVO);
        param.setSgProcurementInformationVOList(returnSgProcurementInformationVOList);
        param.setSgZjysmxVOList(returnSgZjysmxVOList);
        param.setFundsSourceList(returnFundsSourceVOS);
        param.setGroupMemberList(returnGroupMemberVOS);

        return param;
    }
    //TODO 待完善降低代码冗余
//    /**
//     * 查询项目详情
//     * @param xmbh 项目编号
//     * @return 申购管理详情
//     */
//    @Schema(description = "查询项目详情")
//    @RequestMapping(value = "/queryDetails", method = {RequestMethod.POST})
//    public Result<SubscribeBillParam> queryDetails(String xmbh) {
//        // 创建空的主表对象用于展示
//        SgglMlVO emptySgglMlVO = new SgglMlVO();
//        emptySgglMlVO.setXmbh(xmbh);
//        SgglMlDTO emptyDto = new SgglMlDTO();
//        emptyDto.setXmbh(xmbh);
//
//        SubscribeBillParam param = assembleFullReturnParam(emptyDto, emptySgglMlVO);
//        param.setFundsSourceList(param.getFundsSourceList());
//        param.setGroupMemberList(param.getGroupMemberList());
//
//        return Result.success(param);
//    }
//
//    /**
//     * 保存申购信息
//     * @param param 申购信息
//     * @return 保存结果
//     */
//    @Schema(description = "保存申购信息")
//    @RequestMapping(value = "/save", method = {RequestMethod.POST})
//    public Result<SubscribeBillParam> saveOne(@RequestBody SubscribeBillParam param) {
//        String kjnd = LoginInfo.getCurrAccountantYear();
//        String gsdm = LoginInfo.getCurrCorpCode();
//        String newDjbh = sgglMlEntityService.getNewDjbh(gsdm, kjnd);
//
//        SgglMlVO sgglMlVO = param.getSgglMlVO();
//        SgglMlDTO dto = sgglMlDVMapStruct.toDTO(sgglMlVO);
//        SgglMlDTO sgglMlDTO = sgglMlEntityService.saveOne(dto, newDjbh);
//
//        // 处理子表数据
//        List<SgProcurementInformationVO> sgProcurementInformationVOList = param.getSgProcurementInformationVOList();
//        List<SgProcurementInformationDTO> sgProcurementInformationDTOList = sgProcurementInformationDVMapStruct.toDTO(sgProcurementInformationVOList);
//        List<SgProcurementInformationDTO> sgProcurementInformationDTOS = sgProcurementInformationEntityService.saveList(sgProcurementInformationDTOList, newDjbh, sgglMlVO.getXmbh());
//
//        List<SgZjysmxVO> sgZjysmxVOList = param.getSgZjysmxVOList();
//        List<SgZjysmxDTO> sgZjysmxDTOList = sgZjysmxDVMapStrcut.toDTO(sgZjysmxVOList);
//        List<SgZjysmxDTO> sgZjysmxDTOS = sgZjysmxEntityService.saveList(sgZjysmxDTOList, newDjbh, sgglMlVO.getXmbh());
//
//        return Result.success(assembleFullReturnParam(sgglMlDTO, null));
//    }
//
//    /**
//     * 修改申购信息
//     * @param param 申购信息
//     * @return 保存结果
//     */
//    @Schema(description = "修改申购信息")
//    @RequestMapping(value = "/update", method = {RequestMethod.POST})
//    public Result<SubscribeBillParam> update(@RequestBody SubscribeBillParam param) {
//        SgglMlVO sgglMlVO = param.getSgglMlVO();
//        SgglMlDTO dto = sgglMlDVMapStruct.toDTO(sgglMlVO);
//        SgglMlDTO sgglMlDTO = sgglMlEntityService.updateOne(dto, sgglMlVO.getDjbh());
//
//        // 处理子表数据更新
//        List<SgProcurementInformationVO> sgProcurementInformationVOList = param.getSgProcurementInformationVOList();
//        List<SgProcurementInformationDTO> sgProcurementInformationDTOList = sgProcurementInformationDVMapStruct.toDTO(sgProcurementInformationVOList);
//        sgProcurementInformationEntityService.updateList(sgProcurementInformationDTOList, sgglMlVO.getDjbh(), sgglMlVO.getXmbh());
//
//        List<SgZjysmxVO> sgZjysmxVOList = param.getSgZjysmxVOList();
//        List<SgZjysmxDTO> sgZjysmxDTOList = sgZjysmxDVMapStrcut.toDTO(sgZjysmxVOList);
//        sgZjysmxEntityService.updateList(sgZjysmxDTOList, sgglMlVO.getDjbh(), sgglMlVO.getXmbh());
//
//        return Result.success(assembleFullReturnParam(sgglMlDTO, null));
//    }

//    /**
//     * 根据单据编号查询申购信息
//     * @param djbh 单据编号
//     * @return 保存结果
//     */
//    @Schema(description = "根据单据编号查询申购信息")
//    @RequestMapping(value = "/findByDjbh", method = {RequestMethod.POST})
//    public Result<SubscribeBillParam> findByDjbh(String djbh) {
//        SgglMlDTO sgglMlDTO = sgglMlEntityService.findByDjbh(djbh);
//        return Result.success(assembleFullReturnParam(sgglMlDTO, null));
//    }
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
