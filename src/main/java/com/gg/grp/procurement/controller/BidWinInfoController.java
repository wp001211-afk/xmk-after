package com.gg.grp.procurement.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.utils.UpdateAttachmentRelUtils;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.procurement.model.dto.BidDocumentUploadDTO;
import com.gg.grp.procurement.model.dto.BidWinInfoDTO;
import com.gg.grp.procurement.model.pojo.BidDocumentUpload;
import com.gg.grp.procurement.model.pojo.BidWinInfo;
import com.gg.grp.procurement.model.vo.BidWinInfoVO;
import com.gg.grp.procurement.service.IBidWinInfoService;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * 中标信息录入表Controller
 *  @author shan
 */
@Tag(name = "中标信息录入管理")
@RestController
@RequestMapping("/bidWinInfo")
public class BidWinInfoController {

    private static final String DATE_PATTERN = "yyyy-MM-dd";

    @Autowired
    private IBidWinInfoService bidWinInfoService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    @Operation(summary = "分页查询待开标信息列表")
    @PostMapping("/queryDkbList")
    public Result<PageInfo<BidWinInfoVO>> queryDkbList(@RequestBody SubscribeQryParam dto) {
        PageInfo<BidWinInfoVO> page = bidWinInfoService.queryDkbList(dto);
        return Result.success(page);
    }


    @Operation(summary = "分页查询中标信息录入列表")
    @PostMapping("/page")
    public Result<IPage<BidWinInfoVO>> page(@RequestBody BidWinInfoDTO dto) {
        IPage<BidWinInfoVO> page = bidWinInfoService.selectBidWinInfoPage(dto);
        return Result.success(page);
    }

    @Operation(summary = "获取中标信息录入详情")
    @PostMapping("/djbh")
    public Result<BidWinInfoVO> getInfo(
            @Parameter(description = "单据编号") String djbh) {
        BidWinInfoVO vo = bidWinInfoService.selectBidWinInfoByDjbh(djbh);
        if (vo == null) {
            return Result.error("中标信息录入不存在");
        }
        return Result.success(vo);
    }

    @Operation(summary = "新增中标信息录入")
    @PostMapping("/add")
    public Result<BidWinInfoVO> add(@Validated @RequestBody BidWinInfoDTO requestDTO) {
        BidWinInfo entity = new BidWinInfo();
        BeanUtils.copyProperties(requestDTO, entity);
        String djbh = bidWinInfoService.generateBillCode();
        entity.setDjbh(djbh);
        entity.setGsdm(LoginInfo.getCurrCorpCode());
        if (!fillDate(requestDTO, entity)) {
            return Result.error("开标日期格式错误，请使用 yyyy-MM-dd");
        }
        UpdateAttachmentRelUtils.updateRel(BillnoType.KBD, djbh);
        boolean result = bidWinInfoService.insertBidWinInfo(entity);
        if (!result || entity.getDjbh() == null) {
            return Result.error("新增失败");
        }
        BidWinInfoVO vo = bidWinInfoService.selectBidWinInfoByDjbh(entity.getDjbh());
        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.KBD,
                BillEventType.COMMONSAVE,vo.getWinId()
                , vo.getDjbh(),vo.getXmbh(), null,DocumentStatus.CGZBJG.getModeCode());
        applicationEventPublisher.publishEvent(billCommonEvent);
        return vo != null ? Result.success(vo) : Result.error("新增成功，但查询返回为空");
    }

    @Operation(summary = "修改中标信息录入")
    @PostMapping("/edit")
    public Result<BidWinInfoVO> edit(@Validated @RequestBody BidWinInfoDTO requestDTO) {
        if (!StringUtils.hasText(requestDTO.getDjbh())) {
            return Result.error("单据编号不能为空");
        }
        BidWinInfo entity = new BidWinInfo();
        BeanUtils.copyProperties(requestDTO, entity);
        if (!StringUtils.hasText(entity.getGsdm())) {
            entity.setGsdm(LoginInfo.getCurrCorpCode());
        }
        if (!fillDate(requestDTO, entity)) {
            return Result.error("开标日期格式错误，请使用 yyyy-MM-dd");
        }
        UpdateAttachmentRelUtils.updateRel(BillnoType.KBD, entity.getDjbh());
        boolean result = bidWinInfoService.updateBidWinInfo(entity);
        if (!result) {
            return Result.error("修改失败");
        }
        BidWinInfoVO vo = bidWinInfoService.selectBidWinInfoByDjbh(entity.getDjbh());
        return vo != null ? Result.success(vo) : Result.error("修改成功，但查询返回为空");
    }

    @Operation(summary = "批量删除中标信息录入")
    @PostMapping("/bachDelete")
    public Result<String> remove(@RequestBody String[] djbhs) {
        if (djbhs == null || djbhs.length == 0) {
            return Result.error("请选择要删除的数据");
        }
        boolean result = bidWinInfoService.deleteBidWinInfoByDjbhs(djbhs);
        return result ? Result.success("删除成功") : Result.error("删除失败");
    }

    @Operation(summary = "删除单个中标信息录入")
    @PostMapping("/delete")
    public Result<String> removeOne(@Parameter(description = "单据编号") String djbh) {
        Optional.ofNullable(bidWinInfoService.selectBidWinInfoByDjbh(djbh)).ifPresent(item->{
            //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
            BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.KBD,
                    BillEventType.COMMONDELETE,item.getWinId()
                    , item.getDjbh(),item.getXmbh(), null,DocumentStatus.CGZBJG.getModeCode());
            applicationEventPublisher.publishEvent(billCommonEvent);
        });
        boolean result = bidWinInfoService.deleteBidWinInfoByDjbh(djbh);
        return result ? Result.success("删除成功") : Result.error("删除失败");
    }

    private boolean fillDate(BidWinInfoDTO dto, BidWinInfo entity) {
        if (StringUtils.hasText(String.valueOf(dto.getKbsj()))) {
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:ss:mm");
                LocalDateTime kbsj = LocalDate.parse(dto.getKbsj(), formatter).atStartOfDay();
                entity.setKbsj(kbsj);
            } catch (Exception e) {
                return false;
            }
        }
        return true;
    }
}


