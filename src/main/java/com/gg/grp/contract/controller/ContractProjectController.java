package com.gg.grp.contract.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.check.service.CheckBillMet;
import com.gg.grp.check.vo.CheckBillVO;
import com.gg.grp.contract.dto.ContractProjectGlmxDTO;
import com.gg.grp.contract.dto.ContractProjectMlDTO;
import com.gg.grp.contract.mapStruct.ContractProjectGlmxDVMapStruct;
import com.gg.grp.contract.mapStruct.ContractProjectMlDVMapStruct;
import com.gg.grp.contract.model.ContractProjectMlEntity;
import com.gg.grp.contract.param.ContractProjectBillParam;
import com.gg.grp.contract.param.ContractProjectQryParam;
import com.gg.grp.contract.service.ContractProjectGlmxEntityService;
import com.gg.grp.contract.service.ContractProjectMlEntityService;
import com.gg.grp.contract.vo.ContractProjectGlmxVO;
import com.gg.grp.contract.vo.ContractProjectMlVO;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.procurement.model.vo.BidDocumentUploadVO;
import com.gg.grp.procurement.model.vo.BidWinInfoVO;
import com.gg.grp.procurement.service.IBidDocumentUploadService;
import com.gg.grp.procurement.service.IBidWinInfoService;
import com.gg.grp.subscribe.dto.SgglMlDTO;
import com.gg.grp.subscribe.param.SubscribeBillParam;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.gg.grp.subscribe.vo.SgglMlVO;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

