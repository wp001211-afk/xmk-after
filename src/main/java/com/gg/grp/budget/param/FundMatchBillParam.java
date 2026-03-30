package com.gg.grp.budget.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.budget.model.FundMatchProjectMlEntity;
import com.gg.grp.budget.vo.FundMatchDetailsVO;
import com.gg.grp.budget.vo.FundMatchProjectMlVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/03/27 16:27
 * @description:
 * @version: v1.0
 */
@Data
@Schema(description = "资金匹配申请单参数")
public class FundMatchBillParam {

    @Schema(description = "资金匹配表头基本信息")
    @JSONField(name = "baseInfo")
    private FundMatchProjectMlVO fundMatchProjectMlVO;

    @Schema(description = "资金匹配明细")
    @JSONField(name = "Details")
    private List<FundMatchDetailsVO> fundMatchDetailsVOS;


}
