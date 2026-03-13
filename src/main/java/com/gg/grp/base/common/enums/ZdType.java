package com.gg.grp.base.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.stream.Stream;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum ZdType {
    CGFS("001", "采购方式","CGFS"),
    BMXX("002", "部门信息","BMXX"),
    CGLX("019", "采购类型","CGLX"),
    CGPM("004", "采购品目","CGPM"),
    CGZZFS("005", "采购组织方式","CGZZFS"),
    YSSJFS("006", "预算审计方式","YSSJFS"),
    DLZJJG("007", "代理中介机构","DLZJJG"),
    ZJLYFS("008", "专家来源方式","ZJLYFS"),
    ZCXXFL("009", "资产信息分类","ZCXXFL"),
    GBFL("010", "国标分类","GBFL"),
    ZCFL("011", "资产分类","ZCFL"),
    QDFS("012", "取得方式","QDFS"),
    SYFX("013", "使用方向","SYFX"),
    ZJFF("014", "折旧方法","ZJFF"),
    CFDD("015", "存放地点","CFDD"),
    KPFL("016", "卡片分类", "KPFL"),
    JSLZLZJG("020", "技术论证论证结果","JSLZLZJG"),
    KXXLZLZJG("021", "可行性论证论证结果","KXXLZLZJG");
    private String zddm;
    private String zdmc;
    private String zdlx;

    /**
     * 查询
     * @param code 代码
     * @return BillnoType模型
     */
    public static ZdType findByCode(Integer code){
        return Stream.of(ZdType.values())
                .filter(item -> code.toString().equals(item.getZddm())).findFirst()
                .orElseThrow(() -> new RuntimeException("未找到代码:" + code + "请联系管理员"));
    }
    /**
     * 查询
     * @param code 代码
     * @return BillnoType模型
     */
    public static ZdType findByCode(String code){
        return Stream.of(ZdType.values())
                .filter(item -> code.equals(String.valueOf(item.getZddm()))).findFirst()
                .orElseThrow(() -> new RuntimeException("未找到代码:" + code + "请联系管理员"));
    }

    public static ZdType findByZdlx(String zdlx) {
        return Stream.of(ZdType.values())
                .filter(item -> zdlx.equals(item.getZdlx())).findFirst()
                .orElseThrow(() -> new RuntimeException("未找到单据:" + zdlx + "请联系管理员"));
    }

    public static String getCodeByName(String enumName) {
        return ZdType.valueOf(enumName).getZddm();
    }

}
