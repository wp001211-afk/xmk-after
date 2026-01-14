package com.gg.grp.acceptance.controller;

import com.gg.grp.acceptance.Param.AcceptanceProjectBillParam;
import com.gg.grp.acceptance.dto.AcceptanceApplyDTO;
import com.gg.grp.acceptance.dto.AcceptanceProjectDTO;
import com.gg.grp.acceptance.dto.AcceptanceProjectMxxxDTO;
import com.gg.grp.acceptance.mapStruct.AcceptanceApplyDVMapStruct;
import com.gg.grp.acceptance.mapStruct.AcceptanceProjectDVMapStruct;
import com.gg.grp.acceptance.mapStruct.AcceptanceProjectMxxxDVMapStruct;
import com.gg.grp.acceptance.service.AcceptanceApplyEntityService;
import com.gg.grp.acceptance.service.AcceptanceProjectEntityService;
import com.gg.grp.acceptance.service.AcceptanceProjectMxxxEntityService;
import com.gg.grp.acceptance.vo.AcceptanceApplyVO;
import com.gg.grp.acceptance.vo.AcceptanceProjectMxxxVO;
import com.gg.grp.acceptance.vo.AcceptanceProjectVO;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.event.model.BillOneToManyEvent;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2025/12/17 11:19
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/xmysgl")
@Tag(name = "项目验收管理", description = "项目验收管理")
@RequiredArgsConstructor
public class AcceptanceProjectController {


    private final AcceptanceProjectEntityService acceptanceProjectEntityService;

    private final AcceptanceProjectDVMapStruct acceptanceProjectDVMapStruct;

    private final ApplicationEventPublisher applicationEventPublisher;

    private final AcceptanceProjectMxxxDVMapStruct acceptanceProjectMxxxDVMapStruct;

    private final AcceptanceProjectMxxxEntityService acceptanceProjectMxxxEntityService;

    @Operation(summary = "分页查询待项目验收列表")
    @PostMapping("/queryDxmysList")
    public Result<PageInfo<AcceptanceProjectVO>> queryDysApplyList(@RequestBody SubscribeQryParam dto) {
        PageInfo<AcceptanceProjectVO> page = acceptanceProjectEntityService.queryDxmysList(dto);
        return Result.success(page);
    }

    /**
     * 保存项目验收申请信息
     * @param param 参数类
     * @return 结果
     */
    @Operation(description = "保存多条项目验收")
    @RequestMapping(value = "save",method = {RequestMethod.POST})
    public Result<AcceptanceProjectBillParam> save(@RequestBody AcceptanceProjectBillParam param){
        //TODO  待讨论，1.一个验收单据对应多条项目的合同信息 2.一个验收单只能做一个项目中的合同单据
        String maxDjbh = acceptanceProjectEntityService.selectMaxDjbh();

        AcceptanceProjectDTO dto = acceptanceProjectDVMapStruct.toDTO(param.getBaseInfo());
        AcceptanceProjectDTO acceptanceProjectDTO = acceptanceProjectEntityService.saveOne(dto, maxDjbh);
        AcceptanceProjectVO returnAcceptanceProjectVO = acceptanceProjectDVMapStruct.toVO(acceptanceProjectDTO);

        List<AcceptanceProjectMxxxDTO> mxxxDTOList = acceptanceProjectMxxxDVMapStruct.toDTO(param.getXmxxListVO());
        List<AcceptanceProjectMxxxDTO> mxxxDTOS = acceptanceProjectMxxxEntityService.saveList(mxxxDTOList, maxDjbh);
        List<AcceptanceProjectMxxxVO> returnMxxxDTOS = acceptanceProjectMxxxDVMapStruct.toVO(mxxxDTOS);
        //TODO 修改为一对多，可能一个验收但验收多条项目中的单据
        List<String> xmbhList = mxxxDTOS.stream().map(AcceptanceProjectMxxxDTO::getXmbh).collect(Collectors.toList());
        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
        BillOneToManyEvent billCommonEvent = new BillOneToManyEvent(this, DocumentStatus.PAB,
                BillEventType.COMONETOMANYSAVE,Long.valueOf(acceptanceProjectDTO.getId())
                , acceptanceProjectDTO.getDjbh(),xmbhList, null,DocumentStatus.YSJD.getModeCode());
        applicationEventPublisher.publishEvent(billCommonEvent);

        param.setBaseInfo(returnAcceptanceProjectVO);
        param.setXmxxListVO(returnMxxxDTOS);
        return Result.success(param);
    }

