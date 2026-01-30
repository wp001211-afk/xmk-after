// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\controller\AcceptanceController.java
package com.gg.grp.argument.controller;

import com.gg.grp.argument.mapStruct.AcceptanceMlDVMapStruct;
import com.gg.grp.argument.mapStruct.AcceptanceXmxxDVMapStruct;
import com.gg.grp.argument.mapStruct.AcceptanceZjxxDVMapStruct;
import com.gg.grp.argument.dto.AcceptanceMlDTO;
import com.gg.grp.argument.dto.AcceptanceXmxxDTO;
import com.gg.grp.argument.dto.AcceptanceZjxxDTO;
import com.gg.grp.argument.vo.AcceptanceMlVO;
import com.gg.grp.argument.vo.AcceptanceXmxxVO;
import com.gg.grp.argument.vo.AcceptanceZjxxVO;
import com.gg.grp.argument.param.AcceptanceBillParam;
import com.gg.grp.argument.service.AcceptanceMlEntityService;
import com.gg.grp.argument.service.AcceptanceXmxxEntityService;
import com.gg.grp.argument.service.AcceptanceZjxxEntityService;
import com.gg.grp.base.common.consts.LoginInfo;
import com.gg.grp.base.common.consts.Result;
import com.gg.grp.base.common.enums.BillEventType;
import com.gg.grp.base.common.enums.BillnoType;
import com.gg.grp.base.common.enums.DocumentStatus;
import com.gg.grp.base.utils.UpdateAttachmentRelUtils;
import com.gg.grp.event.model.BillOneToManyEvent;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @createTime: 2025/11/28 12:00
 * @description: 验收论证管理控制器
 * @version: v1.0
 */
@RestController
@RequestMapping("/acceptance")
@Tag(name = "验收论证管理", description = "验收论证管理接口")
public class AcceptanceController {

    @Autowired
    private AcceptanceMlEntityService acceptanceMlEntityService;
    @Autowired
    private AcceptanceXmxxEntityService acceptanceXmxxEntityService;
    @Autowired
    private AcceptanceZjxxEntityService acceptanceZjxxEntityService;
    @Autowired
    private AcceptanceMlDVMapStruct acceptanceMlDVMapStruct;
    @Autowired
    private AcceptanceXmxxDVMapStruct acceptanceXmxxDVMapStruct;
    @Autowired
    private AcceptanceZjxxDVMapStruct acceptanceZjxxDVMapStruct;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    /**
     * 保存验收论证信息
     * @param acceptanceBillParam 参数类
     * @return 结果
     */
    @RequestMapping(value = "save", method = {RequestMethod.POST})
    public Result<AcceptanceBillParam> save(@RequestBody AcceptanceBillParam acceptanceBillParam) {
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();
        String mlid = acceptanceMlEntityService.selectMaxMlid();
        String djbh = acceptanceMlEntityService.selectMaxDjbh();
        List<AcceptanceZjxxVO> acceptanceZjxxListVO = acceptanceBillParam.getAcceptanceZjxxListVO();
        List<AcceptanceXmxxVO> acceptanceXmxxListVO = acceptanceBillParam.getAcceptanceXmxxListVO();
        AcceptanceMlVO acceptanceMlVO = acceptanceBillParam.getAcceptanceMlVO();

        AcceptanceMlDTO dto = acceptanceMlDVMapStruct.toDTO(acceptanceMlVO);
        AcceptanceMlDTO acceptanceMlDTO = acceptanceMlEntityService.saveOne(dto, mlid, djbh, "验收论证");
        AcceptanceMlVO acceptanceMlVO1 = acceptanceMlDVMapStruct.toVO(acceptanceMlDTO);

        List<AcceptanceXmxxDTO> acceptanceXmxxDTOList = acceptanceXmxxDVMapStruct.toDTO(acceptanceXmxxListVO);
        List<AcceptanceXmxxDTO> acceptanceXmxxDTOS = acceptanceXmxxEntityService.saveList(acceptanceXmxxDTOList, mlid, djbh);
        List<AcceptanceXmxxVO> acceptanceXmxxVOList = acceptanceXmxxDVMapStruct.toVO(acceptanceXmxxDTOS);

        List<AcceptanceZjxxDTO> acceptanceZjxxDTOList = acceptanceZjxxDVMapStruct.toDTO(acceptanceZjxxListVO);
        List<AcceptanceZjxxDTO> acceptanceZjxxDTOS = acceptanceZjxxEntityService.saveList(acceptanceZjxxDTOList, mlid, djbh);
        List<AcceptanceZjxxVO> acceptanceZjxxVOList = acceptanceZjxxDVMapStruct.toVO(acceptanceZjxxDTOS);

        acceptanceBillParam.setAcceptanceMlVO(acceptanceMlVO1);
        acceptanceBillParam.setAcceptanceXmxxListVO(acceptanceXmxxVOList);
        acceptanceBillParam.setAcceptanceZjxxListVO(acceptanceZjxxVOList);

        //发布事件
        List<String> projectBhs = acceptanceXmxxDTOS.stream().map(AcceptanceXmxxDTO::getXmbh).collect(Collectors.toList());
        BillOneToManyEvent billCommonEvent = new BillOneToManyEvent(this, DocumentStatus.YSLZD,
                BillEventType.COMONETOMANYSAVE, Long.valueOf(acceptanceMlDTO.getId())
                , acceptanceMlDTO.getDjbh(), projectBhs, null, DocumentStatus.YSJD.getModeCode());
        //默认为1 ，如果扩展的项目过程可以跳过部分，请求该此部分
        applicationEventPublisher.publishEvent(billCommonEvent);
        return Result.success(acceptanceBillParam);
    }

