package com.gg.grp.acceptance.controller;
import com.gg.grp.acceptance.dto.AcceptanceAdvanceApplyDTO;
import com.gg.grp.acceptance.mapStruct.AcceptanceAdvanceDVMapStruct;
import com.gg.grp.acceptance.service.AcceptanceAdvanceApplyMlEntityService;
import com.gg.grp.acceptance.vo.AcceptanceAdvanceApplyMlVO;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.common.exception.GlobalException;
import com.gg.grp.construction.dto.ConstructionMlDTO;
import com.gg.grp.construction.dto.ConstructionPlanDTO;
import com.gg.grp.construction.service.ConstructionMlEntityService;
import com.gg.grp.construction.service.ConstructionPlanEntityService;
import com.gg.grp.event.model.BillCommonEvent;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

/**
* 预验收申请单目录表(JSXMK.ACCEPTANCE_ADVANCE_APPLY_ML)表控制层
*
* @author xxxxx
*/
@RestController
@RequestMapping("/yyssqgl")
@Tag(name = "预验收申请管理", description = "预验收申请管理")
@RequiredArgsConstructor
public class AcceptanceAdvanceController {

    private final AcceptanceAdvanceApplyMlEntityService acceptanceAdvanceApplyMlEntityService;
    private final AcceptanceAdvanceDVMapStruct mapStruct;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final ConstructionPlanEntityService constructionPlanEntityService;
    private final ConstructionMlEntityService constructionMlEntityService;

//    @Operation(summary = "分页查询待验收申请项目列表")
//    @PostMapping("/queryDysApplyList")
//    public Result<PageInfo<AcceptanceApplyVO>> queryDysApplyList(@RequestBody SubscribeQryParam dto) {
//        PageInfo<AcceptanceApplyVO> page = acceptanceApplyEntityService.queryDysApplyList(dto);
//        return Result.success(page);
//    }

    /**
     * 保存预验收申请信息
     * @param vo 参数类
     * @return 结果
     */
    @RequestMapping(value = "save",method = {RequestMethod.POST})
    public Result<AcceptanceAdvanceApplyMlVO> save(@RequestBody AcceptanceAdvanceApplyMlVO vo){
        String maxDjbh = acceptanceAdvanceApplyMlEntityService.selectMaxDjbh();
        AcceptanceAdvanceApplyDTO dto = mapStruct.toDTO(vo);

        ConstructionMlDTO constructionMlDTO = constructionMlEntityService.findByXmbh(vo.getXmbh());
        List<ConstructionPlanDTO> constructionPlanDTOS = constructionPlanEntityService.findByDjbh(constructionMlDTO.getDjbh());

        constructionPlanDTOS.sort((a, b) -> b.getCreateTime().compareTo(a.getCreateTime()));
        LocalDateTime createTime = constructionPlanDTOS.get(0).getCreateTime();
        LocalDateTime now = LocalDateTime.now();

        long monthsBetween = ChronoUnit.MONTHS.between(createTime, now);
        if (monthsBetween > 1) {
            throw new GlobalException("项目编号：[" + vo.getXmbh() + "]每月不能少于1条月度总结,请先前往【质量管理】补充项目月度总结！");
        }
        // 计算时间差，判断是否超过5分钟（测试环境）
//        long minutesBetween = java.time.temporal.ChronoUnit.MINUTES.between(createTime, now);
//        if (minutesBetween > 5) {
//            throw new GlobalException("项目编号[" + vo.getXmbh() + "]每5分钟不能少于1条月度总结,请先前往【质量管理】补充项目月度总结！");
//        }

        AcceptanceAdvanceApplyDTO advanceApplyDTO = acceptanceAdvanceApplyMlEntityService.saveOne(dto, maxDjbh);
        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.YYS,
                BillEventType.COMMONSAVE,Long.valueOf(advanceApplyDTO.getId())
                , advanceApplyDTO.getDjbh(),advanceApplyDTO.getXmbh(), null,DocumentStatus.YSJD.getModeCode());
        applicationEventPublisher.publishEvent(billCommonEvent);
        return Result.success(mapStruct.toVO(advanceApplyDTO));
    }

    /**
     * 修改预验收申请信息
     * @param vo 参数类
     * @return 结果
     */
    @RequestMapping(value = "update",method = {RequestMethod.POST})
    public Result<AcceptanceAdvanceApplyMlVO> update(@RequestBody AcceptanceAdvanceApplyMlVO vo){
        String djbh = vo.getDjbh();
        AcceptanceAdvanceApplyDTO dto = mapStruct.toDTO(vo);
        AcceptanceAdvanceApplyDTO advanceApplyDTO = acceptanceAdvanceApplyMlEntityService.updateOne(dto, djbh);
        return Result.success(mapStruct.toVO(advanceApplyDTO));
    }

    /**
     * 根据单据编号查询预验收申请信息
     * @param djbh 参数类
     * @return 结果
     */
    @RequestMapping(value = "findByDjbh",method = {RequestMethod.POST})
    public Result<AcceptanceAdvanceApplyMlVO> findByDjbh( String djbh ){
        AcceptanceAdvanceApplyDTO advanceApplyDTO = acceptanceAdvanceApplyMlEntityService.findByDjbh(djbh);
        return Result.success(mapStruct.toVO(advanceApplyDTO));
    }

    /**
     * 删除保存预验收申请信息
     * @param djbh 参数类
     * @return 结果
     */
    @RequestMapping(value = "delete",method = {RequestMethod.POST})
    public Result<AcceptanceAdvanceApplyMlVO> delete( String djbh ){
        Optional.ofNullable(acceptanceAdvanceApplyMlEntityService.findByDjbh(djbh)).ifPresent(item->{
            //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
            BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.YYS,
                    BillEventType.COMMONDELETE,Long.valueOf(item.getId())
                    , item.getDjbh(),item.getXmbh(), null,DocumentStatus.YSJD.getModeCode());
            applicationEventPublisher.publishEvent(billCommonEvent);
        });
        acceptanceAdvanceApplyMlEntityService.del(djbh);
        return Result.success("删除成功");
    }

}
