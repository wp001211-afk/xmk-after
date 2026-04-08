package com.gg.grp.base.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Arrays;
import java.util.stream.Stream;

/**
 * @author: WangPeng
 * @createTime: 2025/12/24 8:53
 * @description: 这里是需要审核的单据类型 范围小于BillnoType枚举类
 * @version: v1.0
 */
@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum CheckBillType {
    PMB(100, "PMB", "PMB", "项目备选单"),
    PMS(101, "PMS", "PMS", "项目申报单"),
    PCB(102, "PCB", "PCB", "项目修订单"),
    BGD(103, "BGD", "BGD", "项目变更申请单"),
    LZD(201, "LZD", "LZD", "项目论证单"),
    FMP(202, "FMP", "FMP", "资金匹配单"),
    // 校长办公会申请单  Principal Office Meeting
    POM(203,"POM","POM","校长办公会申请单"),
    // 党委办公会申请单 Party Committee Office Meeting
    PCO(204,"PCO","PCO","党委办公会申请单"),
    BAB(205, "BAB", "BAB", "预算申请单"),
    SGB(301, "SGB", "SGB", "项目申购单"),
    XDD(401, "XDD", "XDD", "项目下达单"),
    ZBD(402, "ZBD", "ZBD", "项目招标单"),
    KBD(403, "KBD", "KBD", "项目招标单"),
    CRB(502, "CRB", "CRB", "合同备案单"),
    YYS(700, "YYS", "YYS", "项目预验收申请单"),
    AAB(701, "AAB", "AAB", "项目验收申请单"),
    PAB(702, "PAB", "PAB", "项目验收单"),
    YSLZD(703, "YSLZD", "YSLZD", "项目验收论证单"),
    //TODO 这里是为了查询我的申请和待发起添加的单据类型
    CPB(501, "CPB", "CPB", "合同项目单"),
    CPD(601, "CPD", "CPD", "建设项目单"),
//    GBS(901, "GBS", "GBS", "预算申请事前单");
    PPB(801, "PPB", "PPB", "项目支付单");

    private Integer code;

    /**
     * 模型
     */
    private String modCode;

    /**
     * 单据类型
     */
    private String billType;

    /**
     * 描述
     */
    private String comment;

    /**
     * 查询
     *
     * @param code 代码
     * @return BillnoType模型
     */
    public static CheckBillType findByCode(Integer code) {
        return Stream.of(CheckBillType.values())
                .filter(item -> code.equals(item.getCode())).findFirst()
                .orElseThrow(() -> new RuntimeException("未找到代码:" + code + "请联系管理员"));
    }
    public static CheckBillType getByCode(String code){
        return Arrays.stream(CheckBillType.values()).filter(item -> code.equals(item.getCode().toString()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("未找到代码:" + code + "请联系管理员"));
    }

    /**
     * 查询
     *
     * @param code 代码
     * @return BillnoType模型
     */
    public static CheckBillType findByCode(String code) {
        return Stream.of(CheckBillType.values())
                .filter(item -> code.equals(String.valueOf(item.getCode()))).findFirst()
                .orElseThrow(() -> new RuntimeException("未找到代码:" + code + "请联系管理员"));
    }

    public static CheckBillType findByBillType(String billType) {
        return Stream.of(CheckBillType.values())
                .filter(item -> billType.equals(item.getBillType())).findFirst()
                .orElseThrow(() -> new RuntimeException("未找到单据:" + billType + "请联系管理员"));
    }
    /**
     * 查询
     *
     * @param modeCode 描述
     * @return BillnoType模型
     */
    public static BillnoType findByModeCode(String modeCode) {
        return Stream.of(BillnoType.values())
                .filter(item -> modeCode.equals(item.getModCode())).findFirst()
                .orElseThrow(() -> new RuntimeException("未找到单据:" + modeCode + "请联系管理员"));
    }
    /**
     * 查询
     *
     * @param comment 描述
     * @return BillnoType模型
     */
    public static BillnoType findByComment(String comment) {
        return Stream.of(BillnoType.values())
                .filter(item -> comment.equals(item.getComment())).findFirst()
                .orElseThrow(() -> new RuntimeException("未找到单据:" + comment + "请联系管理员"));
    }

    public static Integer getCodeByName(String enumName) {
        return BillnoType.valueOf(enumName).getCode();
    }


}
