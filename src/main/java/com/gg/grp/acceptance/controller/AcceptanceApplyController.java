package com.gg.grp.acceptance.controller;

import com.gg.grp.acceptance.dto.AcceptanceApplyDTO;
import com.gg.grp.acceptance.mapStruct.AcceptanceApplyDVMapStruct;
import com.gg.grp.acceptance.service.AcceptanceApplyEntityService;
import com.gg.grp.acceptance.vo.AcceptanceApplyVO;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.event.model.BillCommonEvent;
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
 * @createTime: 2025/12/16 18:02
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/yssqgl")
@Tag(name = "验收申请管理", description = "验收申请管理")
public class AcceptanceApplyController {

    @Autowired
    private AcceptanceApplyEntityService acceptanceApplyEntityService;
    @Autowired
    private AcceptanceApplyDVMapStruct acceptanceApplyDVMapStruct;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    @Operation(summary = "分页查询待预验收申请项目列表")
    @PostMapping("/queryDyysApplyList")
    public Result<PageInfo<AcceptanceApplyVO>> queryDyysApplyList(@RequestBody SubscribeQryParam dto) {
        PageInfo<AcceptanceApplyVO> page = acceptanceApplyEntityService.queryDyysApplyList(dto);
        return Result.success(page);
    }

    @Operation(summary = "分页查询待验收申请项目列表")
    @PostMapping("/queryDysApplyList")
    public Result<PageInfo<AcceptanceApplyVO>> queryDysApplyList(@RequestBody SubscribeQryParam dto) {
        PageInfo<AcceptanceApplyVO> page = acceptanceApplyEntityService.queryDysApplyList(dto);
        return Result.success(page);
    }

    /**
     * 保存验收申请信息
     * @param acceptanceApplyVO 参数类
     * @return 结果
     */
    @RequestMapping(value = "save",method = {RequestMethod.POST})
    public Result<AcceptanceApplyVO> save(@RequestBody AcceptanceApplyVO acceptanceApplyVO){
        String maxDjbh = acceptanceApplyEntityService.selectMaxDjbh();
        AcceptanceApplyDTO dto = acceptanceApplyDVMapStruct.toDTO(acceptanceApplyVO);
        AcceptanceApplyDTO acceptanceApplyDTO = acceptanceApplyEntityService.saveOne(dto, maxDjbh);
        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.AAB,
                BillEventType.COMMONSAVE,Long.valueOf(acceptanceApplyDTO.getId())
                , acceptanceApplyDTO.getDjbh(),acceptanceApplyDTO.getXmbh(), null,DocumentStatus.YSJD.getModeCode());
        applicationEventPublisher.publishEvent(billCommonEvent);
        return Result.success(acceptanceApplyDVMapStruct.toVO(acceptanceApplyDTO));
    }

    /**
     * 修改验收申请信息
     * @param acceptanceApplyVO 参数类
     * @return 结果
     */
    @RequestMapping(value = "update",method = {RequestMethod.POST})
    public Result<AcceptanceApplyVO> update(@RequestBody AcceptanceApplyVO acceptanceApplyVO){
        String djbh = acceptanceApplyVO.getDjbh();
        AcceptanceApplyDTO dto = acceptanceApplyDVMapStruct.toDTO(acceptanceApplyVO);
        AcceptanceApplyDTO acceptanceApplyDTO = acceptanceApplyEntityService.updateOne(dto, djbh);
        return Result.success(acceptanceApplyDVMapStruct.toVO(acceptanceApplyDTO));
    }

    /**
     * 根据单据编号查询验收申请信息
     * @param djbh 参数类
     * @return 结果
     */
    @RequestMapping(value = "findByDjbh",method = {RequestMethod.POST})
    public Result<AcceptanceApplyVO> findByDjbh( String djbh ){
        AcceptanceApplyDTO acceptanceApplyDTO = acceptanceApplyEntityService.findByDjbh(djbh);
        return Result.success(acceptanceApplyDVMapStruct.toVO(acceptanceApplyDTO));
    }

    /**
     * 删除验收申请信息
     * @param djbh 参数类
     * @return 结果
     */
    @RequestMapping(value = "delete",method = {RequestMethod.POST})
    public Result<AcceptanceApplyVO> delete( String djbh ){
        Optional.ofNullable(acceptanceApplyEntityService.findByDjbh(djbh)).ifPresent(item->{
            //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
            BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.AAB,
                    BillEventType.COMMONDELETE,Long.valueOf(item.getId())
                    , item.getDjbh(),item.getXmbh(), null,DocumentStatus.YSJD.getModeCode());
            applicationEventPublisher.publishEvent(billCommonEvent);
        });
        acceptanceApplyEntityService.del(djbh);
        return Result.success("删除成功");
    }


}
