package com.gg.grp.budget.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.budget.dto.FundMatchDetailsDTO;
import com.gg.grp.budget.model.FundMatchDetailsEntity;

import java.util.List;

/**
 * @author: WangPeng
 * @createTime: 2026/03/27 14:33
 * @description:
 * @version: v1.0
 */
public interface FundMatchDetailsEntityService extends IService<FundMatchDetailsEntity>{

    /**
     * 批量保存资金匹配明细信息信息
     * @param fundMatchDetailsDTOList 资金匹配明细信息 DTO 列表
     * @param djbh 单据编号
     * @return 保存后的资金匹配明细信息 DTO 列表
     */
    List<FundMatchDetailsDTO> saveList(List<FundMatchDetailsDTO> fundMatchDetailsDTOList, String djbh);

    /**
     * 根据单据编号查询资金匹配明细信息
     * @param djbh 单据编号
     * @return 资金匹配明细信息 DTO 列表
     */
    List<FundMatchDetailsDTO> findByDjbh(String djbh);

    /**
     * 批量更新资金匹配明细信息
     * @param fundMatchDetailsDTOList 资金匹配明细信息 DTO 列表
     * @param djbh 单据编号
     * @return 更新后的资金匹配明细信息 DTO 列表
     */
    List<FundMatchDetailsDTO> updateList(List<FundMatchDetailsDTO> fundMatchDetailsDTOList, String djbh);

    /**
     * 根据单据编号删除资金匹配明细信息
     * @param djbh 单据编号
     */
    void del(String djbh);

    int updateBatch(List<FundMatchDetailsEntity> list);

    int updateBatchSelective(List<FundMatchDetailsEntity> list);

    int batchInsert(List<FundMatchDetailsEntity> list);
    
    

}
