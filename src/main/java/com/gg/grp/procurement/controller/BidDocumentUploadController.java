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
import com.gg.grp.procurement.model.pojo.BidDocumentUpload;
import com.gg.grp.procurement.model.vo.BidDocumentUploadVO;
import com.gg.grp.procurement.model.vo.BidWinInfoVO;
import com.gg.grp.procurement.service.IBidDocumentUploadService;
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
 * 招标文件上传表Controller
 */
@Tag(name = "招标文件上传管理")
@RestController
@RequestMapping("/bidDocumentUpload")
public class BidDocumentUploadController {

    private static final String DATE_PATTERN = "yyyy-MM-dd";

    @Autowired
    private IBidDocumentUploadService bidDocumentUploadService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    @Operation(summary = "分页查询待上传招标文件列表")
    @PostMapping("/queryDscList")
    public Result<PageInfo<BidDocumentUploadVO>> queryDscList(@RequestBody SubscribeQryParam dto) {
        PageInfo<BidDocumentUploadVO> page = bidDocumentUploadService.queryDscList(dto);
        return Result.success(page);
    }
    @Operation(summary = "分页查询招标信息管理列表")
    @PostMapping("/queryZbxxList")
    public Result<PageInfo<BidDocumentUploadVO>> queryZbxxList(@RequestBody SubscribeQryParam dto) {
        PageInfo<BidDocumentUploadVO> page = bidDocumentUploadService.queryZbxxList(dto);
        return Result.success(page);
    }
    @Operation(summary = "分页查询招标文件上传列表")
    @PostMapping("/page")
    public Result<IPage<BidDocumentUploadVO>> page(@RequestBody BidDocumentUploadDTO dto) {
        IPage<BidDocumentUploadVO> page = bidDocumentUploadService.selectBidDocumentUploadPage(dto);
        return Result.success(page);
    }

    @Operation(summary = "获取招标文件上传详情")
    @PostMapping("/djbh")
    public Result<BidDocumentUploadVO> getInfo(
            @Parameter(description = "单据编号") String djbh) {
        BidDocumentUploadVO vo = bidDocumentUploadService.selectBidDocumentUploadByDjbh(djbh);
        if (vo == null) {
            return Result.error("招标文件上传记录不存在");
        }
        return Result.success(vo);
    }

    @Operation(summary = "新增招标文件上传记录")
    @PostMapping("/add")
    public Result<BidDocumentUploadVO> add(@Validated @RequestBody BidDocumentUploadDTO requestDTO) {
        BidDocumentUpload entity = new BidDocumentUpload();
        BeanUtils.copyProperties(requestDTO, entity);
        String djbh = bidDocumentUploadService.generateBillCode();
        entity.setDjbh(djbh);
        entity.setGsdm(LoginInfo.getCurrCorpCode());
        if (!fillDate(requestDTO, entity)) {
            return Result.error("开标时间格式错误，请使用 yyyy-MM-dd HH:ss:mm");
        }
        UpdateAttachmentRelUtils.updateRel(BillnoType.ZBD, djbh);
        boolean result = bidDocumentUploadService.insertBidDocumentUpload(entity);
        if (!result || entity.getBidId() == null) {
            return Result.error("新增失败");
        }
        BidDocumentUploadVO vo = bidDocumentUploadService.selectBidDocumentUploadByDjbh(djbh);
        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.ZBD,
                BillEventType.COMMONSAVE,vo.getBidId()
                , vo.getDjbh(),vo.getXmbh(), null,DocumentStatus.CGZBJG.getModeCode());
        applicationEventPublisher.publishEvent(billCommonEvent);
        return vo != null ? Result.success(vo) : Result.error("新增成功，但查询返回为空");
    }

    @Operation(summary = "修改招标文件上传记录")
    @PostMapping("/edit")
    public Result<BidDocumentUploadVO> edit(@Validated @RequestBody BidDocumentUploadDTO requestDTO) {
        if (!StringUtils.hasText(requestDTO.getDjbh())) {
            return Result.error("单据编号不能为空");
        }
        BidDocumentUpload entity = new BidDocumentUpload();
        BeanUtils.copyProperties(requestDTO, entity);
        if (!StringUtils.hasText(entity.getGsdm())) {
            entity.setGsdm(LoginInfo.getCurrCorpCode());
        }
        if (!fillDate(requestDTO, entity)) {
            return Result.error("开标时间格式错误，请使用 yyyy-MM-dd HH:ss:mm");
        }
        UpdateAttachmentRelUtils.updateRel(BillnoType.ZBD, entity.getDjbh());
        boolean result = bidDocumentUploadService.updateBidDocumentUpload(entity);
        if (!result) {
            return Result.error("修改失败");
        }
        BidDocumentUploadVO vo = bidDocumentUploadService.selectBidDocumentUploadById(entity.getBidId());
        return vo != null ? Result.success(vo) : Result.error("修改成功，但查询返回为空");
    }

    @Operation(summary = "批量删除招标文件上传记录")
    @PostMapping("/bachDelete")
    public Result<String> remove(@RequestBody String[] djbhs) {
        if (djbhs == null || djbhs.length == 0) {
            return Result.error("请选择要删除的数据");
        }
        boolean result = bidDocumentUploadService.deleteBidDocumentUploadByDjbhs(djbhs);
        return result ? Result.success("删除成功") : Result.error("删除失败");
    }

    @Operation(summary = "删除单个招标文件上传记录")
    @PostMapping("/delete")
    public Result<String> removeOne(@Parameter(description = "单据编号")  String djbh) {
        Optional.ofNullable(bidDocumentUploadService.selectBidDocumentUploadByDjbh(djbh)).ifPresent(item->{
            //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
            BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.ZBD,
                    BillEventType.COMMONDELETE,item.getBidId()
                    , item.getDjbh(),item.getXmbh(), null,DocumentStatus.CGZBJG.getModeCode());
            applicationEventPublisher.publishEvent(billCommonEvent);
        });
        boolean result = bidDocumentUploadService.deleteBidDocumentUploadByDjbh(djbh);
        return result ? Result.success("删除成功") : Result.error("删除失败");
    }

    private boolean fillDate(BidDocumentUploadDTO dto, BidDocumentUpload entity) {
        if (StringUtils.hasText(dto.getKbsj())) {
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


