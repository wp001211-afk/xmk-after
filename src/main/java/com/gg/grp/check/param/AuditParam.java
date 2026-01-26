package com.gg.grp.check.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.tool.FieldValidator;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author: WangPeng
 * @createTime: 2025/11/14 16:07
 * @description:
 * @version: v1.0
 */
@Data
public class AuditParam {
    /** 单据编号 */
    @JSONField(name = "billNo")
    protected String billNo;

    /** 单据id */
    @JSONField(name = "billId")
    protected Long billId;

    /** 审核人 */
    @JSONField(name = "auditor")
    protected String auditor;

    /** 审核意见 */
    @JSONField(name = "opinion")
    protected String opinion;

    /** 是否终审 */
    @JSONField(name = "auditFlag")
    protected Boolean auditFlag;

    /** 金额 */
    protected BigDecimal money;

    /** 验收单类别（初级、终级） */
    private String ysdlb;

    /**
     * 审核类型
     */
    @JSONField(name = "atype")
    private String atype;

    /**
     * 操作名称 区分是提交操作还是审核操作
     */
    @JSONField(deserialize = false, serialize = false)
    private String czmc;

    /**
     * 业务类型代码
     */
    @JSONField(name = "business")
    @Schema(description = "业务类型代码")
    private String business;

    /**
     * 参数校验方法
     */
    public void validateParam() {
        FieldValidator.requireNonBlank(this.getBillNo(), "单据编号");
//        FieldValidator.requireNonNull(this.getBillId(), "单据ID");
        FieldValidator.requireNonNull(this.getMoney(), "金额");
    }

}
