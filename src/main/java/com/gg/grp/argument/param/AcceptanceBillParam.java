// NEW_FILE: C:\xmk\jsxmk-after\src\main\java\com\gg\grp\acceptance\param\AcceptanceBillParam.java
package com.gg.grp.argument.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.argument.vo.AcceptanceMlVO;
import com.gg.grp.argument.vo.AcceptanceXmxxVO;
import com.gg.grp.argument.vo.AcceptanceZjxxVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 11:17
 * @description: 验收论证管理参数类
 * @version: v1.0
 */
@Data
@Schema(description = "验收论证管理参数类")
public class AcceptanceBillParam {

    @JSONField(name = "baseInfo")
    @Schema(description = "验收论证信息表头信息")
    private AcceptanceMlVO acceptanceMlVO;

    @JSONField(name = "acceptanceZjxxVO")
    @Schema(description = "验收论证专家信息")
    private List<AcceptanceZjxxVO> acceptanceZjxxListVO;

    @JSONField(name = "acceptanceXmxxVO")
    @Schema(description = "验收论证项目信息")
    private List<AcceptanceXmxxVO> acceptanceXmxxListVO;
}
