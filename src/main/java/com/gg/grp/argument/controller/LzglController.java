package com.gg.grp.argument.controller;

import com.gg.grp.argument.dto.LzglMlDTO;
import com.gg.grp.argument.dto.LzglXmxxDTO;
import com.gg.grp.argument.dto.LzglZjxxDTO;
import com.gg.grp.argument.mapStruct.LzglMlDVMapStruct;
import com.gg.grp.argument.mapStruct.LzglXmxxDVMapStruct;
import com.gg.grp.argument.mapStruct.LzglZjxxDVMapStruct;
import com.gg.grp.argument.param.LzglBillParam;
import com.gg.grp.argument.service.LzglMlEntityService;
import com.gg.grp.argument.service.LzglXmxxEntityService;
import com.gg.grp.argument.service.LzglZjxxEntityService;
import com.gg.grp.argument.vo.LzglMlVO;
import com.gg.grp.argument.vo.LzglXmxxVO;
import com.gg.grp.argument.vo.LzglZjxxVO;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.utils.UpdateAttachmentRelUtils;
import com.gg.grp.event.model.BillCommonEvent;
import com.gg.grp.event.model.BillOneToManyEvent;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 12:00
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/lzgl")
@Tag(name = "论证管理", description = "论证管理接口")
public class LzglController {

    @Autowired
    private  LzglMlEntityService lzglMlEntityService;
    @Autowired
    private  LzglXmxxEntityService lzglXmxxEntityService;
    @Autowired
    private  LzglZjxxEntityService lzglZjxxEntityService;
    @Autowired
    private  LzglMlDVMapStruct lzglMlDVMapStruct;
    @Autowired
    private  LzglXmxxDVMapStruct lzglXmxxDVMapStruct;
    @Autowired
    private  LzglZjxxDVMapStruct lzglZjxxDVMapStruct;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;
    /**
     * 保存论证信息
     * @param lzglBillParam 参数类
     * @return 结果
     */
    @RequestMapping(value = "save",method = {RequestMethod.POST})
    public Result<LzglBillParam> save(@RequestBody LzglBillParam lzglBillParam){
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();
        String mlid = lzglMlEntityService.selectMaxMlid();
        String djbh = lzglMlEntityService.selectMaxDjbh(new StringBuilder(String.valueOf(lzglBillParam.getBillnoType())));
        List<LzglZjxxVO> lzglZjxxListVO = lzglBillParam.getLzglZjxxListVO();
        List<LzglXmxxVO> lzglXmxxListVO = lzglBillParam.getLzglXmxxListVO();
        LzglMlVO lzglMlVO = lzglBillParam.getLzglMlVO();
        String lzfs = "";
        List<LzglZjxxVO> lzglZjxxVOList = Collections.emptyList();
        if (lzglBillParam.getBillnoType().getCode().equals(201)){
//            if (lzglZjxxListVO.isEmpty()){
//                lzfs = "会签论证";
//            }else {
//                lzfs = "会议论证";
//            }
            List<LzglZjxxDTO> lzglZjxxDTOList = lzglZjxxDVMapStruct.toDTO(lzglZjxxListVO);
            List<LzglZjxxDTO> lzglZjxxDTOS = lzglZjxxEntityService.saveList(lzglZjxxDTOList, mlid, djbh);
             lzglZjxxVOList = lzglZjxxDVMapStruct.toVO(lzglZjxxDTOS);
        }

        LzglMlDTO dto = lzglMlDVMapStruct.toDTO(lzglMlVO);
        LzglMlDTO lzglMlDTO = lzglMlEntityService.saveOne(dto, mlid, djbh,lzfs,lzglBillParam.getBillnoType().getCode());
        LzglMlVO lzglMlVO1 = lzglMlDVMapStruct.toVO(lzglMlDTO);

        List<LzglXmxxDTO> lzglXmxxDTOList = lzglXmxxDVMapStruct.toDTO(lzglXmxxListVO);
        List<LzglXmxxDTO> lzglXmxxDTOS = lzglXmxxEntityService.saveList(lzglXmxxDTOList, mlid, djbh,lzglBillParam.getBillnoType().getCode());
        List<LzglXmxxVO> lzglXmxxVOList = lzglXmxxDVMapStruct.toVO(lzglXmxxDTOS);

        lzglBillParam.setLzglMlVO(lzglMlVO1);
        lzglBillParam.setLzglXmxxListVO(lzglXmxxVOList);
        lzglBillParam.setLzglZjxxListVO(lzglZjxxVOList);
        //发布事件
        List<String> projectBhs = lzglXmxxDTOS.stream().map(LzglXmxxDTO::getXmbh).collect(Collectors.toList());
        DocumentStatus documentStatus = DocumentStatus.findByModeCode(String.valueOf(lzglBillParam.getBillnoType()));
        BillOneToManyEvent billCommonEvent = new BillOneToManyEvent(this, documentStatus,
                BillEventType.COMONETOMANYSAVE, Long.valueOf(lzglMlDTO.getId())
                , lzglMlDTO.getDjbh(), projectBhs, null,DocumentStatus.LZJD.getModeCode());
        //默认为1 ，如果扩展的项目过程可以跳过部分，请求该此部分
        applicationEventPublisher.publishEvent(billCommonEvent);
        return Result.success(lzglBillParam);
    }