/**
 * @author: WangPeng
 * @createTime: 2025/12/14 15:28
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/htgl")
@Tag(name = "项目情况合同说明", description = "项目情况合同说明接口")
public class ContractProjectController {
    @Autowired
    private ContractProjectMlEntityService contractProjectMlEntityService;
    @Autowired
    private ContractProjectGlmxEntityService contractProjectGlmxEntityService;
    @Autowired
    private ContractProjectGlmxDVMapStruct contractProjectGlmxDVMapStruct;
    @Autowired
    private ContractProjectMlDVMapStruct contractProjectMlDVMapStruct;
    @Autowired
    private IBidWinInfoService bidWinInfoService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    /**
     * 查询待签订列表信息
     * @param param 参数
     * @return 保存结果
     */
    @Schema(description = "查询待签订列表信息")
    @RequestMapping(value = "/queryDqdList", method = {RequestMethod.POST})
    public Result<PageInfo<ContractProjectMlVO>> queryDqdList(@RequestBody SubscribeQryParam param) {
        PageInfo<ContractProjectMlVO > list = contractProjectMlEntityService.queryDqdList(param);
        return Result.success(list);
    }
    /**
     * 根据采购方案编号查询详情
     * @param cgfabh 参数
     * @return 保存结果
     */
    @Schema(description = "根据采购方案编号查询详情")
    @RequestMapping(value = "/queryDetails", method = {RequestMethod.POST})
    public Result<ContractProjectBillParam> queryDetails(String cgfabh) {
        ContractProjectMlDTO contractProjectMlDTO = contractProjectMlEntityService.findByCgfabh(cgfabh);
        ContractProjectMlVO contractProjectMlVO = new ContractProjectMlVO();
        ContractProjectBillParam param = new ContractProjectBillParam();
        BidWinInfoVO bidWinInfoVO = bidWinInfoService.findByCgfabh(cgfabh);
        if (contractProjectMlDTO == null) {
            // 添加对bidDocumentUploadVO的空值检查
            if (bidWinInfoVO != null) {
                BeanUtils.copyProperties(bidWinInfoVO, contractProjectMlVO);
                contractProjectMlVO.setShzt(1);
                contractProjectMlVO.setState("1");
                contractProjectMlVO.setDjbh("");
            }
            param.setContractProjectMlVO(contractProjectMlVO);
        }else {
            List<ContractProjectGlmxDTO> projectGlmxDTOS = contractProjectGlmxEntityService.findByDjbh(contractProjectMlDTO.getDjbh());
            param.setContractProjectMlVO(contractProjectMlDVMapStruct.toVO(contractProjectMlDTO));
            param.setContractProjectGlmxVOList(contractProjectGlmxDVMapStruct.toVO(projectGlmxDTOS));
        }
        return Result.success(param);
    }

    /**
     * 保存签订信息
     * @param param 采购方案编号
     * @return 采购方案编号
     */
    @Schema(description = "保存签订信息")
    @RequestMapping(value = "/save", method = {RequestMethod.POST})
    public Result<ContractProjectBillParam> save(@RequestBody ContractProjectBillParam param) {

        String newDjbh = contractProjectMlEntityService.selectMaxDjbh();
        ContractProjectMlDTO contractProjectMlDTO = contractProjectMlDVMapStruct.toDTO(param.getContractProjectMlVO());
        ContractProjectMlDTO contractProjectMlDTO1 = contractProjectMlEntityService.saveOne(contractProjectMlDTO, newDjbh);
        ContractProjectMlVO returnContractProjectMlVO = contractProjectMlDVMapStruct.toVO(contractProjectMlDTO1);

        List<ContractProjectGlmxDTO> projectGlmxDTOS = contractProjectGlmxDVMapStruct.toDTO(param.getContractProjectGlmxVOList());
        List<ContractProjectGlmxDTO> projectGlmxDTOS1 = contractProjectGlmxEntityService.saveList(projectGlmxDTOS, newDjbh);
        List<ContractProjectGlmxVO> returnProjectGlmxVOList = contractProjectGlmxDVMapStruct.toVO(projectGlmxDTOS1);

        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.CPB,
                BillEventType.COMMONSAVE,Long.valueOf(contractProjectMlDTO1.getId())
                , contractProjectMlDTO1.getDjbh(),contractProjectMlDTO1.getXmbh(), null,DocumentStatus.QDJD.getModeCode());
        applicationEventPublisher.publishEvent(billCommonEvent);

        param.setContractProjectMlVO(returnContractProjectMlVO);
        param.setContractProjectGlmxVOList(returnProjectGlmxVOList);
        return Result.success(param);
    }

    /**
     * 修改签订信息
     * @param param 采购方案编号
     * @return 采购方案编号
     */
    @Schema(description = "修改签订信息")
    @RequestMapping(value = "/update", method = {RequestMethod.POST})
    public Result<ContractProjectBillParam> update(@RequestBody ContractProjectBillParam param) {

        String djbh = param.getContractProjectMlVO().getDjbh();
        ContractProjectMlDTO contractProjectMlDTO = contractProjectMlDVMapStruct.toDTO(param.getContractProjectMlVO());
        ContractProjectMlDTO contractProjectMlDTO1 = contractProjectMlEntityService.updateOne(contractProjectMlDTO, djbh);
        ContractProjectMlVO returnContractProjectMlVO = contractProjectMlDVMapStruct.toVO(contractProjectMlDTO1);

        List<ContractProjectGlmxDTO> projectGlmxDTOS = contractProjectGlmxDVMapStruct.toDTO(param.getContractProjectGlmxVOList());
        List<ContractProjectGlmxDTO> projectGlmxDTOS1 = contractProjectGlmxEntityService.updateList(projectGlmxDTOS, djbh);
        List<ContractProjectGlmxVO> returnProjectGlmxVOList = contractProjectGlmxDVMapStruct.toVO(projectGlmxDTOS1);

        param.setContractProjectMlVO(returnContractProjectMlVO);
        param.setContractProjectGlmxVOList(returnProjectGlmxVOList);
        return Result.success(param);
    }
    /**
     * 根据单据编号查询签订详细信息
     * @param djbh 采购方案编号
     * @return 删除结果
     */
    @Schema(description = "根据单据编号查询签订详细信息")
    @RequestMapping(value = "/queryDetailsBydjbh", method = {RequestMethod.POST})
    public Result<ContractProjectBillParam> queryDetailsBydjbh(String djbh) {
        ContractProjectMlDTO contractProjectMlDTO = contractProjectMlEntityService.findByDjbh(djbh);
        ContractProjectMlVO contractProjectMlVO = contractProjectMlDVMapStruct.toVO(contractProjectMlDTO);

        List<ContractProjectGlmxDTO> projectGlmxDTOS = contractProjectGlmxEntityService.findByDjbh(djbh);
        List<ContractProjectGlmxVO> returnProjectGlmxVOList = contractProjectGlmxDVMapStruct.toVO(projectGlmxDTOS);
        ContractProjectBillParam param = new ContractProjectBillParam();
        param.setContractProjectMlVO(contractProjectMlVO);
        param.setContractProjectGlmxVOList(returnProjectGlmxVOList);
        return Result.success(param);
    }

    /**
     * 删除签订信息
     * @param djbh 采购方案编号
     * @return 删除结果
     */
    @Schema(description = "删除签订信息")
    @RequestMapping(value = "/delete", method = {RequestMethod.POST})
    public Result<String> delete(String djbh) {

        Optional.ofNullable(contractProjectMlEntityService.findByDjbh(djbh)).ifPresent(item->{
            //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
            BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.CPB,
                    BillEventType.COMMONDELETE,Long.valueOf(item.getId())
                    , item.getDjbh(),item.getXmbh(), null,DocumentStatus.QDJD.getModeCode());
            applicationEventPublisher.publishEvent(billCommonEvent);
        });
        contractProjectMlEntityService.del(djbh);
        contractProjectGlmxEntityService.del(djbh);
        return Result.success("删除成功");
    }

    /**
     * 合同查询列表
     * @param param 采购方案编号
     * @return 删除结果
     */
    @Schema(description = "合同查询列表")
    @RequestMapping(value = "/queryContractList", method = {RequestMethod.POST})
    public Result<PageInfo<ContractProjectMlVO>> queryContractList(@RequestBody ContractProjectQryParam  param) {
        PageInfo<ContractProjectMlVO> pageInfo = contractProjectMlEntityService.queryContractList(param);
        return Result.success(pageInfo);
    }
}
