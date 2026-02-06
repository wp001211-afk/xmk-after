package com.gg.grp.contract.controller;

import com.gg.grp.acceptance.dto.AcceptanceApplyDTO;
import com.gg.grp.acceptance.vo.AcceptanceApplyVO;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.contract.dto.ContractProjectGlmxDTO;
import com.gg.grp.contract.dto.ContractRecordMlDTO;
import com.gg.grp.contract.dto.ContractRecordQrsxxDTO;
import com.gg.grp.contract.mapStruct.ContractRecordDVMapStruct;
import com.gg.grp.contract.mapStruct.ContractRecordQrsxxDVMapStruct;
import com.gg.grp.contract.model.ContractRecordQrsxxEntity;
import com.gg.grp.contract.param.ContractRecordBillParam;
import com.gg.grp.contract.service.ContractProjectGlmxEntityService;
import com.gg.grp.contract.service.ContractRecordMlEntityService;
import com.gg.grp.contract.service.ContractRecordQrsxxEntityService;
import com.gg.grp.contract.vo.ContractRecordMlVO;
import com.gg.grp.contract.vo.ContractRecordQrsxxVO;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.paymentProject.param.PayParam;
import com.gg.grp.procurement.service.IConfirmationNoticeService;
import com.gg.grp.procurement.service.impl.ConfirmationNoticeServiceImpl;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * @author: WangPeng
 * @createTime: 2025/12/18 20:09
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/contractRecord")
@Tag(name = "合同备案管理", description = "合同备案管理")
public class ContractRecordController {

    @Autowired
    private ContractRecordMlEntityService contractRecordMlEntityService;
    @Autowired
    private ContractRecordQrsxxEntityService contractRecordQrsxxEntityService;
    @Autowired
    private ContractRecordDVMapStruct contractRecordDVMapStruct;
    @Autowired
    private ContractRecordQrsxxDVMapStruct contractRecordQrsxxDVMapStruct;
    @Autowired
    private IConfirmationNoticeService confirmationNoticeService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private ContractProjectGlmxEntityService contractProjectGlmxEntityService;

    /**
     * 查询待备案合同列表
     * @param dto 参数类
     * @return 结果
     */
    @Operation(summary = "分页查询待备案合同列表")
    @PostMapping("/queryNeedRecordList")
    public Result<PageInfo<ContractRecordMlVO>> queryDysApplyList(@RequestBody PayParam dto) {
        PageInfo<ContractRecordMlVO> page = contractRecordMlEntityService.queryNeedRecordList(dto);
        return Result.success(page);
    }

    /**
     * 根据合同编号查询备案详情
     * @param htbh 参数类
     * @return 详情
     */
    @Operation(summary = "根据合同编号查询备案详情")
    @PostMapping("/queryRecordDetailByHtbh")
    public Result<ContractRecordBillParam> queryRecordDetailByHtbh(String  htbh) {
        ContractRecordMlDTO dto =contractRecordMlEntityService.findByHtbh(htbh);
        ContractRecordBillParam param = new ContractRecordBillParam();
        if (dto == null){
            ContractRecordMlVO contractRecordMlVO = contractRecordMlEntityService.findBaseInfoByHtbh(htbh);
            contractRecordMlVO.setShzt(1);
            contractRecordMlVO.setState("1");
            String cgfabh = contractRecordMlVO.getCgfabh();
            ContractRecordQrsxxVO  contractRecordQrsxxVO = confirmationNoticeService.findByCgfabh(cgfabh);
            param.setContractRecordQrsxxVO(contractRecordQrsxxVO);
            param.setContractRecordMlVO(contractRecordMlVO);
            return Result.success(param);
        }else {
            ContractRecordMlVO vo = contractRecordDVMapStruct.toVO(dto);
            ContractRecordQrsxxDTO recordQrsxxDTO = contractRecordQrsxxEntityService.findByDjbh(dto.getDjbh());
            ContractRecordQrsxxVO recordQrsxxVO = contractRecordQrsxxDVMapStruct.toVO(recordQrsxxDTO);
            param.setContractRecordQrsxxVO(recordQrsxxVO);
            param.setContractRecordMlVO(vo);
            return Result.success(param);
        }
    }

