package com.gg.grp.construction.controller;

import com.gg.grp.acceptance.vo.AcceptanceAdvanceApplyMlVO;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.construction.dto.ConstructionContentDTO;
import com.gg.grp.construction.dto.ConstructionHtmxDTO;
import com.gg.grp.construction.dto.ConstructionMlDTO;
import com.gg.grp.construction.dto.ConstructionPlanDTO;
import com.gg.grp.construction.mapStruct.ConstructionContentDVMapStruct;
import com.gg.grp.construction.mapStruct.ConstructionHtmxDVMapStruct;
import com.gg.grp.construction.mapStruct.ConstructionMlDVMapStruct;
import com.gg.grp.construction.mapStruct.ConstructionPlanDVMapStruct;
import com.gg.grp.construction.param.ConstructionBillParam;
import com.gg.grp.construction.service.ConstructionContentEntityService;
import com.gg.grp.construction.service.ConstructionHtmxEntityService;
import com.gg.grp.construction.service.ConstructionMlEntityService;
import com.gg.grp.construction.service.ConstructionPlanEntityService;
import com.gg.grp.construction.vo.ConstructionContentVO;
import com.gg.grp.construction.vo.ConstructionHtmxVO;
import com.gg.grp.construction.vo.ConstructionMlVO;
import com.gg.grp.construction.vo.ConstructionPlanVO;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.gg.grp.subscribe.service.SgProcurementInformationEntityService;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 10:02
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/jsgl")
@Tag(name = "建设管理", description = "建设管理接口")
public class constructionController {
    @Autowired
    private ConstructionMlEntityService constructionMlEntityService;
    @Autowired
    private ConstructionMlDVMapStruct constructionMlDVMapStruct;
    @Autowired
    private ConstructionContentEntityService constructionContentEntityService;
    @Autowired
    private ConstructionPlanEntityService constructionPlanEntityService;
    @Autowired
    private ConstructionContentDVMapStruct constructionContentDVMapStruct;
    @Autowired
    private ConstructionPlanDVMapStruct constructionPlanDVMapStruct;
    @Autowired
    private SgProcurementInformationEntityService sgProcurementInformationEntityService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private ConstructionHtmxDVMapStruct constructionHtmxDVMapStruct;
    @Autowired
    private ConstructionHtmxEntityService constructionHtmxEntityService;
    @Operation(summary = "分页查询待建设项目列表")
    @PostMapping("/queryDjsList")
    public Result<PageInfo<ConstructionMlVO>> queryDjsXmList(@RequestBody SubscribeQryParam dto) {
        PageInfo<ConstructionMlVO> page = constructionMlEntityService.queryDjsList(dto);
        return Result.success(page);
    }


    @Operation(summary = "分页查询待建设合同列表")
    @PostMapping("/queryDjsHtList")
    public Result<PageInfo<AcceptanceAdvanceApplyMlVO>> queryDjsHtList(@RequestBody SubscribeQryParam dto) {
        PageInfo<AcceptanceAdvanceApplyMlVO> page = constructionMlEntityService.queryDjsHtList(dto);
        return Result.success(page);
    }
    /**
     * 根据项目编号查询建设项目单据详情
     * @param xmbh 参数
     * @return 保存结果
     */
    @Schema(description = "根据采购方案编号查询详情")
    @RequestMapping(value = "/queryDetails", method = {RequestMethod.POST})
    public Result<ConstructionBillParam> queryDetails(String xmbh) {
        ConstructionMlDTO constructionMlDTO = constructionMlEntityService.findByXmbh(xmbh);
        ConstructionBillParam param = new ConstructionBillParam();
        //如果通过项目编号查询不到数据，说明是进入做单子的界面
        if (constructionMlDTO == null) {
            ConstructionMlVO contractProjectMlVO = constructionMlEntityService.findBaseInfoByXmbh(xmbh);
            if (contractProjectMlVO != null) {
                contractProjectMlVO.setShzt(1);
                contractProjectMlVO.setState("1");
                contractProjectMlVO.setDjbh("");
            }

//            List<ConstructionContentVO> constructionContentVOS = sgProcurementInformationEntityService.findByXmbh(xmbh);
            List<String> cgfabhList = constructionMlEntityService.findCgfabhByXmbh(xmbh);
            List<ConstructionContentVO> constructionContentVOS = sgProcurementInformationEntityService.findByCgfaList(cgfabhList);
            param.setConstructionMlVO(contractProjectMlVO);
            param.setConstructionContentVOList(constructionContentVOS);
        }else {
            param.setConstructionMlVO(constructionMlDVMapStruct.toVO(constructionMlDTO));
            List<ConstructionContentDTO> contentDTOS = constructionContentEntityService.findByDjbh(constructionMlDTO.getDjbh());
            param.setConstructionContentVOList(constructionContentDVMapStruct.toVO(contentDTOS));

            List<ConstructionPlanDTO> planDTOS = constructionPlanEntityService.findByDjbh(constructionMlDTO.getDjbh());
            param.setConstructionPlanVOList(constructionPlanDVMapStruct.toVO(planDTOS));

            List<ConstructionHtmxDTO> htmxDTOS = constructionHtmxEntityService.findByDjbh(constructionMlDTO.getDjbh());
            param.setConstructionHtmxVOList(constructionHtmxDVMapStruct.toVO(htmxDTOS));
        }
        return Result.success(param);
    }

