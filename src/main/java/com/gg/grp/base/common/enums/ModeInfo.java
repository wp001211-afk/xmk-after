package com.gg.grp.base.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Arrays;

/**
 * @author: WangPeng
 * @createTime: 2025/11/14 10:15
 * @description:
 * @version: v1.0
 */
@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum ModeInfo {

    PMB("PMB", "100"),
    PMS("PMS", "101"),
    PCB("PCB", "102"),
    BGD("BGD", "103"),
    LZD("LZD", "201"),
    FMP("FMP", "202"),
    POM("POM", "203"),
    PCO("PCO", "204"),
    BAB("BAB", "205"),
    SGB("SGB", "301"),
    XDD("XDD", "401"),
    ZBD("ZBD", "402"),
    KBD("KBD", "403"),
    CPB("CPB", "501"),
    CRB("CRB", "502"),
    CPD("CPD", "601"),
    YYS("YYS", "700"),
    AAB("AAB", "701"),
    PAB("PAB", "702"),
    YSLZD("YSLZD", "703"),
    PPB("PPB", "801"),
    GBS("GBS", "901"),;
    /**
     * 模型名称
     */
    private String modeName;

    /**
     * biz 开头
     */
    private String bizCode;

    public  static ModeInfo findByModeName(String modeName){
        return Arrays.stream(ModeInfo.values())
                .filter(modeInfo -> modeInfo.getModeName().equals(modeName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("未找到对应的模型"));
    }
}
