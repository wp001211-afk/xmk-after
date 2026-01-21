package com.gg.grp.base.common.enums;

import lombok.Getter;

/**
 * 单据事件类型枚举
 */
@Getter
public enum BillEventType {
    /**
     * 事件是通过禁金职大搬运过来的，事件可能这边不太需要
     */
    PMSSAVE("PMSSAVE", "项目立项保存"),
    PCBSAVE("PCBSAVE", "项目修订保存"),
    SGBCHECK("SGBCHECK", "项目申购审核"),
    LZDCHECK("LZDCHECK", "论证单审核中"),
    LZDCHECKED("LZDCHECKED", "论证单审核完"),
    SGGLCOMMIT("SGGLCOMMIT", "论证单审核中"),
    CGZBCHECKED("CGZBCHECKED", "招标文件审核完"),
//    PWSCHECK("PWSCHECK", "项目立项审核相关"),
//    HBGSAVE("HBGSAVE", "预算保存"),
//    HBGCHECK("HBGCHECK", "预算立项审核相关"),
//    CGLXSAVE("CGLXSAVE", "采购立项保存"),
//    CGCHECK("CGCHECK", "采购审核相关"),
//    CGLXDELETE("CGLXDELETE", "采购立项删除"),
//    CGSAVE("CGSAVE", "采购保存"),
//    CGDELETE("CGDELETE", "采购删除"),
//    HTSAVE("HTSAVE", "合同保存"),
//    HTCHECK("HTCHECK", "合同审核相关"),
//    YSSAVE("YSSAVE", "验收保存"),
//    YSCHECK("YSCHECK", "验收审核相关"),
    COMMONDELETE("COMMONDELETE", "通用删除"),
    COMMONSAVE("COMMONSAVE", "通用保存"),
    COMMONCHECK("COMMONCHECK", "通用审核"),
    COMONETOMANYSAVE("COMONETOMANYSAVE", "通用一对多保存"),
    COMONETOMANCHECK("COMONETOMANCHECK", "通用一对多审核"),
    COMONETOMANDELETE("COMONETOMANDELETE", "通用一对多删除"),
    ;

    private final String eventType;
    private final String eventName;

    BillEventType(String eventType, String eventName) {
        this.eventType = eventType;
        this.eventName = eventName;
    }

    /**
     * 根据事件类型编码获取枚举
     */
    public static BillEventType getByEventType(String eventType) {
        for (BillEventType type : values()) {
            if (type.getEventType().equals(eventType)) {
                return type;
            }
        }
        return null;
    }

    /**
     * 检查事件类型是否存在
     */
    public static boolean contains(String eventType) {
        return getByEventType(eventType) != null;
    }
}