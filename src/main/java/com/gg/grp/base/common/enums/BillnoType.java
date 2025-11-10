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
     * 采购计划
     */
//    CGJH(201, "GPM", "CGJH", "采购计划", "purchase-01"),

    /**
     * 采购申请
     */
//    CGSQ(202, "GPM", "CGSQ", "采购申请", "purchase-02"),

    /**
     * 采购招标申请
     */
//    CGZB(203, "GPM", "CGZB", "采购招标申请", "purchase-03"),

    /**
     * 采购结果
     */
//    CGJG(204, "GPM", "CGDJ", "采购登记", "purchase-04"),

    /**
     * 采购验收
     */
//    CGYS(205, "GPM", "CGYS", "采购验收", "purchase-05"),

    /**
     * 资产申请目录
     */
    ZCSQ(301, "ASSET", "ZCSQ", "资产申请", "asset-01"),

    /**
     * 资产登记目录
     */
    ZCDJ(302, "ASSET", "ZCDJ", "资产登记", "asset-02"),

    /**
     * 资产管理
     */
    ZCGL(303, "ASSET", "ZCGL", "资产管理", "asset-03"),

    /**
     * 资产处置目录
     */
    ZCCZ(304, "ASSET", "ZCCZ", "资产处置", "asset-04"),

    /**
     * 资产保修目录
     */
    ZCBX(305, "ASSET", "ZCBX", "资产保修", "asset-05"),

    /**
     * 资产配置目录
     */
    ZCPZ(306, "ASSET", "ZCPZ", "资产配置", "asset-06"),
    /**
     * 资产转移目录
     */
    ZCZY(307, "ASSET", "ZCZY", "资产转移", "asset-07"),
    /**
     * 资产更新目录
     */
    ZCGX(308, "ASSET", "ZCGX", "资产更新", "asset-08"),
    /**
     * 资产延用目录
     */
    ZCYY(309, "ASSET", "ZCYY", "资产延用", "asset-09"),
    /**
     * 资产报失目录
     */
    ZCBS(310, "ASSET", "ZCBS", "资产报失", "asset-10"),
    /**
     * 离职移交目录
     */
    LZYJ(311, "ASSET", "LZYJ", "离职移交", "asset-11"),
    /**
     * 资产交库目录
     */
    ZCJK(312, "ASSET", "ZCJK", "资产交库", "asset-12");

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

    public static List<Integer> getCodeListByUserBusiness() {
        return Arrays.asList(
                BillnoType.ZCBX.getCode(), BillnoType.ZCZY.getCode(), BillnoType.ZCGX.getCode(),
                BillnoType.ZCYY.getCode(), BillnoType.ZCBS.getCode(), BillnoType.LZYJ.getCode(),
                BillnoType.ZCJK.getCode()
        );
    }

    public static List<String> getBillTyeListByUserBusiness() {
        return Arrays.asList(
                BillnoType.ZCBX.getBillType(), BillnoType.ZCZY.getBillType(), BillnoType.ZCGX.getBillType(),
                BillnoType.ZCYY.getBillType(), BillnoType.ZCBS.getBillType(), BillnoType.LZYJ.getBillType(),
                BillnoType.ZCJK.getBillType()
        );
    }

} 