    /**
     * 修改验收论证信息
     * @param acceptanceBillParam 验收论证信息
     * @return 结果
     */
    @RequestMapping(value = "update", method = {RequestMethod.POST})
    public Result<AcceptanceBillParam> update(@RequestBody AcceptanceBillParam acceptanceBillParam) {
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();
        String mlid = acceptanceBillParam.getAcceptanceMlVO().getMlid();
        String djbh = acceptanceBillParam.getAcceptanceMlVO().getDjbh();
        AcceptanceMlDTO dto = acceptanceMlDVMapStruct.toDTO(acceptanceBillParam.getAcceptanceMlVO());
        AcceptanceMlDTO acceptanceMlDTO = acceptanceMlEntityService.updateOne(dto, mlid, djbh);
        AcceptanceMlVO acceptanceMlVO = acceptanceMlDVMapStruct.toVO(acceptanceMlDTO);

        List<AcceptanceXmxxVO> acceptanceXmxxListVO = acceptanceBillParam.getAcceptanceXmxxListVO();
        List<AcceptanceXmxxDTO> acceptanceXmxxDTOList = acceptanceXmxxDVMapStruct.toDTO(acceptanceXmxxListVO);
        List<AcceptanceXmxxDTO> acceptanceXmxxDTOS = acceptanceXmxxEntityService.updateList(acceptanceXmxxDTOList, mlid, djbh);
        List<AcceptanceXmxxVO> acceptanceXmxxVOList = acceptanceXmxxDVMapStruct.toVO(acceptanceXmxxDTOS);

        List<AcceptanceZjxxVO> acceptanceZjxxListVO = acceptanceBillParam.getAcceptanceZjxxListVO();
        List<AcceptanceZjxxDTO> acceptanceZjxxDTOList = acceptanceZjxxDVMapStruct.toDTO(acceptanceZjxxListVO);
        List<AcceptanceZjxxDTO> acceptanceZjxxDTOS = acceptanceZjxxEntityService.updateList(acceptanceZjxxDTOList, mlid, djbh);
        List<AcceptanceZjxxVO> acceptanceZjxxVOList = acceptanceZjxxDVMapStruct.toVO(acceptanceZjxxDTOS);

        UpdateAttachmentRelUtils.updateRel(BillnoType.YSLZD, djbh);

        acceptanceBillParam.setAcceptanceMlVO(acceptanceMlVO);
        acceptanceBillParam.setAcceptanceXmxxListVO(acceptanceXmxxVOList);
        acceptanceBillParam.setAcceptanceZjxxListVO(acceptanceZjxxVOList);

        return Result.success(acceptanceBillParam);
    }

    /**
     * 删除验收论证信息
     * @param djbh 单据编号
     * @return 删除结果
     */
    @RequestMapping(value = "delete", method = {RequestMethod.POST})
    public Result<String> delete(String djbh) {
        AcceptanceMlDTO mlDTO = Optional.ofNullable(acceptanceMlEntityService.findByDjbh(djbh))
                .orElseThrow(() -> new RuntimeException("单据不存在"));
        acceptanceMlEntityService.del(djbh);
        List<AcceptanceXmxxDTO> acceptanceXmxxDTOS = acceptanceXmxxEntityService.findByDjbh(djbh);
        acceptanceXmxxEntityService.del(djbh);
        acceptanceZjxxEntityService.del(djbh);

        List<String> projectBhs = acceptanceXmxxDTOS.stream().map(AcceptanceXmxxDTO::getXmbh).collect(Collectors.toList());
        BillOneToManyEvent billCommonEvent = new BillOneToManyEvent(this, DocumentStatus.YSLZD,
                BillEventType.COMONETOMANDELETE, Long.valueOf(mlDTO.getId())
                , mlDTO.getDjbh(), projectBhs, null, DocumentStatus.YSJD.getModeCode());
        //默认为1 ，如果扩展的项目过程可以跳过部分，请求该此部分
        applicationEventPublisher.publishEvent(billCommonEvent);
        return Result.success("删除成功");
    }

    /**
     * 根据单据编号查询验收论证信息
     * @param djbh 单据编号
     * @return 查询结果
     */
    @RequestMapping(value = "findByDjbh", method = {RequestMethod.POST})
    public Result<AcceptanceBillParam> get(String djbh) {
        String kjnd = LoginInfo.getCurrAccountantYear();
        String gsdm = LoginInfo.getCurrCorpCode();

        AcceptanceMlDTO acceptanceMlDTO = acceptanceMlEntityService.findByDjbh(djbh);
        AcceptanceMlVO acceptanceMlVO = acceptanceMlDVMapStruct.toVO(acceptanceMlDTO);

        List<AcceptanceXmxxDTO> acceptanceXmxxDTOS = acceptanceXmxxEntityService.findByDjbh(djbh);
        List<AcceptanceXmxxVO> acceptanceXmxxVOList = acceptanceXmxxDVMapStruct.toVO(acceptanceXmxxDTOS);

        List<AcceptanceZjxxDTO> acceptanceZjxxDTOS = acceptanceZjxxEntityService.findByDjbh(djbh);
        List<AcceptanceZjxxVO> acceptanceZjxxVOList = acceptanceZjxxDVMapStruct.toVO(acceptanceZjxxDTOS);

        AcceptanceBillParam acceptanceBillParam = new AcceptanceBillParam();
        acceptanceBillParam.setAcceptanceMlVO(acceptanceMlVO);
        acceptanceBillParam.setAcceptanceXmxxListVO(acceptanceXmxxVOList);
        acceptanceBillParam.setAcceptanceZjxxListVO(acceptanceZjxxVOList);
        return Result.success(acceptanceBillParam);
    }
}
