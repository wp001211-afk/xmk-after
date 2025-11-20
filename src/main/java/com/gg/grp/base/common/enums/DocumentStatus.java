package com.gg.grp.base.common.enums;

import com.gg.grp.base.common.exception.GlobalException;
import lombok.Getter;

import java.util.stream.Stream;

/**
 * @author: WangPeng
 * @createTime: 2025/11/14 15:28
 * @description:
 * @version: v1.0
 */
@Getter
public enum DocumentStatus {
    PMS("000101", "pmsXmxxEntityServiceImpl", "pmsXmxxEntityServiceImpl", "项目申报", "PMS", 1),
    HB6("000014", "ProjectFundService", "GBSService", "预算申报", "GBS", 2),
    G6("", "", "GBService", "采购阶段", "CG", 5),
    C6LX("000018", "PurchaseService", "C6LXService", "采购方式", "C6LX", 5),
    CGZBMJ("000019", "TenderService", "CGZBMJService", "采购程序文件", "CGZBMJ", 6),
    G6KPB("000020", "BidOpenEvaluateService", "C6KPBService", "采购开环", "C6KPB", 7),
    C6DJ("000021", "PurchaseRegService", "C6DJService", "采购登记", "C6DJ", 8),
    C6JX("000022", "ProcurementCourseService", "C6JXService", "采购结束", "C6JX11", 9),
    C6DJMEI("000022", "PurchaseRegistrationService", "C6DJService", "采购登记", "C6DJ", 9),
    CGZBBG("000023", "ProcurementBidChangesService", "CGZBBSService", "采购程序文件", "CGZBBG", 10),
    CJYSQ("000016", "YsdmLEntityService", "YsdmLEntityService", "初级验收单", "CJYSQ", 11),
    ZJYSQ("000017", "YsdmLEntityService", "YsdmLEntityService", "终极验收单", "ZJYSQ", 12);

    private final String flowCode;
    private final String serviceName;
    private final String objectServiceName;
    private final String modeName;
    private final String modeCode;
    private final Integer sortOrder;

    DocumentStatus(String flowCode, String serviceName, String objectServiceName, String modeName, String modeCode, Integer sortOrder) {
        this.flowCode = flowCode;
        this.serviceName = serviceName;
        this.objectServiceName = objectServiceName;
        this.modeName = modeName;
        this.modeCode = modeCode;
        this.sortOrder = sortOrder;
    }
    public static DocumentStatus findByModeCode(String modeCode) {
        return Stream.of(DocumentStatus.values())
                .filter(item -> modeCode.equals(item.getModeCode()))
                .findFirst()
                .orElseThrow(() -> new GlobalException("未找到代码:" + modeCode + "请联系管理员"));
    }

    public static DocumentStatus findByFlowCode(String flowCode) {
        return Stream.of(DocumentStatus.values())
                .filter(item -> flowCode.equals(item.getFlowCode()))
                .findFirst()
                .orElseThrow(() -> new GlobalException("未找到代码:" + flowCode + "请联系管理员"));
    }
    public static DocumentStatus findByModeName(String ModeName) {
        return Stream.of(DocumentStatus.values())
                .filter(item -> ModeName.equals(item.getFlowCode()))
                .findFirst()
                .orElseThrow(() -> new GlobalException("未找到代码:" + ModeName + "请联系管理员"));
    }

}
