package com.gg.grp.budget.controller;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.budget.dto.*;
import com.gg.grp.budget.mapStruct.YssqMlDVMapStruct;
import com.gg.grp.budget.mapStruct.YssqZjysmxDVMapStrcut;
import com.gg.grp.budget.param.BudgetQueryParam;
import com.gg.grp.budget.param.YssqBillParam;
import com.gg.grp.budget.service.YssqMlEntityService;
import com.gg.grp.budget.service.YssqZjysmxEntityService;
import com.gg.grp.budget.vo.*;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.gg.grp.subscribe.vo.SgglMlVO;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
* 预算申请信息主表(JSXMK.YSSQ_ML)表控制层
*
* @author xxxxx
*/
@RestController
@RequestMapping("/budget/application")
@RequiredArgsConstructor
@Tag(name = "预算申请管理", description = "预算申请管理接口")
public class YssqMlEntityController {

    private final YssqMlEntityService yssqMlEntityService;
    private final YssqMlDVMapStruct yssqMlDVMapStruct;
    private final YssqZjysmxEntityService yssqZjysmxEntityService;
    private final YssqZjysmxDVMapStrcut yssqZjysmxDVMapStruct;

    /**
     * 保存预算申请信息
     * @param  param 参数类
     * @return 结果
     */
    @RequestMapping(value = "save",method = {RequestMethod.POST})
    public Result<YssqBillParam> save(@RequestBody YssqBillParam param){
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();
        String djbh = yssqMlEntityService.getNewDjbh(gsdm, kjnd);

        YssqMlDTO dto = yssqMlDVMapStruct.toDTO(param.getBaseInfo());
        YssqMlDTO yssqMlDTO = yssqMlEntityService.saveOne(dto, djbh);
        YssqMlVO returnYssqMlVO = yssqMlDVMapStruct.toVO(yssqMlDTO);

        List<YssqZjysmxDTO> zjysmxDTOS = yssqZjysmxDVMapStruct.toDTO(param.getZjysmxList());
        List<YssqZjysmxDTO> yssqZjysmxDTOS = yssqZjysmxEntityService.saveList(zjysmxDTOS, djbh, dto.getXmbh());
        List<YssqZjysmxVO> returnYssqZjysmxVOList = yssqZjysmxDVMapStruct.toVO(yssqZjysmxDTOS);

//        //发布事件
//        List<String> projectBhs = lzglXmxxDTOS.stream().map(LzglXmxxDTO::getXmbh).collect(Collectors.toList());
//        BillOneToManyEvent billCommonEvent = new BillOneToManyEvent(this, DocumentStatus.LZD,
//                BillEventType.COMONETOMANYSAVE, Long.valueOf(lzglMlDTO.getId())
//                , lzglMlDTO.getDjbh(), projectBhs, null,DocumentStatus.LZJD.getModeCode());
//        //默认为1 ，如果扩展的项目过程可以跳过部分，请求该此部分
//        applicationEventPublisher.publishEvent(billCommonEvent);

        param.setBaseInfo(returnYssqMlVO);
        param.setZjysmxList(returnYssqZjysmxVOList);

        return Result.success(param);
    }


    /**
     * 修改预算申请信息
     * @param  param 参数类
     * @return 结果
     */
    @RequestMapping(value = "update",method = {RequestMethod.POST})
    public Result<YssqBillParam> update(@RequestBody YssqBillParam param){
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();
        String djbh = param.getBaseInfo().getDjbh();

        YssqMlDTO dto = yssqMlDVMapStruct.toDTO(param.getBaseInfo());
        YssqMlDTO yssqMlDTO = yssqMlEntityService.updateOne(dto, djbh);
        YssqMlVO returnYssqMlVO = yssqMlDVMapStruct.toVO(yssqMlDTO);

        List<YssqZjysmxDTO> zjysmxDTOS = yssqZjysmxDVMapStruct.toDTO(param.getZjysmxList());
        List<YssqZjysmxDTO> yssqZjysmxDTOS = yssqZjysmxEntityService.updateList(zjysmxDTOS, djbh, dto.getXmbh());
        List<YssqZjysmxVO> returnYssqZjysmxVOList = yssqZjysmxDVMapStruct.toVO(yssqZjysmxDTOS);

        param.setBaseInfo(returnYssqMlVO);
        param.setZjysmxList(returnYssqZjysmxVOList);

        return Result.success(param);
    }

    /**
     * 查询预算申请详细信息
     * @param  djbh 单据编号
     * @return 结果
     */
    @RequestMapping(value = "queryDetail",method = {RequestMethod.POST})
    public Result<YssqBillParam> queryDetail(String djbh){
        YssqMlDTO yssqMlDTO = yssqMlEntityService.findByDjbh(djbh);
        YssqMlVO yssqMlVO = yssqMlDVMapStruct.toVO(yssqMlDTO);

        List<YssqZjysmxDTO> zjysmxDTOS = yssqZjysmxEntityService.findByDjbh(djbh);
        List<YssqZjysmxVO> zjysmxVOList = yssqZjysmxDVMapStruct.toVO(zjysmxDTOS);

        YssqBillParam param = new YssqBillParam();
        param.setBaseInfo(yssqMlVO);
        param.setZjysmxList(zjysmxVOList);

        return Result.success(param);
    }

    /**
     * 删除预算申请信息
     * @param  djbh 单据编号
     * @return 删除结果
     */
    @RequestMapping(value = "delete",method = {RequestMethod.POST})
    public Result<String> delete(String djbh){
        yssqMlEntityService.del(djbh);
        yssqZjysmxEntityService.del(djbh);
        return Result.success("删除成功");
    }

    /**
     * 查询待预算申请列表信息
     * @param param 参数
     * @return 保存结果
     */
    @Schema(description = "查询待预算申请列表信息")
    @RequestMapping(value = "/finDyssqList", method = {RequestMethod.POST})
    public Result<PageInfo<YssqMlVO>> finDyssqList(@RequestBody BudgetQueryParam param) {
        PageInfo<YssqMlVO> list = yssqMlEntityService.finDyssqList(param);
        return Result.success(list);
    }

}
