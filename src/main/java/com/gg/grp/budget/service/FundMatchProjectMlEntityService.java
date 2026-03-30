package com.gg.grp.budget.service;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.budget.dto.FundMatchProjectMlDTO;
import com.gg.grp.budget.model.FundMatchProjectMlEntity;
import com.gg.grp.budget.param.BudgetQueryParam;
import com.gg.grp.budget.vo.FundMatchProjectMlVO;
import com.github.pagehelper.PageInfo;

/**
 * @author: WangPeng
 * @createTime: 2026/03/27 14:29
 * @description:
 * @version: v1.0
 */
public interface FundMatchProjectMlEntityService extends IService<FundMatchProjectMlEntity>{

    int updateBatch(List<FundMatchProjectMlEntity> list);

    int updateBatchSelective(List<FundMatchProjectMlEntity> list);

    int batchInsert(List<FundMatchProjectMlEntity> list);

    /**
     * 保存资金匹配项目目录表信息
     * @param fundMatchProjectMlDTO  资金匹配项目目录表 DTO
     * @param djbh 单据编号
     * @return 保存后的资金匹配项目目录表 DTO
     */
    FundMatchProjectMlDTO saveOne(FundMatchProjectMlDTO fundMatchProjectMlDTO, String djbh);

    /**
     * 根据单据编号查询资金匹配项目目录表信息
     * @param djbh 单据编号
     * @return 资金匹配项目目录表 DTO
     */
    FundMatchProjectMlDTO findByDjbh(String djbh);

    /**
     * 更新资金匹配项目目录表信息
     * @param fundMatchProjectMlDTO 资金匹配项目目录表 DTO
     * @param djbh 单据编号
     * @return 更新后的资金匹配项目目录表 DTO
     */
    FundMatchProjectMlDTO updateOne(FundMatchProjectMlDTO fundMatchProjectMlDTO, String djbh);

    /**
     * 根据单据编号删除资金匹配项目目录表信息
     * @param djbh 单据编号
     */
    void del(String djbh);

    /**
     * 查询获取最新项目编号
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @return 项目流水号
     */
    String getNewDjbh(String gsdm, String kjnd);

    /**
     * 查询待资金匹配项目列表信息
     * @param param 查询参数
     * @return 列表信息
     */
    PageInfo<FundMatchProjectMlVO> queryNeedFundMatchProject(BudgetQueryParam param);
}
