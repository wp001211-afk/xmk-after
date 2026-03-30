package com.gg.grp.budget.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.budget.model.FundMatchProjectMlEntity;
import java.util.List;

import com.gg.grp.budget.param.BudgetQueryParam;
import com.gg.grp.budget.vo.CheckFundMatchBillVO;
import com.gg.grp.budget.vo.CheckYssqBillVO;
import com.gg.grp.budget.vo.FundMatchProjectMlVO;
import com.gg.grp.check.param.QueryCheckParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author: WangPeng
 * @createTime: 2026/03/27 14:29
 * @description:
 * @version: v1.0
 */
@Mapper
public interface FundMatchProjectMlEntityMapper extends BaseMapper<FundMatchProjectMlEntity> {
    int updateBatch(@Param("list") List<FundMatchProjectMlEntity> list);

    int updateBatchSelective(@Param("list") List<FundMatchProjectMlEntity> list);

    int batchInsert(@Param("list") List<FundMatchProjectMlEntity> list);

    List<FundMatchProjectMlVO> queryNeedFundMatchProject(@Param("param") BudgetQueryParam param, @Param("gsdm") String gsdm);


    /**
     * 审核简易信息
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param rn 记录序号
     * @param total 当前结果数量
     * @param proposer 审核人
     * @return BillSimpleCustom模型
     */
    List<CheckFundMatchBillVO> queryCheckBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                              @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                              @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);
    /**
     * 审核简易信息
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param rn 记录序号
     * @param total 当前结果数量
     * @param proposer 审核人
     * @return BillSimpleCustom模型
     */
    List<CheckFundMatchBillVO> queryCheckedBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                           @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                           @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);

    /**
     * 获取我的申请
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param rn 记录序号
     * @param total 当前结果数量
     * @param proposer 审核人
     * @return BillSimpleCustom模型
     */
    List<CheckFundMatchBillVO> queryMyApplications(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                              @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                              @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);

}