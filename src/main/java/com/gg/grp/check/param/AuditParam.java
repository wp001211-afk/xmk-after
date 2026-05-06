package com.gg.grp.check.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.gg.grp.base.common.tool.FieldValidator;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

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
    private String billNo;
 
    /** 单据id */
    @JSONField(name = "billId")
    private Long billId;

    /** 审核人 */
    @JSONField(name = "auditor")
    private String auditor;
    /** 审核人代码 */
    @JSONField(name = "auditorCode")
    private String auditorCode;

    @JSONField(name = "auditorDtos")
    private List<AuditorDto> auditorDtos;
    /** 审核意见 */
    @JSONField(name = "opinion")
    private String opinion;

    /** 是否终审 */
    @JSONField(name = "auditFlag")
    private Boolean auditFlag;

    /** 金额 */
    private BigDecimal money;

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
     * 签批标志
     */
    @JSONField(name = "countersignFlag")
    private Integer countersignFlag;

    /**
     * 知会接收人
     */
    @JSONField(name = "zhjsrList")
    private List<String> zhjsrList;

    /**
     * 知会接收人名称
     */
    private String zhjsmc;

    /**
     * 参数校验方法
     */
    public void validateParam() {
        FieldValidator.requireNonBlank(this.getBillNo(), "单据编号");
//        FieldValidator.requireNonNull(this.getBillId(), "单据ID");
        FieldValidator.requireNonNull(this.getMoney(), "金额");
    }

    @Data
    public class AuditorDto{
        private String auditor;
        private String auditorCode;
    }
}
