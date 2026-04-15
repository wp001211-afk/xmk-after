package com.gg.grp.argument.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.argument.vo.LzglXmZjyjVO;
import com.gg.grp.argument.vo.LzglXmxxVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/04/13 15:58
 * @description: 论证管理-项目-专家意见参数
 * @version: v1.0
 */
@Data
public class LzglXmZjyjParam {

    /**
     * 项目信息
     */
    @JSONField(name = "xmxx")
    @Schema(description="项目信息")
    private LzglXmxxVO xmxx;

    /**
     * 专家意见列表
     */
    @JSONField(name = "zjyjList")
    @Schema(description="专家意见列表")
    private List<LzglXmZjyjVO> zjyjList;

    /**
     * 单据编号
     */
    @JSONField(name = "djbh")
    @Schema(description="单据编号")
    private String djbh;

    /**
     * 项目编号
     */
    @JSONField(name = "xmbh")
    @Schema(description="项目编号")
    private String xmbh;
}
