package com.gg.grp.procurement.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.contract.dto.ContractProjectGlmxDTO;
import com.gg.grp.procurement.model.dto.BidDocumentUploadDTO;
import com.gg.grp.procurement.model.pojo.BidDocumentUpload;
import com.gg.grp.procurement.model.vo.BidDocumentUploadVO;
import com.gg.grp.procurement.model.vo.BidWinInfoVO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageInfo;

public interface IBidDocumentUploadService extends IService<BidDocumentUpload> {

    IPage<BidDocumentUploadVO> selectBidDocumentUploadPage(BidDocumentUploadDTO dto);

    BidDocumentUploadVO selectBidDocumentUploadById(Long id);

    boolean insertBidDocumentUpload(BidDocumentUpload entity);

    boolean updateBidDocumentUpload(BidDocumentUpload entity);

    BidDocumentUploadVO selectBidDocumentUploadByDjbh(String djbh);

    boolean deleteBidDocumentUploadByDjbh(String djbh);

    boolean deleteBidDocumentUploadByDjbhs(String[] djbhs);

    /**
     * 生成单据编号
     */
    String generateBillCode();

    PageInfo<BidDocumentUploadVO> queryDscList(SubscribeQryParam dto);

    PageInfo<BidDocumentUploadVO> queryZbxxList(SubscribeQryParam dto);


}


