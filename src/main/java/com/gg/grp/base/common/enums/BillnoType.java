package com.gg.grp.base.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Arrays;
import java.util.stream.Stream;

/**
 * 单据类型枚举
 */
@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum BillnoType {

    /**
     * 项目备选单
     */
    PMB(100, "PMB", "PMB", "项目备选单","pmb-01","备选项目流程"),
    /**
     * 项目申报
     */
    PMS(101, "PMS", "PMS", "项目申报单","pms-01","项目申报流程"),
    /**
     * 项目修订
     */
    PCB(102, "PCB", "PCB", "项目修订单","pcb-01","项目修订流程"),
    /**
     * 项目变更申请单
     */
    BGD(103, "BGD", "BGD", "项目变更申请单","bgd-01","项目变更申请流程"),
    LZD(201, "LZD", "LZD", "项目论证单","lzd-01","项目论证流程"),
    FMP(202,"FMP","FMP","资金匹配单","fmp-01","资金匹配流程"),
    // 校长办公会申请单  Principal Office Meeting
    POM(203,"POM","POM","校长办公会申请单","pom-01","校办公会申请流程"),
    // 党委办公会申请单 Party Committee Office Meeting
    PCO(204,"PCO","PCO","党委办公会申请单","pocm-01","党委办公会申请流程"),
    BAB(205, "BAB", "BAB", "预算申请单","bab-01","预算申请流程"),
    SGB(301, "SGB", "SGB", "项目申购单","sgb-01","项目申购流程"),
    /**
     * * 确认书下达
     */
    XDD(401, "XDD", "XDD", "项目下达单", "xdd-01","确认单下达流程"),

    /**
     * * 招标文件上传
     */
    ZBD(402, "ZBD", "ZBD", "项目招标单", "zbd-01","招标文件确认流程"),

    /**
     * * 中标信息录入
     */
    KBD(403, "KBD", "KBD", "项目开标单", "kbd-01","项目开标结果流程"),
    CPB(501, "CPB", "CPB", "合同情况说明单", "cpb-01","合同情况说明流程"),
    CRB(502, "CRB", "CRB", "合同备案单", "crb-01","合同备案流程"),
    CPD(601, "CPD", "CPD", "建设项目单", "cpd-01","建设项目流程"),
    YYS(700, "YYS", "YYS", "项目预验收申请单", "yys-01","项目预验收流程"),
    AAB(701, "AAB", "AAB", "项目验收申请单", "aab-01","项目验收申请流程"),
    PAB(702, "PAB", "PAB", "项目验收单", "pab-01","项目验收流程"),
    YSLZD(703, "YSLZD", "YSLZD", "项目验收论证单","lzd-01","项目验收论证流程"),
    PPB(801, "PPB", "PPB", "项目支付单", "ppb-01","项目支付流程"),

    GBS(901, "GBS", "GBS", "预算申请单", "gbs-01","项目预算申请流程"),
    TEM(000, "TEM", "TEM", "项目模板", "ppb-01",""),
    ;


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
     * 菜单
     */
    private String menu;
    /**
     * 流程名称
     */
    private String flowName;

    /**
     * 查询
     *
     * @param code 代码
     * @return BillnoType模型
     */
    public static BillnoType findByCode(Integer code) {
        return Stream.of(BillnoType.values())
                .filter(item -> code.equals(item.getCode())).findFirst()
                .orElseThrow(() -> new RuntimeException("未找到代码:" + code + "请联系管理员"));
    }
    public static BillnoType getByCode(String code){
        return Arrays.stream(BillnoType.values()).filter(item -> code.equals(item.getCode().toString()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("未找到代码:" + code + "请联系管理员"));
    }

    /**
     * 查询
     *
     * @param code 代码
     * @return BillnoType模型
     */
    public static BillnoType findByCode(String code) {
        return Stream.of(BillnoType.values())
                .filter(item -> code.equals(String.valueOf(item.getCode()))).findFirst()
                .orElseThrow(() -> new RuntimeException("未找到代码:" + code + "请联系管理员"));
    }

    public static BillnoType findByBillType(String billType) {
        return Stream.of(BillnoType.values())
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

    public static BillnoType findByDocumentStatus(DocumentStatus documentStatus) {
        return Stream.of(BillnoType.values())
                .filter(item -> documentStatus.getModeCode().equals(item.getModCode())).findFirst()
                .orElseThrow(() -> new RuntimeException("未找到单据:" + documentStatus.getModeCode() + "请联系管理员"));
    }

    public static Integer getCodeByName(String enumName) {
        return BillnoType.valueOf(enumName).getCode();
    }

    public static void main(String[] args) {
        BillnoType byCode = findByCode(101);
        System.out.println("byCode = " + byCode);
        BillnoType byCode1 = getByCode("101");
        System.out.println("byCode1 = " + byCode1);
    }
} 