    /**
     * 保存建设项目信息
     * @param param 保存参数
     * @return  详细信息
     */
    @Schema(description = "保存建设项目信息")
    @RequestMapping(value = "/save", method = {RequestMethod.POST})
    public Result<ConstructionBillParam> save(@RequestBody ConstructionBillParam param) {

        String newDjbh = constructionMlEntityService.selectMaxDjbh();

        ConstructionMlDTO constructionMlDTO = constructionMlDVMapStruct.toDTO(param.getConstructionMlVO());
        ConstructionMlDTO constructionMlDTO1 = constructionMlEntityService.saveOne(constructionMlDTO, newDjbh);
        ConstructionMlVO rfeturnConstructionMlVO = constructionMlDVMapStruct.toVO(constructionMlDTO1);

        List<ConstructionContentDTO> contentDTOS = constructionContentDVMapStruct.toDTO(param.getConstructionContentVOList());
        List<ConstructionContentDTO> contentDTOS1 = constructionContentEntityService.saveList(contentDTOS, newDjbh);
        List<ConstructionContentVO> returnContentVOList = constructionContentDVMapStruct.toVO(contentDTOS1);

        List<ConstructionPlanDTO> planDTOS = constructionPlanDVMapStruct.toDTO(param.getConstructionPlanVOList());
        List<ConstructionPlanDTO> planDTOS1 = constructionPlanEntityService.saveList(planDTOS, newDjbh);
        List<ConstructionPlanVO> returnPlanVOList = constructionPlanDVMapStruct.toVO(planDTOS1);

        if (param.getConstructionHtmxVOList()!=null){
            List<ConstructionHtmxDTO> htmxDTOS = constructionHtmxDVMapStruct.toDTO(param.getConstructionHtmxVOList());
            List<ConstructionHtmxDTO> htmxDTOS1 = constructionHtmxEntityService.saveList(htmxDTOS, newDjbh);
            List<ConstructionHtmxVO> returnHtmxVOList = constructionHtmxDVMapStruct.toVO(htmxDTOS1);
            param.setConstructionHtmxVOList(returnHtmxVOList);
        }


        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.CPD,
                BillEventType.COMMONSAVE,Long.valueOf(constructionMlDTO1.getId())
                , constructionMlDTO1.getDjbh(),constructionMlDTO1.getXmbh(), null,DocumentStatus.JSJD.getModeCode());
        applicationEventPublisher.publishEvent(billCommonEvent);
        param.setConstructionMlVO(rfeturnConstructionMlVO);
        param.setConstructionContentVOList(returnContentVOList);
        param.setConstructionPlanVOList(returnPlanVOList);

