package com.gg.grp.budget.mapper;

import com.alibaba.fastjson.JSONObject;
import com.gg.grp.acceptance.vo.CheckAcceptanceBillVO;
import com.gg.grp.budget.model.HbgXmmlEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gg.grp.budget.param.BudgetQueryParam;
import com.gg.grp.budget.vo.CheckBudgetBillVO;
import com.gg.grp.check.param.QueryCheckParam;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author 123
* @description 针对表【HBG_XMML(预算申报——项目目录表)】的数据库操作Mapper
* @createDate 2026-01-07 10:49:03
* @Entity com.gg.grp.budget.model.HbgXmmlEntity
*/
public interface HbgXmmlEntityMapper extends BaseMapper<HbgXmmlEntity> {
    /**
     * 验证审核节点（通用方法）
     * @param mlid 模块ID/单据编号
     * @param con 审核条件
     * @param kjnd 会计年度
     * @param gsdm 公司代码
     * @return 是否有效
     */
    Boolean validAuditNode(@Param("mlid") String mlid,
                                 @Param("con") String con,
                                 @Param("kjnd") String kjnd,
                                 @Param("gsdm") String gsdm);

    /**
     * 查找审核人信息（通用方法）
     * 固定使用 DJBH（单据编号）作为查询条件
     * @param mlid 模块ID/单据编号
     * @param con SQL条件（完整的子查询）
     * @param kjnd 会计年度
     * @param gsdm 公司代码
     * @return 审核人信息
     */
    JSONObject findAuditorInfo(@Param("mlid") String mlid,
                                     @Param("con") String con,
                                     @Param("kjnd") String kjnd,
                                     @Param("gsdm") String gsdm);


    /**
     * 审核简易信息
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param proposer 审核人
     * @return BillSimpleCustom模型
     */
    List<CheckBudgetBillVO> queryCheckBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                           @Param("p") QueryCheckParam param,
                                           @Param("proposer") String proposer, @Param("zyxm")String zyxm);

    /**
     * 审核简易信息
     * @param gsdm 公司代码
     * @param kjnd 会计年度
     * @param param QuerySimpleParam模型
     * @param proposer 审核人
     * @return BillSimpleCustom模型
     */
    List<CheckBudgetBillVO> queryCheckedBill(@Param("gsdm") String gsdm, @Param("kjnd") String kjnd,
                                                 @Param("p") QueryCheckParam param,
                                                 @Param("proposer") String proposer, @Param("zyxm")String zyxm);
}




