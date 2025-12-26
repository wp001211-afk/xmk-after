package com.gg.grp.paymentProject.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.paymentProject.dto.PayProjectMlDTO;
import com.gg.grp.paymentProject.mapStruct.PayProjectMlDVMapStruct;
import com.gg.grp.paymentProject.param.PayParam;
import com.gg.grp.paymentProject.service.PayProjectMlEntityService;
import com.gg.grp.paymentProject.vo.PayProjectMlVO;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * @author: WangPeng
 * @createTime: 2025/12/18 14:02
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/paymentProject")
@Tag(name = "项目支付管理", description = "项目支付管理")
public class PayProjectController {
    @Autowired
    private PayProjectMlEntityService payProjectMlEntityService;
    @Autowired
    private PayProjectMlDVMapStruct payProjectMlDVMapStruct;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    @Operation(summary = "分页查询待验收申请项目列表")
    @PostMapping("/queryDysApplyList")
    public Result<PageInfo<PayProjectMlVO>> queryDysApplyList(@RequestBody PayParam param) {
        PageInfo<PayProjectMlVO> page = payProjectMlEntityService.queryNeedPayList(param);
        return Result.success(page);
    }

    /**
     * 保存项目支付管理
     * @param payProjectMlVO 参数类
     * @return 结果
     */
    @RequestMapping(value = "save",method = {RequestMethod.POST})
    public Result<PayProjectMlVO> save(@RequestBody PayProjectMlVO payProjectMlVO){
        String maxDjbh = payProjectMlEntityService.selectMaxDjbh();
        PayProjectMlDTO dto = payProjectMlDVMapStruct.toDTO(payProjectMlVO);
        PayProjectMlDTO payProjectMlDTO = payProjectMlEntityService.saveOne(dto, maxDjbh);
        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.PPB,
                BillEventType.COMMONSAVE,Long.valueOf(payProjectMlDTO.getId())
                , payProjectMlDTO.getDjbh(),payProjectMlDTO.getXmbh(), null,DocumentStatus.ZFJD.getModeCode());
        applicationEventPublisher.publishEvent(billCommonEvent);
        return Result.success(payProjectMlDVMapStruct.toVO(payProjectMlDTO));
    }

    /**
     * 修改项目支付管理
     * @param payProjectMlVO 参数类
     * @return 结果
     */
    @RequestMapping(value = "update",method = {RequestMethod.POST})
    public Result<PayProjectMlVO> update(@RequestBody PayProjectMlVO payProjectMlVO){
        String djbh = payProjectMlVO.getDjbh();
        PayProjectMlDTO dto = payProjectMlDVMapStruct.toDTO(payProjectMlVO);
        PayProjectMlDTO acceptanceApplyDTO = payProjectMlEntityService.updateOne(dto, djbh);
        return Result.success(payProjectMlDVMapStruct.toVO(acceptanceApplyDTO));
    }

    /**
     * 根据单据编号查询项目支付管理
     * @param djbh 参数类
     * @return 结果
     */
    @RequestMapping(value = "findByDjbh",method = {RequestMethod.POST})
    public Result<PayProjectMlVO> findByDjbh( String djbh ){
        PayProjectMlDTO acceptanceApplyDTO = payProjectMlEntityService.findByDjbh(djbh);
        return Result.success(payProjectMlDVMapStruct.toVO(acceptanceApplyDTO));
    }

    /**
     * 删除项目支付管理
     * @param djbh 参数类
     * @return 结果
     */
    @RequestMapping(value = "delete",method = {RequestMethod.POST})
    public Result<PayProjectMlVO> delete( String djbh ){
        Optional.ofNullable(payProjectMlEntityService.findByDjbh(djbh)).ifPresent(item->{
            //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
            BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.PPB,
                    BillEventType.COMMONDELETE,Long.valueOf(item.getId())
                    , item.getDjbh(),item.getXmbh(), null,DocumentStatus.ZFJD.getModeCode());
            applicationEventPublisher.publishEvent(billCommonEvent);
        });
        payProjectMlEntityService.del(djbh);
        return Result.success("删除成功");
    }

}