        return Result.success(param);
    }

    /**
     * 修改建设项目信息
     * @param param 修改参数
     * @return 详细信息
     */
    @Schema(description = "修改建设项目信息")
    @RequestMapping(value = "/update", method = {RequestMethod.POST})
    public Result<ConstructionBillParam> update(@RequestBody ConstructionBillParam param) {

        String djbh = param.getConstructionMlVO().getDjbh();

        ConstructionMlDTO constructionMlDTO = constructionMlDVMapStruct.toDTO(param.getConstructionMlVO());
        ConstructionMlDTO constructionMlDTO1 = constructionMlEntityService.updateOne(constructionMlDTO, djbh);
        ConstructionMlVO rfeturnConstructionMlVO = constructionMlDVMapStruct.toVO(constructionMlDTO1);

        List<ConstructionContentDTO> contentDTOS = constructionContentDVMapStruct.toDTO(param.getConstructionContentVOList());
        List<ConstructionContentDTO> contentDTOS1 = constructionContentEntityService.updateList(contentDTOS, djbh);
        List<ConstructionContentVO> returnContentVOList = constructionContentDVMapStruct.toVO(contentDTOS1);

        List<ConstructionPlanDTO> planDTOS = constructionPlanDVMapStruct.toDTO(param.getConstructionPlanVOList());
        List<ConstructionPlanDTO> planDTOS1 = constructionPlanEntityService.updateList(planDTOS, djbh);
        List<ConstructionPlanVO> returnPlanVOList = constructionPlanDVMapStruct.toVO(planDTOS1);
        List<ConstructionHtmxVO> returnHtmxVOList = null;
        if (param.getConstructionHtmxVOList()!=null){
            List<ConstructionHtmxDTO> htmxDTOS = constructionHtmxDVMapStruct.toDTO(param.getConstructionHtmxVOList());
            List<ConstructionHtmxDTO> htmxDTOS1 = constructionHtmxEntityService.updateList(htmxDTOS, djbh);
            returnHtmxVOList = constructionHtmxDVMapStruct.toVO(htmxDTOS1);
        }

        param.setConstructionMlVO(rfeturnConstructionMlVO);
        param.setConstructionContentVOList(returnContentVOList);
        param.setConstructionPlanVOList(returnPlanVOList);
        param.setConstructionHtmxVOList(returnHtmxVOList);

        return Result.success(param);
    }
    /**
     * 根据单据编号查询建设项目信息
     * @param djbh 单据编号
     * @return 详细信息
     */
    @Schema(description = "根据单据编号查询签订详细信息")
    @RequestMapping(value = "/queryDetailsBydjbh", method = {RequestMethod.POST})
    public Result<ConstructionBillParam> queryDetailsBydjbh(String djbh) {
        ConstructionMlDTO constructionMlDTO1 = constructionMlEntityService.findByDjbh( djbh);
        ConstructionMlVO rfeturnConstructionMlVO = constructionMlDVMapStruct.toVO(constructionMlDTO1);

        List<ConstructionContentDTO> contentDTOS1 = constructionContentEntityService.findByDjbh(djbh);
        List<ConstructionContentVO> returnContentVOList = constructionContentDVMapStruct.toVO(contentDTOS1);

        List<ConstructionPlanDTO> planDTOS1 = constructionPlanEntityService.findByDjbh(djbh);
        List<ConstructionPlanVO> returnPlanVOList = constructionPlanDVMapStruct.toVO(planDTOS1);

        List<ConstructionHtmxDTO> htmxDTOS1 = constructionHtmxEntityService.findByDjbh(djbh);
        List<ConstructionHtmxVO> returnHtmxVOList = constructionHtmxDVMapStruct.toVO(htmxDTOS1);

        ConstructionBillParam param = new ConstructionBillParam();
        param.setConstructionMlVO(rfeturnConstructionMlVO);
        param.setConstructionContentVOList(returnContentVOList);
        param.setConstructionPlanVOList(returnPlanVOList);
        param.setConstructionHtmxVOList(returnHtmxVOList);
        return Result.success(param);
    }

    /**
     * 删除建设项目信息
     * @param djbh 单据编号
     * @return 删除结果
     */
    @Schema(description = "删除建设项目信息")
    @RequestMapping(value = "/delete", method = {RequestMethod.POST})
    public Result<String> delete(String djbh) {
        Optional.ofNullable(constructionMlEntityService.findByDjbh(djbh)).ifPresent(item->{
            //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
            BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.CPD,
                    BillEventType.COMMONDELETE,Long.valueOf(item.getId())
                    , item.getDjbh(),item.getXmbh(), null,DocumentStatus.JSJD.getModeCode());
            applicationEventPublisher.publishEvent(billCommonEvent);
        });
        constructionMlEntityService.del(djbh);
        constructionContentEntityService.del(djbh);
        constructionPlanEntityService.del(djbh);
        constructionHtmxEntityService.del(djbh);
        return Result.success("删除成功");
    }


}
