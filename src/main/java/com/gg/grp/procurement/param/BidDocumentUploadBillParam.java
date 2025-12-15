package com.gg.grp.procurement.param;

import com.gg.grp.procurement.model.vo.BidDocumentUploadVO;
import com.gg.grp.subscribe.vo.SgProcurementInformationVO;
import lombok.Data;

/**
 * @author: WangPeng
 * @createTime: 2025/12/13 9:02
 * @description:
 * @version: v1.0
 */
@Data
public class BidDocumentUploadBillParam {

    private BidDocumentUploadVO bidDocumentUploadVO;

    private SgProcurementInformationVO sgProcurementInformationVO;
}
