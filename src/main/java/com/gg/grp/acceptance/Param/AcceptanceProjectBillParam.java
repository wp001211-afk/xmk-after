package com.gg.grp.acceptance.Param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.acceptance.vo.AcceptanceProjectVO;
import com.gg.grp.acceptance.vo.AcceptanceProjectMxxxVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/30 11:45
 * @description:
 * @version: v1.0
 */
@Data
public class AcceptanceProjectBillParam {

    /**
     * 验收项目信息表头信息
     */
    @JSONField(name = "baseInfo")
    @Schema(description = "验收项目信息表头信息")
    private AcceptanceProjectVO baseInfo;

    /**
     * 验收项目信息
     */
    @JSONField(name = "xmxxListVO")
    @Schema(description = "验收项目信息")
    private List<AcceptanceProjectMxxxVO> xmxxListVO;
}