    /**
     * 修改论证信息
     * @param lzglBillParam 论证信息
     * @return 结果
     */
    @RequestMapping(value = "update",method = {RequestMethod.POST})
    public Result<LzglBillParam> update(@RequestBody LzglBillParam lzglBillParam){
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();
        String mlid = lzglBillParam.getLzglMlVO().getMlid();
        String djbh = lzglBillParam.getLzglMlVO().getDjbh();
        LzglMlDTO dto = lzglMlDVMapStruct.toDTO(lzglBillParam.getLzglMlVO());
        LzglMlDTO lzglMlDTO = lzglMlEntityService.updateOne(dto, mlid, djbh);
        LzglMlVO lzglMlVO = lzglMlDVMapStruct.toVO(lzglMlDTO);

        List<LzglXmxxVO> lzglXmxxListVO = lzglBillParam.getLzglXmxxListVO();
        List<LzglXmxxDTO> lzglXmxxDTOList = lzglXmxxDVMapStruct.toDTO(lzglXmxxListVO);
        List<LzglXmxxDTO> lzglXmxxDTOS = lzglXmxxEntityService.updateList(lzglXmxxDTOList, mlid, djbh, lzglBillParam.getBillnoType().getCode());
        List<LzglXmxxVO> lzglXmxxVOList = lzglXmxxDVMapStruct.toVO(lzglXmxxDTOS);

        List<LzglZjxxVO> lzglZjxxVOList = Collections.emptyList();
        if (lzglBillParam.getBillnoType().getCode().equals(201)){
            List<LzglZjxxVO> lzglZjxxListVO = lzglBillParam.getLzglZjxxListVO();
            List<LzglZjxxDTO> lzglZjxxDTOList = lzglZjxxDVMapStruct.toDTO(lzglZjxxListVO);
            List<LzglZjxxDTO> lzglZjxxDTOS = lzglZjxxEntityService.updateList(lzglZjxxDTOList, mlid, djbh);
            lzglZjxxVOList = lzglZjxxDVMapStruct.toVO(lzglZjxxDTOS);
        }

        UpdateAttachmentRelUtils.updateRel(lzglBillParam.getBillnoType(),djbh);

        lzglBillParam.setLzglMlVO(lzglMlVO);
        lzglBillParam.setLzglXmxxListVO(lzglXmxxVOList);
        lzglBillParam.setLzglZjxxListVO(lzglZjxxVOList);

        return Result.success(lzglBillParam);
    }

    /**
     * 删除论证信息
     * @param djbh 单据编号
     * @return 删除结果
     */
    @RequestMapping(value = "delete",method = {RequestMethod.POST})
    public Result<String> delete(String djbh){
        LzglMlDTO mlDTO = Optional.ofNullable(lzglMlEntityService.findByDjbh(djbh))
                .orElseThrow(()->new RuntimeException("单据不存在"));
        lzglMlEntityService.del(djbh);
        List<LzglXmxxDTO> lzglXmxxDTOS = lzglXmxxEntityService.findByDjbh(djbh);
        lzglXmxxEntityService.del(djbh);
        lzglZjxxEntityService.del(djbh);

        BillnoType billnoType = BillnoType.findByCode(mlDTO.getDjlx());
        DocumentStatus documentStatus = DocumentStatus.findByBillNoType(billnoType);

        List<String> projectBhs = lzglXmxxDTOS.stream().map(LzglXmxxDTO::getXmbh).collect(Collectors.toList());
        BillOneToManyEvent billCommonEvent = new BillOneToManyEvent(this, documentStatus,
                BillEventType.COMONETOMANDELETE, Long.valueOf(mlDTO.getId())
                , mlDTO.getDjbh(), projectBhs, null,DocumentStatus.LZJD.getModeCode());
        //默认为1 ，如果扩展的项目过程可以跳过部分，请求该此部分
        applicationEventPublisher.publishEvent(billCommonEvent);
        return Result.success("删除成功");
    }

    /**
     * 根据单据编号查询论证信息
     * @param  djbh 单据编号
     * @return 查询结果
     */
    @RequestMapping(value = "findByDjbh",method = {RequestMethod.POST})
    public Result<LzglBillParam> get(String djbh){
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();
//        String mlid = lzglBillParam.getLzglMlVO().getMlid();
//        String djbh = lzglBillParam.getLzglMlVO().getDjbh();
        LzglMlDTO lzglMlDTO = lzglMlEntityService.findByDjbh(djbh);
        LzglMlVO lzglMlVO = lzglMlDVMapStruct.toVO(lzglMlDTO);

        List<LzglXmxxDTO> lzglXmxxDTOS = lzglXmxxEntityService.findByDjbh(djbh);
        List<LzglXmxxVO> lzglXmxxVOList = lzglXmxxDVMapStruct.toVO(lzglXmxxDTOS);

        List<LzglZjxxDTO> lzglZjxxDTOS = lzglZjxxEntityService.findByDjbh(djbh);
        List<LzglZjxxVO> lzglZjxxVOList = lzglZjxxDVMapStruct.toVO(lzglZjxxDTOS);

        LzglBillParam lzglBillParam = new LzglBillParam();
        lzglBillParam.setLzglMlVO(lzglMlVO);
        lzglBillParam.setLzglXmxxListVO(lzglXmxxVOList);
        lzglBillParam.setLzglZjxxListVO(lzglZjxxVOList);
        return Result.success(lzglBillParam);
    }

}
