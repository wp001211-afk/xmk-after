package com.gg.grp.procurement.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.contract.vo.ContractRecordQrsxxVO;
import com.gg.grp.procurement.model.dto.ConfirmationNoticeDTO;
import com.gg.grp.procurement.model.pojo.ConfirmationNotice;
import com.gg.grp.procurement.model.vo.ConfirmationNoticeVO;
import com.gg.grp.subscribe.param.SubscribeQryParam;
import com.github.pagehelper.PageInfo;

/**
 * 确认书下达表Service接口
 * 
 * @author shan
 * @date 2025-11-12
 */
public interface IConfirmationNoticeService extends IService<ConfirmationNotice> {
    
    /**
     * 分页查询确认书下达表列表
     * 
     * @param dto 查询条件
     * @return 分页结果
     */
    IPage<ConfirmationNoticeVO> selectConfirmationNoticePage(ConfirmationNoticeDTO dto);

    /**
     * 查询确认书下达表详情
     * 
     * @param id 确认书下达表主键
     * @return 确认书下达表VO
     */
    ConfirmationNoticeVO selectConfirmationNoticeById(Long id);

    /**
     * 新增确认书下达表
     * 
     * @param confirmationNotice 确认书下达表
     * @return 结果
     */
    boolean insertConfirmationNotice(ConfirmationNotice confirmationNotice);

    /**
     * 修改确认书下达表
     * 
     * @param confirmationNotice 确认书下达表
     * @return 结果
     */
    boolean updateConfirmationNotice(ConfirmationNotice confirmationNotice);

    /**
     * 批量删除确认书下达表（逻辑删除）
     * 
     * @param ids 需要删除的确认书下达表主键集合
     * @return 结果
     */
    boolean deleteConfirmationNoticeByIds(Long[] ids);

    /**
     * 删除确认书下达表信息（逻辑删除）
     * 
     * @param id 确认书下达表主键
     * @return 结果
     */
    boolean deleteConfirmationNoticeById(Long id);

    ConfirmationNoticeVO selectConfirmationNoticeByDjbh(String djbh);

    boolean deleteConfirmationNoticeByDjbh(String djbh);

    boolean deleteConfirmationNoticeByDjbhs(String[] djbhs);

    /**
     * 生成单据编号
     */
    String generateBillCode();

    PageInfo<ConfirmationNoticeVO> queryDxdList(SubscribeQryParam dto);

    PageInfo<ConfirmationNoticeVO> queryYxdList(SubscribeQryParam dto);

    ContractRecordQrsxxVO findByCgfabh(String cgfabh);
}