    /**
     * 保存备案详情信息
     * @param param 参数类
     * @return 结果
     */
    @RequestMapping(value = "save",method = {RequestMethod.POST})
    public Result<ContractRecordBillParam> save(@RequestBody ContractRecordBillParam param){
        String maxDjbh = contractRecordMlEntityService.selectMaxDjbh();
        ContractRecordMlVO contractRecordMlVO = param.getContractRecordMlVO();
        ContractRecordMlDTO contractRecordMlDTO = contractRecordDVMapStruct.toDTO(contractRecordMlVO);
        ContractRecordMlDTO returnContractRecordMlDTO = contractRecordMlEntityService.saveOne(contractRecordMlDTO, maxDjbh);
        ContractRecordMlVO returnContractRecordMlVO = contractRecordDVMapStruct.toVO(returnContractRecordMlDTO);

        ContractRecordQrsxxVO contractRecordQrsxxVO = param.getContractRecordQrsxxVO();
        ContractRecordQrsxxDTO contractRecordQrsxxDTO = contractRecordQrsxxDVMapStruct.toDTO(contractRecordQrsxxVO);
        ContractRecordQrsxxDTO returnContractRecordQrsxxDTO = contractRecordQrsxxEntityService.saveOne(contractRecordQrsxxDTO, maxDjbh);
        ContractRecordQrsxxVO returnContractRecordQrsxxVO = contractRecordQrsxxDVMapStruct.toVO(returnContractRecordQrsxxDTO);
        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.CRB,
                BillEventType.COMMONSAVE,Long.valueOf(returnContractRecordMlDTO.getId())
                , returnContractRecordMlDTO.getDjbh(),returnContractRecordMlDTO.getXmbh(), null,DocumentStatus.QDJD.getModeCode());
        applicationEventPublisher.publishEvent(billCommonEvent);
        param.setContractRecordMlVO(returnContractRecordMlVO);
        param.setContractRecordQrsxxVO(returnContractRecordQrsxxVO);

        return Result.success(param);
    }

    /**
     * 修改备案详情信息
     * @param param 参数类
     * @return 结果
     */
    @RequestMapping(value = "update",method = {RequestMethod.POST})
    public Result<ContractRecordBillParam> update(@RequestBody ContractRecordBillParam param){

        ContractRecordMlVO contractRecordMlVO = param.getContractRecordMlVO();
        String djbh = contractRecordMlVO.getDjbh();
        ContractRecordMlDTO contractRecordMlDTO = contractRecordDVMapStruct.toDTO(contractRecordMlVO);
        ContractRecordMlDTO returnContractRecordMlDTO = contractRecordMlEntityService.updateOne(contractRecordMlDTO, djbh);
        ContractRecordMlVO returnContractRecordMlVO = contractRecordDVMapStruct.toVO(returnContractRecordMlDTO);

        ContractRecordQrsxxVO contractRecordQrsxxVO = param.getContractRecordQrsxxVO();
        ContractRecordQrsxxDTO contractRecordQrsxxDTO = contractRecordQrsxxDVMapStruct.toDTO(contractRecordQrsxxVO);
        ContractRecordQrsxxDTO returnContractRecordQrsxxDTO = contractRecordQrsxxEntityService.updateOne(contractRecordQrsxxDTO, djbh);
        ContractRecordQrsxxVO returnContractRecordQrsxxVO = contractRecordQrsxxDVMapStruct.toVO(returnContractRecordQrsxxDTO);

        param.setContractRecordMlVO(returnContractRecordMlVO);
        param.setContractRecordQrsxxVO(returnContractRecordQrsxxVO);

        return Result.success(param);
    }

    /**
     * 根据单据编号查询备案详情信息
     * @param djbh 参数类
     * @return 结果
     */
    @RequestMapping(value = "findByDjbh",method = {RequestMethod.POST})
    public Result<ContractRecordBillParam> findByDjbh( String djbh ){
        ContractRecordMlDTO contractRecordMlDTO = contractRecordMlEntityService.findByDjbh(djbh);
        ContractRecordMlVO returnContractRecordMlVO = contractRecordDVMapStruct.toVO(contractRecordMlDTO);

        ContractRecordQrsxxDTO contractRecordQrsxxDTO = contractRecordQrsxxEntityService.findByDjbh(djbh);
        ContractRecordQrsxxVO returnContractRecordQrsxxVO = contractRecordQrsxxDVMapStruct.toVO(contractRecordQrsxxDTO);

        ContractRecordBillParam param = new ContractRecordBillParam();
        param.setContractRecordMlVO(returnContractRecordMlVO);
        param.setContractRecordQrsxxVO(returnContractRecordQrsxxVO);

        return Result.success(param);
    }

    /**
     * 删除备案详情信息
     * @param djbh 参数类
     * @return 结果
     */
    @RequestMapping(value = "delete",method = {RequestMethod.POST})
    public Result<ContractRecordBillParam> delete( String djbh ){
        Optional<ContractRecordMlDTO> recordMlDTO = Optional.ofNullable(contractRecordMlEntityService.findByDjbh(djbh));
        ContractProjectGlmxDTO contractProjectGlmxDTO = contractProjectGlmxEntityService.findByHtbh(recordMlDTO.get().getHtbh());
        contractProjectGlmxDTO.setIsBeiAn(false);
        contractProjectGlmxEntityService.updateByHtbh(recordMlDTO.get().getHtbh(), contractProjectGlmxDTO);
        recordMlDTO.ifPresent(item->{
            //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
            BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.CRB,
                    BillEventType.COMMONDELETE,Long.valueOf(item.getId())
                    , item.getDjbh(),item.getXmbh(), null,DocumentStatus.CGZBJD.getModeCode());
            applicationEventPublisher.publishEvent(billCommonEvent);
        });
        contractRecordMlEntityService.del(djbh);
        contractRecordQrsxxEntityService.del(djbh);
        return Result.success("删除成功");
    }


}
