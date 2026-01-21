package com.gg.grp.subscribe.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.project.vo.*;
import com.gg.grp.subscribe.vo.SgProcurementInformationVO;
import com.gg.grp.subscribe.vo.SgZjysmxVO;
import com.gg.grp.subscribe.vo.SgglMlVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/10 11:42
 * @description: 申购单参数类
 * @version: v1.0
 */
@Data
@Schema(description = "申购单参数类")
public class SubscribeBillParam {

    /**
     * 项目表头信息
     */
    @JSONField(name = "baseInfo")
    @Schema(description = "项目表头信息")
    private SgglMlVO sgglMlVO;

    /**
     * 采购方案信息表
     */
    @JSONField(name = "procurementInfoList")
    @Schema(description = "采购方案信息表")
    private List<SgProcurementInformationVO> sgProcurementInformationVOList;

    /**
     * 资金预算明细
     */
    @JSONField(name = "budgetDetails")
    @Schema(description = "资金预算明细")
    private List<SgZjysmxVO> sgZjysmxVOList;
    /**
     * 项目资金来源
     */
    @JSONField(name = "fundsSourceList")
    @Schema(description = "项目资金来源")
    private List<PmsFundsSourceVO> fundsSourceList;

    /**
     * 项目小组成员
     */
    @JSONField(name = "groupMemberList")
    @Schema(description = "项目小组成员")
    private List<PmsGroupMemberVO> groupMemberList;



    /**
     * 项目测算依据--》对应预算的明细数据
     */
    @JSONField(name = "mxsjList")
    private List<PmsCsyjVO> csyjList;

    /**
     * 年度绩效--》对应预算的绩效目标
     */
    @JSONField(name = "jxmb")
    private PmsNdjxVO ndjxVO;

    /**
     * 项目绩效指标--》对应预算的年度绩效指标
     */
    @JSONField(name = "ndjxzbList")
    private List<PmsXmjxzbVO> xmjxzbList;

}
