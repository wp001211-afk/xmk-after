package com.gg.grp.base.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * 单据类型枚举
 */
@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum BillnoType {

    /**
     * 资产申请目录
     */
    ZCSQ(301, "ASSET", "ZCSQ", "资产申请", "asset-01"),
    PMS(101, "PMS", "PMS", "项目申报","pms-01");

    /**
     * 代码
     */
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

    public static Integer getCodeByName(String enumName) {
        return BillnoType.valueOf(enumName).getCode();
    }

} 