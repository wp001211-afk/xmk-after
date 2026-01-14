package com.gg.grp.budget.controller;


import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.budget.dto.*;
import com.gg.grp.budget.mapStruct.*;
import com.gg.grp.budget.param.BudgetBillParam;
import com.gg.grp.budget.service.*;
import com.gg.grp.budget.vo.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/01/07 16:47
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/budget")
@Tag(name = "经费管理", description = "经费管理接口")
@RequiredArgsConstructor
public class BudgetController {

    private final HbgXmmlEntityService hbgXmmlEntityService;
    private final HbgXmmlDVMapStruct hbgXmmlDVMapStruct;

    private final HbgJfbEntityService hbgJfbEntityService;
    private final HbgJfbDVMapStruct hbgJfbDVMapStruct;

    private final HbgJxmbEntityService hbgJxmbEntityService;
    private final HbgJxmbDVMapStruct hbgJxmbDVMapStruct;

    private final HbgXmgsEntityService hbgXmgsEntityService;
    private final HbgXmgsDVMapStruct hbgXmgsDVMapStruct;

    private final HbgYsjxzbEntityService hbgYsjxzbEntityService;
    private final HbgYsjxzbDVMapStruct hbgYsjxzbDVMapStruct;

    /**
     * 保存预算申报信息
     * @param  param 参数类
     * @return 结果
     */
    @RequestMapping(value = "save",method = {RequestMethod.POST})
    public Result<BudgetBillParam> save(@RequestBody BudgetBillParam param){
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();
        String djbh = hbgXmmlEntityService.selectMaxDjbh();

        HbgXmmlVO hbgXmmlVO = param.getHbgXmmlVO();
        HbgJxmbVO hbgJxmbVO = param.getHbgJxmbVO();
        List<HbgJfbVO> hbgJfbVOList = param.getHbgJfbVOList();
        HbgXmgsVO hbgXmgsVO = param.getHbgXmgsVO();
        List<HbgYsjxzbVO> hbgYsjxzbVOList = param.getHbgYsjxzbVOList();

        String xmbh = hbgXmmlVO.getXmbh();

        HbgXmmlDTO hbgXmmlDTO = hbgXmmlDVMapStruct.toDTO(hbgXmmlVO);
        HbgJxmbDTO hbgJxmbDTO = hbgJxmbDVMapStruct.toDTO(hbgJxmbVO);
        List<HbgJfbDTO> hbgJfbDTOList = hbgJfbDVMapStruct.toDTO(hbgJfbVOList);
        HbgXmgsDTO hbgXmgsDTO = hbgXmgsDVMapStruct.toDTO(hbgXmgsVO);
        List<HbgYsjxzbDTO> hbgYsjxzbDTOList = hbgYsjxzbDVMapStruct.toDTO(hbgYsjxzbVOList);

        HbgXmmlDTO returnHbgXmmlDTO = hbgXmmlEntityService.saveOne(hbgXmmlDTO, djbh);
        HbgJxmbDTO returnHbgJxmbDTO = hbgJxmbEntityService.saveOne(hbgJxmbDTO, xmbh, djbh);
        List<HbgJfbDTO> returnHbgJfbDTOList = null;
        if (hbgJfbDTOList != null && hbgJfbDTOList.size() > 0){
            returnHbgJfbDTOList = hbgJfbEntityService.insertList(hbgJfbDTOList, xmbh, djbh);
        }
        HbgXmgsDTO returnHbgXmgsDTO = null;
        if(hbgXmgsDTO != null){
            returnHbgXmgsDTO = hbgXmgsEntityService.saveOne(hbgXmgsDTO, xmbh, djbh);
        }
        List<HbgYsjxzbDTO> returnHbgYsjxzbDTOList = hbgYsjxzbEntityService.insertList(hbgYsjxzbDTOList, xmbh, djbh);

        HbgXmmlVO returnHbgXmmlVO = hbgXmmlDVMapStruct.toVO(returnHbgXmmlDTO);
        HbgJxmbVO returnHbgJxmbVO = hbgJxmbDVMapStruct.toVO(returnHbgJxmbDTO);
        List<HbgJfbVO> returnHbgJfbVOList = hbgJfbDVMapStruct.toVO(returnHbgJfbDTOList);
        HbgXmgsVO returnHbgXmgsVO = hbgXmgsDVMapStruct.toVO(returnHbgXmgsDTO);
        List<HbgYsjxzbVO> returnHbgYsjxzbVOList = hbgYsjxzbDVMapStruct.toVO(returnHbgYsjxzbDTOList);

        param.setHbgXmmlVO(returnHbgXmmlVO);
        param.setHbgJxmbVO(returnHbgJxmbVO);
        param.setHbgJfbVOList(returnHbgJfbVOList);
        param.setHbgXmgsVO(returnHbgXmgsVO);
        param.setHbgYsjxzbVOList(returnHbgYsjxzbVOList);


//        //发布事件
//        List<String> projectBhs = lzglXmxxDTOS.stream().map(LzglXmxxDTO::getXmbh).collect(Collectors.toList());
//        BillOneToManyEvent billCommonEvent = new BillOneToManyEvent(this, DocumentStatus.LZD,
//                BillEventType.COMONETOMANYSAVE, Long.valueOf(lzglMlDTO.getId())
//                , lzglMlDTO.getDjbh(), projectBhs, null,DocumentStatus.LZJD.getModeCode());
//        //默认为1 ，如果扩展的项目过程可以跳过部分，请求该此部分
//        applicationEventPublisher.publishEvent(billCommonEvent);
        return Result.success(param);
    }