    /**
     * 修改项目验收申请信息
     * @param param 参数类
     * @return 结果
     */
    @RequestMapping(value = "update",method = {RequestMethod.POST})
    public Result<AcceptanceProjectBillParam> update(@RequestBody AcceptanceProjectBillParam param){
        String djbh = param.getBaseInfo().getDjbh();
        AcceptanceProjectDTO dto = acceptanceProjectDVMapStruct.toDTO(param.getBaseInfo());
        AcceptanceProjectDTO acceptanceProjectDTO = acceptanceProjectEntityService.updateOne(dto, djbh);
        AcceptanceProjectVO returnAcceptanceProjectVO = acceptanceProjectDVMapStruct.toVO(acceptanceProjectDTO);

        List<AcceptanceProjectMxxxDTO> mxxxDTOList = acceptanceProjectMxxxDVMapStruct.toDTO(param.getXmxxListVO());
        List<AcceptanceProjectMxxxDTO> mxxxDTOS = acceptanceProjectMxxxEntityService.updateList(mxxxDTOList, djbh);
        List<AcceptanceProjectMxxxVO> returnMxxxDTOS = acceptanceProjectMxxxDVMapStruct.toVO(mxxxDTOS);

        param.setBaseInfo(returnAcceptanceProjectVO);
        param.setXmxxListVO(returnMxxxDTOS);
        return Result.success(param);
    }

    /**
     * 根据单据编号查询项目验收申请信息
     * @param djbh 参数类
     * @return 结果
     */
    @RequestMapping(value = "findByDjbh",method = {RequestMethod.POST})
    public Result<AcceptanceProjectBillParam> findByDjbh( String djbh ){

        AcceptanceProjectBillParam param = new AcceptanceProjectBillParam();
        AcceptanceProjectDTO acceptanceApplyDTO = acceptanceProjectEntityService.findByDjbh(djbh);
        AcceptanceProjectVO returnAcceptanceProjectVO = acceptanceProjectDVMapStruct.toVO(acceptanceApplyDTO);

        List<AcceptanceProjectMxxxDTO> mxxxDTOList = acceptanceProjectMxxxEntityService.findByDjbh(djbh);
        List<AcceptanceProjectMxxxVO> returnMxxxDTOS = acceptanceProjectMxxxDVMapStruct.toVO(mxxxDTOList);
        param.setBaseInfo(returnAcceptanceProjectVO);
        param.setXmxxListVO(returnMxxxDTOS);
        return Result.success(param);
    }

    /**
     * 删除项目验收申请信息
     * @param djbh 参数类
     * @return 结果
     */
    @RequestMapping(value = "delete",method = {RequestMethod.POST})
    public Result<AcceptanceApplyVO> delete( String djbh ){
        Optional.ofNullable(acceptanceProjectEntityService.findByDjbh(djbh)).ifPresent(item->{
            List<AcceptanceProjectMxxxDTO> acceptanceProjectMxxxDTOS = acceptanceProjectMxxxEntityService.findByDjbh(djbh);
            List<String> xmbhList = acceptanceProjectMxxxDTOS.stream().map(AcceptanceProjectMxxxDTO::getXmbh).collect(Collectors.toList());
            //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
            if (xmbhList!=null&&xmbhList.size()>0){
                BillOneToManyEvent billCommonEvent = new BillOneToManyEvent(this, DocumentStatus.PAB,
                        BillEventType.COMONETOMANDELETE,Long.valueOf(item.getId())
                        , item.getDjbh(),xmbhList, null,DocumentStatus.YSJD.getModeCode());
                applicationEventPublisher.publishEvent(billCommonEvent);
            }
        });
        acceptanceProjectEntityService.del(djbh);
        acceptanceProjectMxxxEntityService.del(djbh);
        return Result.success("删除成功");
    }

    @Operation(summary = "分页查询项目已验收列表")
    @PostMapping("/queryXmyysList")
    public Result<PageInfo<AcceptanceProjectVO>> queryYysApplyList(@RequestBody SubscribeQryParam dto) {
        PageInfo<AcceptanceProjectVO> page = acceptanceProjectEntityService.queryYysApplyList(dto);
        return Result.success(page);
    }

}
