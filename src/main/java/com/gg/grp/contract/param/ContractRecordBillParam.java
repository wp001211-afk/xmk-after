package com.gg.grp.contract.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.contract.vo.ContractRecordMlVO;
import com.gg.grp.contract.vo.ContractRecordQrsxxVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2025/12/18 19:50
 * @description:
 * @version: v1.0
 */
@Data
public class ContractRecordBillParam {

    /**
     * 基本信息
     */
    @JSONField(name = "baseInfo")
    @Schema(description = "基本信息")
    private ContractRecordMlVO contractRecordMlVO;

    /**
     * 确认书信息
     */
    @JSONField(name = "confirmationNotice")
    @Schema(description = "确认书信息")
    private ContractRecordQrsxxVO contractRecordQrsxxVO;

}
