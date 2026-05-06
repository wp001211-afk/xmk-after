package com.gg.grp.acceptance.controller;

import com.gg.grp.acceptance.model.AcceptanceAdvanceApplyHtmxEntity;
import com.gg.grp.acceptance.service.AcceptanceAdvanceApplyHtmxEntityService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
* 预验收申请合同明细表(JSXMK.ACCEPTANCE_ADVANCE_APPLY_HTMX)表控制层
*
* @author WangPeng
*/
@RestController
@RequestMapping("/JSXMK.ACCEPTANCE_ADVANCE_APPLY_HTMX")
@RequiredArgsConstructor
public class AcceptanceAdvanceApplyHtmxEntityController {

    private final AcceptanceAdvanceApplyHtmxEntityService acceptanceAdvanceApplyHtmxEntityService;

    /**
    * 通过主键查询单条数据
    *
    * @param id 主键
    * @return 单条数据
    */
    @GetMapping("selectOne")
    public AcceptanceAdvanceApplyHtmxEntity selectOne(Integer id) {
        return acceptanceAdvanceApplyHtmxEntityService.selectByPrimaryKey(id);
    }

}
