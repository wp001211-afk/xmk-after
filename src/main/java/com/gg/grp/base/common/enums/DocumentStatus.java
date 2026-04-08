package com.gg.grp.base.common.enums;

import com.gg.grp.base.common.exception.GlobalException;
import lombok.Getter;

import java.util.stream.Stream;

/**
 * 注，实现ProjectLifeService与ProjectUpdateAudit实现接口都由objectServiceName这一个实现类全部实现了
 * 故目前serviceName是用于记录实现CheckBillMet的类名
 * @author: WangPeng
 * @createTime: 2025/11/14 15:28
 * @description:
 * @version: v1.0
 */
@Getter
public enum DocumentStatus {
    PMS("000101", "ProjectQryServiceImpl", "pmsXmxxEntityServiceImpl", "已申报", "PMS", 1.0),
    PMB("000100", "pmsXmylxEntityServiceImpl", "pmsXmylxEntityServiceImpl", "项目备选单", "PMB", 0.5),

    LZJD("", "", "", "已论证", "LZJD", 2.0),
    LZD("000201", "LzglQryServiceImpl", "LzglMlEntityServiceImpl", "项目论证单", "LZD", 2.1),
    FMP("000202", "fundMatchProjectMlEntityServiceImpl", "fundMatchProjectMlEntityServiceImpl", "资金匹配单", "FMP", 2.2),
    POM("000203", "LzglQryServiceImpl", "LzglMlEntityServiceImpl", "校长办公申请单", "POM", 2.3),
    PCO("000204", "LzglQryServiceImpl", "LzglMlEntityServiceImpl", "党委会申请单", "PCO", 2.4),

    XDJD("", "", "", "项目修订阶段", "XDJD", 2.5),
    PCB("000102", "projectChangeEntityServiceImpl", "projectChangeEntityServiceImpl", "项目修订单", "PCB", 2.6),

    SDSHZ("", "", "", "审定审核中", "SDSHZ", 3.0),

    YSSQJD("", "", "", "预算申请阶段", "YSSQJD", 3.1),
    BAB("000205", "yssqMlEntityServiceImpl", "yssqMlEntityServiceImpl", "项目预算申请单", "BAB", 3.2),

    SGJD("", "", "", "待申购", "SGJD", 4.0),
    SGB("000301", "sgglMlEntityServiceImpl", "sgglMlEntityServiceImpl", "项目申购单", "SGB", 4.1),

    YTJCG("", "", "", "已提交采购", "YTJCG", 5.0),

    YSG("", "", "", "已申购", "YSG", 6.0),
    XDD("000401", "confirmationNoticeServiceImpl", "confirmationNoticeServiceImpl", "项目下达单", "XDD", 6.1),

    CGZBJD("", "", "", "已实施采购", "CGZBJD", 7.0),

    ZBWJQR("", "", "", "招标文件确认", "ZBWJQR", 8.0),
    ZBD("000402", "bidDocumentUploadServiceImpl", "bidDocumentUploadServiceImpl", "项目招标单", "ZBD", 7.1),

    YZB("", "", "", "已中标", "YZB", 9.0),
    KBD("000403", "bidWinInfoServiceImpl", "bidWinInfoServiceImpl", "项目开标单", "KBD", 8.1),


    QDJD("", "", "", "合同签订", "QDJD", 10.0),
    CPB("000501", "contractProjectMlEntityServiceImpl", "contractProjectMlEntityServiceImpl", "合同项目单", "CPB", 10.1),
    CRB("000502", "contractRecordMlEntityServiceImpl", "contractRecordMlEntityServiceImpl", "合同备案单", "CRB", 10.2),

    JSJD("", "", "", "建设中", "JSJD", 11.0),
    CPD("000601", "constructionMlEntityServiceImpl", "constructionMlEntityServiceImpl", "建设项目单", "CPD", 11.1),

    YSJD("", "", "", "已验收", "YSJD", 12.0),
    YYS("000700", "acceptanceAdvanceApplyMlEntityServiceImpl", "acceptanceAdvanceApplyMlEntityServiceImpl", "项目预验收申请单", "YYS", 12.1),
    AAB("000701", "acceptanceApplyEntityServiceImpl", "acceptanceApplyEntityServiceImpl", "项目验收申请单", "AAB", 12.2),
    PAB("000702", "acceptanceProjectEntityServiceImpl", "acceptanceProjectEntityServiceImpl", "项目验收单", "PAB", 12.3),
    YSLZD("000703", "acceptanceQryServiceImpl", "acceptanceMlEntityServiceImpl", "项目验收论证单", "YSLZD", 12.4),
    ZFJD("", "", "", "已支付", "ZFJD", 13.0),
    PPB("000801", "payProjectMlEntityServiceImpl", "payProjectMlEntityServiceImpl", "项目支付单", "PPB", 13.1),
    BGD("000103", "xmbgsqdEntityServiceImpl", "xmbgsqdEntityServiceImpl", "项目变更申请单", "BGD", 20.0),
    GBS("000901", "hbgXmmlEntityServiceImpl", "hbgXmmlEntityServiceImpl", "预算申请单", "GBS", 21.0);

    private final String flowCode;
    private final String serviceName;
    private final String objectServiceName;
    private final String modeName;
    private final String modeCode;
    private final Double sortOrder;

    DocumentStatus(String flowCode, String serviceName, String objectServiceName, String modeName, String modeCode, Double sortOrder) {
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
    public static DocumentStatus findByBillNoType(BillnoType billnoType) {
        return Stream.of(DocumentStatus.values())
                .filter(item -> billnoType.getModCode().equals(item.getModeCode()))
                .findFirst()
                .orElseThrow(() -> new GlobalException("未找到代码:" + billnoType.getModCode() + "请联系管理员"));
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
