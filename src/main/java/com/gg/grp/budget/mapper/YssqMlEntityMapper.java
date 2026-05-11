package com.gg.grp.budget.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.acceptance.vo.CheckAcceptanceBillVO;
import com.gg.grp.budget.model.YssqMlEntity;

import java.util.Arrays;
import java.util.List;

import com.gg.grp.budget.param.BudgetQueryParam;
import com.gg.grp.budget.vo.CheckYssqBillVO;
import com.gg.grp.budget.vo.YssqMlVO;
import com.gg.grp.check.param.QueryCheckParam;
import com.gg.grp.project.vo.CheckProjectBillVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author: WangPeng
 * @createTime: 2026/02/04 17:51
 * @description:
 * @version: v1.0
 */
@Mapper
public interface YssqMlEntityMapper extends BaseMapper<YssqMlEntity> {
    int updateBatch(@Param("list") List<YssqMlEntity> list);

    int updateBatchSelective(@Param("list") List<YssqMlEntity> list);

    int batchInsert(@Param("list") List<YssqMlEntity> list);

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
    List<CheckYssqBillVO> queryCheckBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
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
    List<CheckYssqBillVO> queryCheckedBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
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
    List<CheckYssqBillVO> queryMyApplications(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                                    @Param("p") QueryCheckParam param, @Param("rn") Long rn,
                                                    @Param("total") Long total, @Param("proposer") String proposer, @Param("zyxm")String zyxm);

    /**
     * 查询待预算申请信息列表
     * @param param BudgetQueryParam模型
     * @param gsdm 公司代码
     * @return YssqMlVO模型
     */
    List<YssqMlVO> finDyssqList(@Param("param") BudgetQueryParam param, @Param("gsdm") String gsdm,@Param("zydm")String zydm);
}