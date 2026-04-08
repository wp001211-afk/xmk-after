package com.gg.grp.argument.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.argument.vo.LzglMlVO;
import com.gg.grp.argument.vo.LzglXmxxVO;
import com.gg.grp.argument.vo.LzglZjxxVO;
import com.gg.grp.base.common.enums.BillnoType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/11/28 11:17
 * @description:
 * @version: v1.0
 */
@Data
@Schema(description = "论证管理参数类")
public class LzglBillParam {

    @JSONField(name = "baseInfo")
    @Schema(description = "论证信息表头信息")
    private LzglMlVO lzglMlVO;

    @JSONField(name = "lzglZjxxVO")
    @Schema(description = "论证专家信息")
    private List<LzglZjxxVO> lzglZjxxListVO;

    @JSONField(name = "lzglXmxxVO")
    @Schema(description = "论证项目信息")
    private List<LzglXmxxVO> lzglXmxxListVO;

    @JSONField(name = "billnoType")
    @Schema(description = "单据类型")
    private BillnoType billnoType;

}
