package com.gg.grp.procurement.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.utils.UpdateAttachmentRelUtils;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.procurement.model.dto.ConfirmationNoticeDTO;
import com.gg.grp.procurement.model.pojo.ConfirmationNotice;
import com.gg.grp.procurement.model.vo.ConfirmationNoticeVO;
import com.gg.grp.procurement.service.IConfirmationNoticeService;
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
import java.util.Optional;

/**
 * 确认书下达表Controller
 *
 * @author shan
 * @date 2025-11-12
 */
@Tag(name = "确认书下达表管理")
@RestController
@RequestMapping("/confirmationNotice")
public class ConfirmationNoticeController {

    @Autowired
    private IConfirmationNoticeService confirmationNoticeService;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;


    /**
     * 分页查询待下达列表
     */
    @Operation(summary = "分页查询待下达列表")
    @PostMapping("/queryDxdList")
    public Result<PageInfo<ConfirmationNoticeVO>> queryDxdList(@RequestBody SubscribeQryParam dto) {
        PageInfo<ConfirmationNoticeVO> page = confirmationNoticeService.queryDxdList(dto);
        return Result.success(page);
    }
    /**
     * 分页查询已下达列表
     */
    @Operation(summary = "分页查询已下达列表")
    @PostMapping("/queryYxdList")
    public Result<PageInfo<ConfirmationNoticeVO>> queryYxdList(@RequestBody SubscribeQryParam dto) {
        PageInfo<ConfirmationNoticeVO> page = confirmationNoticeService.queryYxdList(dto);
        return Result.success(page);
    }
    /**
     * 分页查询确认书下达表列表
     */
    @Operation(summary = "分页查询确认书下达表列表")
    @PostMapping("/page")
    public Result<IPage<ConfirmationNoticeVO>> page(@RequestBody ConfirmationNoticeDTO dto) {
        IPage<ConfirmationNoticeVO> page = confirmationNoticeService.selectConfirmationNoticePage(dto);
        return Result.success(page);
    }

    /**
     * 获取确认书下达表详细信息
     */
    @Operation(summary = "获取确认书下达表详情")
    @PostMapping("/djbh")
    public Result<ConfirmationNoticeVO> getInfo(
            @Parameter(description = "单据编号") String djbh) {
        ConfirmationNoticeVO vo = confirmationNoticeService.selectConfirmationNoticeByDjbh(djbh);
        if (vo == null) {
            return Result.error("确认书下达表不存在");
        }
        return Result.success(vo);
    }

    /**
     * 新增确认书下达表
     */
    @Operation(summary = "新增确认书下达表")
    @PostMapping("/add")
    public Result<ConfirmationNoticeVO> add(@Validated @RequestBody ConfirmationNoticeDTO requestDTO) {
        // DTO转Entity
        ConfirmationNotice entity = new ConfirmationNotice();
        BeanUtils.copyProperties(requestDTO, entity);
        String djbh = confirmationNoticeService.generateBillCode();
        entity.setDjbh(djbh);
        
        // 转换日期字段
        if (StringUtils.hasText(requestDTO.getXdsj())) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                entity.setXdsj(sdf.parse(requestDTO.getXdsj()));
            } catch (ParseException e) {
                return Result.error("下达时间格式错误，请使用 yyyy-MM-dd 格式");
            }
        }
        UpdateAttachmentRelUtils.updateRel(BillnoType.XDD, djbh);

        boolean result = confirmationNoticeService.insertConfirmationNotice(entity);
        if (!result || !StringUtils.hasText(entity.getDjbh())) {
            return Result.error("新增失败");
        }

        ConfirmationNoticeVO vo = confirmationNoticeService.selectConfirmationNoticeByDjbh(entity.getDjbh());
        //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
        BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.XDD,
                BillEventType.COMMONSAVE,vo.getConfirmationId()
                , vo.getDjbh(),vo.getXmbh(), null,DocumentStatus.CGZBJG.getModeCode());
        applicationEventPublisher.publishEvent(billCommonEvent);
        return vo != null ? Result.success(vo) : Result.error("新增成功，但查询返回为空");
    }

    /**
     * 修改确认书下达表
     */
    @Operation(summary = "修改确认书下达表")
    @PostMapping("/edit")
    public Result<ConfirmationNoticeVO> edit(@Validated @RequestBody ConfirmationNoticeDTO requestDTO) {
        if (!StringUtils.hasText(requestDTO.getDjbh())) {
            return Result.error("单据编号不能为空");
        }

        // DTO转Entity
        ConfirmationNotice entity = new ConfirmationNotice();
        BeanUtils.copyProperties(requestDTO, entity);
        
        // 转换日期字段
        if (StringUtils.hasText(requestDTO.getXdsj())) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                entity.setXdsj(sdf.parse(requestDTO.getXdsj()));
            } catch (ParseException e) {
                return Result.error("下达时间格式错误，请使用 yyyy-MM-dd 格式");
            }
        }

        UpdateAttachmentRelUtils.updateRel(BillnoType.XDD, entity.getDjbh());
        boolean result = confirmationNoticeService.updateConfirmationNotice(entity);
        if (!result) {
            return Result.error("修改失败");
        }
        ConfirmationNoticeVO vo = confirmationNoticeService.selectConfirmationNoticeByDjbh(entity.getDjbh());
        return vo != null ? Result.success(vo) : Result.error("修改成功，但查询返回为空");
    }

    /**
     * 删除确认书下达表
     */
    @Operation(summary = "批量删除确认书下达表")
    @PostMapping("/bachDelete")
    public Result<String> remove(@RequestBody String[] djbhs) {
        if (djbhs == null || djbhs.length == 0) {
            return Result.error("请选择要删除的数据");
        }
        boolean result = confirmationNoticeService.deleteConfirmationNoticeByDjbhs(djbhs);
        if (result) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 删除单个确认书下达表
     */
    @Operation(summary = "删除单个确认书下达表")
    @PostMapping("/delete")
    public Result<String> removeOne(@Parameter(description = "单据编号")  String djbh) {
        Optional.ofNullable(confirmationNoticeService.selectConfirmationNoticeByDjbh(djbh)).ifPresent(item->{
            //发布事件构建项目项目生命周期--》如果需要异步执行，请构建事件表（作为异步执行失败的补偿）
            BillCommonEvent billCommonEvent = new BillCommonEvent(this, DocumentStatus.XDD,
                    BillEventType.COMMONDELETE,item.getConfirmationId()
                    , item.getDjbh(),item.getXmbh(), null,DocumentStatus.CGZBJG.getModeCode());
            applicationEventPublisher.publishEvent(billCommonEvent);
        });
        boolean result = confirmationNoticeService.deleteConfirmationNoticeByDjbh(djbh);
        if (result) {
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }
}

