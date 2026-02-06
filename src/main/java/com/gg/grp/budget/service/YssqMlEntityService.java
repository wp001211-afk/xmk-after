package com.gg.grp.budget.service;

import java.util.List;

import com.gg.grp.budget.dto.YssqMlDTO;
import com.gg.grp.budget.model.YssqMlEntity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.gg.grp.budget.param.BudgetQueryParam;
import com.gg.grp.budget.vo.YssqMlVO;
import com.gg.grp.project.dto.PmsXmxxDTO;
import com.github.pagehelper.PageInfo;

/**
 * @author: WangPeng
 * @createTime: 2026/02/04 17:51
 * @description:
 * @version: v1.0
 */
public interface YssqMlEntityService extends IService<YssqMlEntity>{


    int updateBatch(List<YssqMlEntity> list);

    int updateBatchSelective(List<YssqMlEntity> list);

    int batchInsert(List<YssqMlEntity> list);

    /**
     * 保持预算申请信息
     * @param yssqMlDTO  预算申请信息DTO
     * @return 保存后的预算申请信息DTO
     */
    YssqMlDTO saveOne(YssqMlDTO yssqMlDTO, String djbh);

    /**
     * 根据单据编号查询预算申请信息
     * @param djbh 单据编号
     * @return 预算申请信息DTO
     */
    YssqMlDTO findByDjbh(String djbh);

    /**
     * 更新预算申请信息
     * @param yssqMlDTO 验收申请目录信息DTO
     * @param djbh 项目编号
     * @return 更新后的预算申请信息
     */
    YssqMlDTO updateOne(YssqMlDTO yssqMlDTO, String djbh);

    /**
     * 根据单据编号删除预算申请信息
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
     * 查询待预算申请信息列表
     * @param param 查询参数
     * @return 预算申请信息列表
     */
    PageInfo<YssqMlVO> finDyssqList(BudgetQueryParam param);
}