    /**
     * 修改预算申报信息
     * @param  param 参数类
     * @return 结果
     */
    @RequestMapping(value = "update",method = {RequestMethod.POST})
    public Result<BudgetBillParam> update(@RequestBody BudgetBillParam param){
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();

        HbgXmmlVO hbgXmmlVO = param.getHbgXmmlVO();
        HbgJxmbVO hbgJxmbVO = param.getHbgJxmbVO();
        List<HbgJfbVO> hbgJfbVOList = param.getHbgJfbVOList();
        HbgXmgsVO hbgXmgsVO = param.getHbgXmgsVO();
        List<HbgYsjxzbVO> hbgYsjxzbVOList = param.getHbgYsjxzbVOList();

        String djbh = hbgXmmlVO.getYsbh();
        String xmbh = hbgXmmlVO.getXmbh();

        HbgXmmlDTO hbgXmmlDTO = hbgXmmlDVMapStruct.toDTO(hbgXmmlVO);
        HbgJxmbDTO hbgJxmbDTO = hbgJxmbDVMapStruct.toDTO(hbgJxmbVO);
        List<HbgJfbDTO> hbgJfbDTOList = hbgJfbDVMapStruct.toDTO(hbgJfbVOList);
        HbgXmgsDTO hbgXmgsDTO = hbgXmgsDVMapStruct.toDTO(hbgXmgsVO);
        List<HbgYsjxzbDTO> hbgYsjxzbDTOList = hbgYsjxzbDVMapStruct.toDTO(hbgYsjxzbVOList);

        HbgXmmlDTO returnHbgXmmlDTO = hbgXmmlEntityService.updateOne(hbgXmmlDTO, djbh);
        HbgJxmbDTO returnHbgJxmbDTO = hbgJxmbEntityService.updateOne(hbgJxmbDTO, xmbh, djbh);
        List<HbgJfbDTO> returnHbgJfbDTOList = hbgJfbEntityService.updateList(hbgJfbDTOList, xmbh, djbh);
        HbgXmgsDTO returnHbgXmgsDTO = hbgXmgsEntityService.updateOne(hbgXmgsDTO, xmbh, djbh);
        List<HbgYsjxzbDTO> returnHbgYsjxzbDTOList = hbgYsjxzbEntityService.updateList(hbgYsjxzbDTOList, xmbh, djbh);

        HbgXmmlVO returnHbgXmmlVO = hbgXmmlDVMapStruct.toVO(returnHbgXmmlDTO);
        HbgJxmbVO returnHbgJxmbVO = hbgJxmbDVMapStruct.toVO(returnHbgJxmbDTO);
        List<HbgJfbVO> returnHbgJfbVOList = hbgJfbDVMapStruct.toVO(returnHbgJfbDTOList);
        HbgXmgsVO returnHbgXmgsVO = hbgXmgsDVMapStruct.toVO(returnHbgXmgsDTO);
        List<HbgYsjxzbVO> returnHbgYsjxzbVOList = hbgYsjxzbDVMapStruct.toVO(returnHbgYsjxzbDTOList);

        param.setHbgXmmlVO(returnHbgXmmlVO);
        param.setHbgJxmbVO(returnHbgJxmbVO);
        param.setHbgJfbVOList(returnHbgJfbVOList);
        param.setHbgXmgsVO(returnHbgXmgsVO);
        param.setHbgYsjxzbVOList(returnHbgYsjxzbVOList);

        return Result.success(param);
    }

