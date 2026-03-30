package com.gg.grp.budget.controller;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.budget.dto.FundMatchDetailsDTO;
import com.gg.grp.budget.dto.FundMatchProjectMlDTO;
import com.gg.grp.budget.mapStruct.FundMatchDetailsDVMapStruct;
import com.gg.grp.budget.mapStruct.FundMatchProjectMlDVMapStruct;
import com.gg.grp.budget.param.BudgetQueryParam;
import com.gg.grp.budget.param.FundMatchBillParam;
import com.gg.grp.budget.service.FundMatchDetailsEntityService;
import com.gg.grp.budget.service.FundMatchProjectMlEntityService;
import com.gg.grp.budget.vo.FundMatchDetailsVO;
import com.gg.grp.budget.vo.FundMatchProjectMlVO;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
* 资金匹配管理接口
*
* @author WangPeng
*/
@RestController
@RequestMapping("/fundMatch")
@RequiredArgsConstructor
public class FundMatchProjectMlController {

    
    private final FundMatchProjectMlEntityService fundMatchProjectMlEntityService;
    private final FundMatchDetailsEntityService fundMatchDetailsEntityService;
    private final FundMatchProjectMlDVMapStruct fundMatchProjectMlDVMapStruct;
    private final FundMatchDetailsDVMapStruct fundMatchDetailsDVMapStruct;


//

    /**
     * 查询待资金匹配项目
     * @param param
     * @return
     */
    @RequestMapping(value = "queryNeedFundMatchProject",method = {RequestMethod.POST})
    public Result<PageInfo<FundMatchProjectMlVO>> queryList(@RequestBody BudgetQueryParam param){
        PageInfo<FundMatchProjectMlVO> list = fundMatchProjectMlEntityService.queryNeedFundMatchProject(param);
        return Result.success(list);

    }

    /**
     * 保存资金匹配信息
     * @param  param 参数类
     * @return 结果
     */
    @RequestMapping(value = "save",method = {RequestMethod.POST})
    public Result<FundMatchBillParam> save(@RequestBody FundMatchBillParam param){
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();
        String djbh = fundMatchProjectMlEntityService.getNewDjbh(gsdm, kjnd);

        FundMatchProjectMlDTO dto = fundMatchProjectMlDVMapStruct.toDTO(param.getFundMatchProjectMlVO());
        FundMatchProjectMlDTO fundMatchProjectMlDTO = fundMatchProjectMlEntityService.saveOne(dto, djbh);
        FundMatchProjectMlVO returnFundMatchProjectMlVO = fundMatchProjectMlDVMapStruct.toVO(fundMatchProjectMlDTO);

        List<FundMatchDetailsDTO> dtos = fundMatchDetailsDVMapStruct.toDTO(param.getFundMatchDetailsVOS());
        List<FundMatchDetailsDTO> fundMatchDetailsDTOS = fundMatchDetailsEntityService.saveList(dtos, djbh);
        List<FundMatchDetailsVO> returnFundMatchDetailsVOList = fundMatchDetailsDVMapStruct.toVO(fundMatchDetailsDTOS);

//        //发布事件
//        List<String> projectBhs = lzglXmxxDTOS.stream().map(LzglXmxxDTO::getXmbh).collect(Collectors.toList());
//        BillOneToManyEvent billCommonEvent = new BillOneToManyEvent(this, DocumentStatus.LZD,
//                BillEventType.COMONETOMANYSAVE, Long.valueOf(lzglMlDTO.getId())
//                , lzglMlDTO.getDjbh(), projectBhs, null,DocumentStatus.LZJD.getModeCode());
//        //默认为1 ，如果扩展的项目过程可以跳过部分，请求该此部分
//        applicationEventPublisher.publishEvent(billCommonEvent);

        param.setFundMatchProjectMlVO(returnFundMatchProjectMlVO);
        param.setFundMatchDetailsVOS(returnFundMatchDetailsVOList);

        return Result.success(param);
    }


    /**
     * 修改资金匹配信息
     * @param  param 参数类
     * @return 结果
     */
    @RequestMapping(value = "update",method = {RequestMethod.POST})
    public Result<FundMatchBillParam> update(@RequestBody FundMatchBillParam param){
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();
        String djbh = param.getFundMatchProjectMlVO().getDjbh();

        FundMatchProjectMlDTO dto = fundMatchProjectMlDVMapStruct.toDTO(param.getFundMatchProjectMlVO());
        FundMatchProjectMlDTO fundMatchProjectMlDTO = fundMatchProjectMlEntityService.updateOne(dto, djbh);
        FundMatchProjectMlVO returnFundMatchProjectMlVO = fundMatchProjectMlDVMapStruct.toVO(fundMatchProjectMlDTO);

        List<FundMatchDetailsDTO> dtos = fundMatchDetailsDVMapStruct.toDTO(param.getFundMatchDetailsVOS());
        List<FundMatchDetailsDTO> fundMatchDetailsDTOS = fundMatchDetailsEntityService.updateList(dtos, djbh);
        List<FundMatchDetailsVO> returnFundMatchDetailsVOList = fundMatchDetailsDVMapStruct.toVO(fundMatchDetailsDTOS);

        param.setFundMatchProjectMlVO(returnFundMatchProjectMlVO);
        param.setFundMatchDetailsVOS(returnFundMatchDetailsVOList);

        return Result.success(param);
    }

    /**
     * 查询资金匹配详细信息
     * @param  djbh 单据编号
     * @return 结果
     */
    @RequestMapping(value = "queryDetail",method = {RequestMethod.POST})
    public Result<FundMatchBillParam> queryDetail(String djbh){
        FundMatchProjectMlDTO fundMatchProjectMlDTO = fundMatchProjectMlEntityService.findByDjbh( djbh);
        FundMatchProjectMlVO returnFundMatchProjectMlVO = fundMatchProjectMlDVMapStruct.toVO(fundMatchProjectMlDTO);

        List<FundMatchDetailsDTO> fundMatchDetailsDTOS = fundMatchDetailsEntityService.findByDjbh(djbh);
        List<FundMatchDetailsVO> returnFundMatchDetailsVOList = fundMatchDetailsDVMapStruct.toVO(fundMatchDetailsDTOS);

        FundMatchBillParam param = new FundMatchBillParam();
        param.setFundMatchProjectMlVO(returnFundMatchProjectMlVO);
        param.setFundMatchDetailsVOS(returnFundMatchDetailsVOList);

        return Result.success(param);
    }

    /**
     * 删除资金匹配申请信息
     * @param  djbh 单据编号
     * @return 删除结果
     */
    @RequestMapping(value = "delete",method = {RequestMethod.POST})
    public Result<String> delete(String djbh){
        fundMatchProjectMlEntityService.del(djbh);
        fundMatchDetailsEntityService.del(djbh);
        return Result.success("删除成功");
    }


}
