package com.gg.grp.construction.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.construction.model.ConstructionHtmxEntity;
import com.gg.grp.construction.vo.ConstructionContentVO;
import com.gg.grp.construction.vo.ConstructionHtmxVO;
import com.gg.grp.construction.vo.ConstructionMlVO;
import com.gg.grp.construction.vo.ConstructionPlanVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/16 11:55
 * @description:
 * @version: v1.0
 */
@Data
@Schema(description = "保存建设管理参数")
public class ConstructionBillParam {

    /**
     *项目建设表头信息
     */
    @JSONField(name = "baseInfo")
    @Schema(description = "项目建设表头信息")
    private ConstructionMlVO constructionMlVO;

    /**
     *建设项目内容
     */
    @JSONField(name = "contentList")
    @Schema(description = "建设项目内容")
    private List<ConstructionContentVO> constructionContentVOList;

    /**
     *项目建设主体计划
     */
    @JSONField(name = "planList")
    @Schema(description = "项目建设主体计划")
    private List<ConstructionPlanVO> constructionPlanVOList;

    /**
     *建设合同明细
     */
    @JSONField(name = "htmxList")
    private List<ConstructionHtmxVO> constructionHtmxVOList;

}