    /**
     * 查询预算申报详细信息
     * @param  djbh 单据编号
     * @return 结果
     */
    @RequestMapping(value = "queryDetail",method = {RequestMethod.POST})
    public Result<BudgetBillParam> queryDetail(String djbh){
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();

        HbgXmmlDTO returnHbgXmmlDTO = hbgXmmlEntityService.findByDjbh(djbh);
        HbgJxmbDTO returnHbgJxmbDTO = hbgJxmbEntityService.findByDjbh(djbh);
        List<HbgJfbDTO> returnHbgJfbDTOList = hbgJfbEntityService.findByDjbh(djbh);
        HbgXmgsDTO returnHbgXmgsDTO = hbgXmgsEntityService.findByDjbh(djbh);
        List<HbgYsjxzbDTO> returnHbgYsjxzbDTOList = hbgYsjxzbEntityService.findByDjbh(djbh);

        HbgXmmlVO returnHbgXmmlVO = hbgXmmlDVMapStruct.toVO(returnHbgXmmlDTO);
        HbgJxmbVO returnHbgJxmbVO = hbgJxmbDVMapStruct.toVO(returnHbgJxmbDTO);
        List<HbgJfbVO> returnHbgJfbVOList = hbgJfbDVMapStruct.toVO(returnHbgJfbDTOList);
        HbgXmgsVO returnHbgXmgsVO = hbgXmgsDVMapStruct.toVO(returnHbgXmgsDTO);
        List<HbgYsjxzbVO> returnHbgYsjxzbVOList = hbgYsjxzbDVMapStruct.toVO(returnHbgYsjxzbDTOList);

        BudgetBillParam param = new BudgetBillParam();
        param.setHbgXmmlVO(returnHbgXmmlVO);
        param.setHbgJxmbVO(returnHbgJxmbVO);
        param.setHbgJfbVOList(returnHbgJfbVOList);
        param.setHbgXmgsVO(returnHbgXmgsVO);
        param.setHbgYsjxzbVOList(returnHbgYsjxzbVOList);

        return Result.success(param);
    }

    /**
     * 删除预算申报信息
     * @param  djbh 单据编号
     * @return 删除结果
     */
    @RequestMapping(value = "delete",method = {RequestMethod.POST})
    public Result<String> delete(String djbh){
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();
        hbgXmmlEntityService.del(djbh);
        hbgJxmbEntityService.del(djbh);
        hbgJfbEntityService.del(djbh);
        hbgXmgsEntityService.del(djbh);
        hbgYsjxzbEntityService.del(djbh);
        return Result.success("删除成功");
    }

}
