package com.gg.grp.procurement.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.procurement.model.dto.BidWinInfoDTO;
import com.gg.grp.procurement.model.pojo.BidWinInfo;
import com.gg.grp.procurement.model.vo.BidDocumentUploadVO;
import com.gg.grp.procurement.model.vo.BidWinInfoVO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageInfo;

public interface IBidWinInfoService extends IService<BidWinInfo> {

    IPage<BidWinInfoVO> selectBidWinInfoPage(BidWinInfoDTO dto);

    BidWinInfoVO selectBidWinInfoById(Long id);

    boolean insertBidWinInfo(BidWinInfo entity);

    boolean updateBidWinInfo(BidWinInfo entity);

    boolean deleteBidWinInfoByIds(Long[] ids);

    boolean deleteBidWinInfoById(Long id);

    /**
     * 生成单据编号
     */
    String generateBillCode();

    BidWinInfoVO selectBidWinInfoByDjbh(String djbh);

    boolean deleteBidWinInfoByDjbh(String djbh);

    boolean deleteBidWinInfoByDjbhs(String[] djbhs);

    PageInfo<BidWinInfoVO> queryDkbList(SubscribeQryParam dto);
    BidWinInfoVO findByCgfabh(String cgfabh);

}


