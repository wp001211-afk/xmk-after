package com.gg.grp.budget.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.budget.vo.YssqMlVO;
import com.gg.grp.budget.vo.YssqZjysmxVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/02/05 18:07
 * @description:
 * @version: v1.0
 */
@Data
@Schema(description = "预算申请参数类")
public class YssqBillParam {

    @JSONField(name = "baseInfo")
    @Schema(description = "预算申请信息主表")
    private YssqMlVO baseInfo;


    /**
     * 资金预算明细
     */
    @JSONField(name = "budgetDetails")
    @Schema(description = "资金预算明细")
    private List<YssqZjysmxVO> zjysmxList;
}
