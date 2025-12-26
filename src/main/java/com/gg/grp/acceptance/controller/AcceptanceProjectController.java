package com.gg.grp.acceptance.controller;

import com.gg.grp.acceptance.dto.AcceptanceApplyDTO;
import com.gg.grp.acceptance.dto.AcceptanceProjectDTO;
import com.gg.grp.acceptance.mapStruct.AcceptanceApplyDVMapStruct;
import com.gg.grp.acceptance.mapStruct.AcceptanceProjectDVMapStruct;
import com.gg.grp.acceptance.service.AcceptanceApplyEntityService;
import com.gg.grp.acceptance.service.AcceptanceProjectEntityService;
import com.gg.grp.acceptance.vo.AcceptanceApplyVO;
import com.gg.grp.acceptance.vo.AcceptanceProjectVO;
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
 * @createTime: 2025/12/17 11:19
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/xmysgl")
@Tag(name = "项目验收管理", description = "项目验收管理")
public class AcceptanceProjectController {

    @Autowired
    private AcceptanceProjectEntityService acceptanceProjectEntityService;
    @Autowired
    private AcceptanceProjectDVMapStruct acceptanceProjectDVMapStruct;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    @Operation(summary = "分页查询待项目验收列表")
    @PostMapping("/queryDxmysList")
    public Result<PageInfo<AcceptanceProjectVO>> queryDysApplyList(@RequestBody SubscribeQryParam dto) {
        PageInfo<AcceptanceProjectVO> page = acceptanceProjectEntityService.queryDxmysList(dto);
        return Result.success(page);
    }

    /**
     * 保存项目验收申请信息
     * @param acceptanceApplyVO 参数类
     * @return 结果
     */
    @RequestMapping(value = "save",method = {RequestMethod.POST})
    public Result<AcceptanceProjectVO> save(@RequestBody AcceptanceProjectVO acceptanceApplyVO){
        String maxDjbh = acceptanceProjectEntityService.selectMaxDjbh();
        AcceptanceProjectDTO dto = acceptanceProjectDVMapStruct.toDTO(acceptanceApplyVO);
        AcceptanceProjectDTO acceptanceProjectDTO = acceptanceProjectEntityService.saveOne(dto, maxDjbh);
        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.PAB,
                BillEventType.COMMONSAVE,Long.valueOf(acceptanceProjectDTO.getId())
                , acceptanceProjectDTO.getDjbh(),acceptanceProjectDTO.getXmbh(), null,DocumentStatus.YSJD.getModeCode());
        applicationEventPublisher.publishEvent(billCommonEvent);
        return Result.success(acceptanceProjectDVMapStruct.toVO(acceptanceProjectDTO));
    }

    /**
     * 修改项目验收申请信息
     * @param acceptanceApplyVO 参数类
     * @return 结果
     */
    @RequestMapping(value = "update",method = {RequestMethod.POST})
    public Result<AcceptanceProjectVO> update(@RequestBody AcceptanceProjectVO acceptanceApplyVO){
        String djbh = acceptanceApplyVO.getDjbh();
        AcceptanceProjectDTO dto = acceptanceProjectDVMapStruct.toDTO(acceptanceApplyVO);
        AcceptanceProjectDTO acceptanceProjectDTO = acceptanceProjectEntityService.updateOne(dto, djbh);
        return Result.success(acceptanceProjectDVMapStruct.toVO(acceptanceProjectDTO));
    }

    /**
     * 根据单据编号查询项目验收申请信息
     * @param djbh 参数类
     * @return 结果
     */
    @RequestMapping(value = "findByDjbh",method = {RequestMethod.POST})
    public Result<AcceptanceProjectVO> findByDjbh( String djbh ){
        AcceptanceProjectDTO acceptanceApplyDTO = acceptanceProjectEntityService.findByDjbh(djbh);
        return Result.success(acceptanceProjectDVMapStruct.toVO(acceptanceApplyDTO));
    }

    /**
     * 删除项目验收申请信息
     * @param djbh 参数类
     * @return 结果
     */
    @RequestMapping(value = "delete",method = {RequestMethod.POST})
    public Result<AcceptanceApplyVO> delete( String djbh ){
        Optional.ofNullable(acceptanceProjectEntityService.findByDjbh(djbh)).ifPresent(item->{
            //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
            BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.PAB,
                    BillEventType.COMMONDELETE,Long.valueOf(item.getId())
                    , item.getDjbh(),item.getXmbh(), null,DocumentStatus.YSJD.getModeCode());
            applicationEventPublisher.publishEvent(billCommonEvent);
        });
        acceptanceProjectEntityService.del(djbh);
        return Result.success("删除成功");
    }

}
