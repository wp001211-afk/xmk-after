package com.gg.grp.procurement.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.procurement.model.dto.BidDocumentUploadDTO;
import com.gg.grp.procurement.model.pojo.BidDocumentUpload;
import com.gg.grp.procurement.model.vo.BidDocumentUploadVO;

public interface IBidDocumentUploadService extends IService<BidDocumentUpload> {

    IPage<BidDocumentUploadVO> selectBidDocumentUploadPage(BidDocumentUploadDTO dto);

    BidDocumentUploadVO selectBidDocumentUploadById(Long id);

    boolean insertBidDocumentUpload(BidDocumentUpload entity);

    boolean updateBidDocumentUpload(BidDocumentUpload entity);

    boolean deleteBidDocumentUploadByIds(Long[] ids);

    boolean deleteBidDocumentUploadById(Long id);

    BidDocumentUploadVO selectBidDocumentUploadByDjbh(String djbh);

    boolean deleteBidDocumentUploadByDjbh(String djbh);

    boolean deleteBidDocumentUploadByDjbhs(String[] djbhs);

    /**
     * 生成单据编号
     */
    String generateBillCode();
}


