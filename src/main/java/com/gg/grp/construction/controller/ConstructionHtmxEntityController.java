package com.gg.grp.construction.controller;
import com.gg.grp.construction.model.ConstructionHtmxEntity;
import com.gg.grp.construction.service.ConstructionHtmxEntityService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
* 建设——合同明细表(JSXMK.CONSTRUCTION_HTMX)表控制层
*
* @author WangPeng
*/
@RestController
@RequestMapping("/JSXMK.CONSTRUCTION_HTMX")
@RequiredArgsConstructor
public class ConstructionHtmxEntityController {

    
    private final ConstructionHtmxEntityService constructionHtmxEntityService;

    /**
    * 通过主键查询单条数据
    *
    * @param id 主键
    * @return 单条数据
    */
    @GetMapping("selectOne")
    public ConstructionHtmxEntity selectOne(Integer id) {

//    return constructionHtmxEntityService.selectByPrimaryKey(id);
        return null;
    }

}
