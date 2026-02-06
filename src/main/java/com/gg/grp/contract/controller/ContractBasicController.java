package com.gg.grp.contract.controller;

import com.gg.grp.base.common.consts.Result;
import com.gg.grp.contract.dto.ContractBasicDTO;
import com.gg.grp.contract.mapStruct.ContractBasicDVMapStruct;
import com.gg.grp.contract.param.ContractBasicQryParam;
import com.gg.grp.contract.service.ContractBasicEntityService;
import com.gg.grp.contract.vo.ContractBasicVO;
import com.gg.grp.contract.vo.ContractProjectMlVO;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author: WangPeng
 * @createTime: 2026/01/26 11:15
 * @description:
 * @version: v1.0
 */
@RestController
@RequestMapping("/contractBase")
@Tag(name = "合同基础信息说明", description = "合同基础信息接口")
@RequiredArgsConstructor
public class ContractBasicController {

    private final ContractBasicEntityService contractBasicEntityService;
    private final ContractBasicDVMapStruct contractBasicDVMapStruct;
    @Schema(description = "查询待签订列表信息")
     @RequestMapping(value = "/queryList", method = {RequestMethod.POST})
     public Result<PageInfo<ContractBasicVO>> queryList(@RequestBody ContractBasicQryParam queryParams) {
        PageInfo<ContractBasicDTO> dtoPageInfo =contractBasicEntityService.queryList(queryParams);
        PageInfo<ContractBasicVO> VOPageInfo = new PageInfo<>();
        BeanUtils.copyProperties(dtoPageInfo, VOPageInfo);
        VOPageInfo.setList(contractBasicDVMapStruct.toVO(dtoPageInfo.getList()));
        return Result.success(VOPageInfo);
     }


}
